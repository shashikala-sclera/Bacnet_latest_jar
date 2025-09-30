package com.serotonin.bacnet4j.discover;


import java.util.*;


import com.serotonin.bacnet4j.LocalDevice;
import com.serotonin.bacnet4j.RemoteDevice;
import com.serotonin.bacnet4j.discover.DTO.*;
import com.serotonin.bacnet4j.enums.MaxApduLength;
import com.serotonin.bacnet4j.event.DeviceEventAdapter;
import com.serotonin.bacnet4j.exception.*;
import com.serotonin.bacnet4j.npdu.ip.IpNetwork;
import com.serotonin.bacnet4j.npdu.ip.IpNetworkBuilder;
import com.serotonin.bacnet4j.npdu.ip.IpNetworkUtils;
import com.serotonin.bacnet4j.service.acknowledgement.AcknowledgementService;
import com.serotonin.bacnet4j.service.acknowledgement.ReadPropertyAck;
import com.serotonin.bacnet4j.service.acknowledgement.ReadPropertyMultipleAck;
import com.serotonin.bacnet4j.service.confirmed.*;
import com.serotonin.bacnet4j.service.unconfirmed.WhoIsRequest;
import com.serotonin.bacnet4j.transport.DefaultTransport;
import com.serotonin.bacnet4j.transport.Transport;
import com.serotonin.bacnet4j.type.Encodable;
import com.serotonin.bacnet4j.type.constructed.*;
import com.serotonin.bacnet4j.type.enumerated.*;
import com.serotonin.bacnet4j.type.error.ErrorClassAndCode;
import com.serotonin.bacnet4j.type.primitive.*;
import com.serotonin.bacnet4j.type.primitive.Boolean;
import com.serotonin.bacnet4j.util.RemoteDeviceFinder;
import com.serotonin.bacnet4j.util.RequestUtils;


public class BacnetDiscover {

	private static LocalDevice localDevice;

	public Transport transport;

	BacnetUtils bacnetUtils = new BacnetUtils();

	public static LocalDevice getLocalDevice() {
		return localDevice;
	}

	public static void setLocalDevice(LocalDevice localDevice) {
		BacnetDiscover.localDevice = localDevice;
	}

	public void bacnetInit(String broadcastAddress, int subnet) {
		try {
			IpNetwork network = new IpNetworkBuilder().withBroadcast(broadcastAddress, subnet).build();
			transport = new DefaultTransport(network);
			localDevice = new LocalDevice(777, transport);
			localDevice.initialize();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	//................................................................... Send Broadcast ....................................................................//
	public List<BacnetDeviceDTO> sendBroadcastWhois() {
		List<RemoteDevice> remoteDevices = new ArrayList<>();
		List<BacnetDeviceDTO> BACnetDevices = new ArrayList<>();
		try {
			DeviceEventAdapter adapter = new DeviceEventAdapter() {
				public void iAmReceived(RemoteDevice remoteDevice) {
					remoteDevices.add(remoteDevice);
				}
			};

			localDevice.getEventHandler().addListener(adapter);
			localDevice.sendGlobalBroadcast(new WhoIsRequest());
			Thread.sleep(20000);
			localDevice.getEventHandler().removeListener(adapter);

			for (RemoteDevice remoteDevice : remoteDevices) {
				try {
					BacnetDeviceDTO BACnetDevice = setBacnetDeviceProperties(remoteDevice);
					BACnetDevice.setId(remoteDevice.getInstanceNumber());
					if (remoteDevice.getAddress().getNetworkNumber().intValue() == 0) {
						BACnetDevice.setIp_address(IpNetworkUtils.toIpString(remoteDevice.getAddress().getMacAddress()));
						BACnetDevice.setBacnet_type(0);
					} else {
						BACnetDevice.setMac_address(BacnetUtils.toMacString(remoteDevice.getAddress().getMacAddress()));
						BACnetDevice.setNetwork_no(remoteDevice.getAddress().getNetworkNumber().intValue());
						BACnetDevice.setBacnet_type(1);
						try {
							String network_router = IpNetworkUtils.toIpPortString(transport.getNetwork().getTransport().getNetworkRouters().get(BACnetDevice.getNetwork_no()));
							BACnetDevice.setNetwork_router(network_router);
						} catch (Exception e) {
							System.out.println(" Setting network router failed : ");
						}
					}
					BACnetDevice.setMax_apdu(remoteDevice.getMaxAPDULengthAccepted());
					BACnetDevice.setSegmentation_support(remoteDevice.getSegmentationSupported().intValue());
					BACnetDevice.setVendor_id(remoteDevice.getVendorIdentifier());
					BACnetDevices.add(BACnetDevice);

				} catch (Exception e) {
					System.out.println(" Bacnet Exception for Remote device : " + remoteDevice.getAddress());
				}
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return BACnetDevices;
	}


	//.............................................................. listing object list for bacnet devices .....................................................//

	public List<BacnetObjectDTO> listBacnetObjectData(BacnetDeviceDTO bacnetDeviceDTO, List<ObjectIdentifierDTO> objectIdentifierDTOList) throws BACnetException {

		if (bacnetDeviceDTO.getNetwork_no() != null && bacnetDeviceDTO.getNetwork_router() != null && bacnetDeviceDTO.getNetwork_no() != 0) {
			if (transport.getNetwork().getTransport().getNetworkRouters().get(bacnetDeviceDTO.getNetwork_no()) == null)
				transport.addNetworkRouter(bacnetDeviceDTO.getNetwork_no(), IpNetworkUtils.toOctetString(bacnetDeviceDTO.getNetwork_router()));
		}
		RemoteDevice remoteDevice = getRemoteDeviceWithProperties(bacnetDeviceDTO);
		return getBacnetObjectData(remoteDevice, objectIdentifierDTOList);
	}


	public List<ObjectIdentifierDTO> getObjectListByDevice(BacnetDeviceDTO bacnetDeviceDTO) {
		if (bacnetDeviceDTO != null) {
			if (bacnetDeviceDTO.getNetwork_no() != null && bacnetDeviceDTO.getNetwork_router() != null && bacnetDeviceDTO.getNetwork_no() != 0) {
				if (transport.getNetwork().getTransport().getNetworkRouters().get(bacnetDeviceDTO.getNetwork_no()) == null)
					transport.addNetworkRouter(bacnetDeviceDTO.getNetwork_no(), IpNetworkUtils.toOctetString(bacnetDeviceDTO.getNetwork_router()));
			}
			RemoteDevice remoteDevice = getRemoteDeviceWithProperties(bacnetDeviceDTO);
			try {
				return getObjectListByRemoteDevice(remoteDevice);
			} catch (AbortAPDUException e) {
				e.printStackTrace();
			}
		}
		return null;
	}
	//.................................................................. Subscribe to COV ......................................................................//

	public BacnetDeviceCovDTO CovSubscribe(BacnetDeviceDTO bacnetDevice, List<ObjectIdentifierDTO> objectidentifierDTOList, UnsignedInteger lifeTime) {
		if (bacnetDevice.getNetwork_no() != null && bacnetDevice.getNetwork_router() != null && bacnetDevice.getNetwork_no() != 0) {
			if (transport.getNetwork().getTransport().getNetworkRouters().get(bacnetDevice.getNetwork_no()) == null)
				transport.addNetworkRouter(bacnetDevice.getNetwork_no(), IpNetworkUtils.toOctetString(bacnetDevice.getNetwork_router()));
		}
		BacnetDeviceCovDTO deviceCovobject = new BacnetDeviceCovDTO();
		deviceCovobject.setInstance(bacnetDevice.getId());
		try {
			RemoteDevice remoteDevice = getRemoteDeviceWithProperties(bacnetDevice);
			List<BacnetActiveCovStatusDTO> activeCovObjectList = new ArrayList<>();
			for (ObjectIdentifierDTO objectIdentifierDTO : objectidentifierDTOList) {
				ObjectIdentifier id = bacnetUtils.decodeObject(objectIdentifierDTO);
				if (id != null) {
					try {
						if (objectIdentifierDTO.getCov_subscription() == 1) {
							SubscribeCOVRequest covRequest = new SubscribeCOVRequest(new UnsignedInteger(bacnetDevice.getId()), id, Boolean.TRUE, lifeTime);
							localDevice.send(remoteDevice, covRequest).get();
							activeCovObjectList.add(new BacnetActiveCovStatusDTO(id.getObjectType().toString() + "_" + id.getInstanceNumber(), 1));
						} else {
							SubscribeCOVRequest covRequest = new SubscribeCOVRequest(new UnsignedInteger(bacnetDevice.getId()), id, null, null);
							localDevice.send(remoteDevice, covRequest).get();
							activeCovObjectList.add(new BacnetActiveCovStatusDTO(id.getObjectType().toString() + "_" + id.getInstanceNumber(), 0));
						}

					} catch (ErrorAPDUException e) {
						e.getError();
						activeCovObjectList.add(new BacnetActiveCovStatusDTO(id.getObjectType().toString() + "_" + id.getInstanceNumber(), -1));
					}
				}
			}

			deviceCovobject.setActiveCovSubscribeList(activeCovObjectList);
		} catch (Exception e) {
			//			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		return deviceCovobject;
	}

	//............................................................ Initiating Cov Listener ...............................................................//

	public void initiateCovListner(CovListener covListener) {
		try {
			DeviceEventAdapter covAdaptor = new DeviceEventAdapter() {
				public void covNotificationReceived(UnsignedInteger Id, ObjectIdentifier objectdeviceIdentifier, ObjectIdentifier monitoredObjectidentifier, UnsignedInteger timeremaining, SequenceOf<PropertyValue> valueList) {
					for (PropertyValue propertyValue : valueList) {
						if (propertyValue.getPropertyIdentifier().equals(PropertyIdentifier.presentValue)) {
							String monitoredObjectId = monitoredObjectidentifier.getObjectType().toString() + "_" + monitoredObjectidentifier.getInstanceNumber();
							String value = propertyValue.getValue().toString();
							covListener.covNotificationReceived(Id, monitoredObjectId, value);
						}
					}
				}
			};
			localDevice.getEventHandler().addListener(covAdaptor);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}


	//..................................................................... Write Property ..........................................................................//

	public boolean writeToBacnetDevice(BacnetDeviceDTO bacnetDevice, ObjectIdentifierDTO objectIdentifier) throws BACnetException, BACnetServiceException {

		if (bacnetDevice != null) {
			if (bacnetDevice.getNetwork_no() != null && bacnetDevice.getNetwork_router() != null && bacnetDevice.getNetwork_no() != 0) {
				if (transport.getNetwork().getTransport().getNetworkRouters().get(bacnetDevice.getNetwork_no()) == null)
					transport.addNetworkRouter(bacnetDevice.getNetwork_no(), IpNetworkUtils.toOctetString(bacnetDevice.getNetwork_router()));
			}
			if (bacnetDevice.getWrite_property()) {
				RemoteDevice remoteDevice = getRemoteDeviceWithProperties(bacnetDevice);
				ObjectIdentifier singleObjectIdentifier = new ObjectIdentifier(objectIdentifier.getType(), objectIdentifier.getInstance());
				Encodable encodedValue = bacnetUtils.getEncodableValue(objectIdentifier.getPresent_value_data_type(), objectIdentifier.getProperty_value());
				PropertyIdentifier propertyIdentifier = bacnetUtils.getPropertyByKey(objectIdentifier.getProperty_key());
				if (propertyIdentifier != null) {
					AcknowledgementService acknowledgementService = localDevice.send(remoteDevice, new WritePropertyRequest(singleObjectIdentifier, propertyIdentifier, null, encodedValue, new UnsignedInteger(16))).get();
					return acknowledgementService == null;
				} else {
					return false;
				}
			} else
				throw new BACnetErrorException(ErrorClass.property, ErrorCode.noSpaceToWriteProperty);
		} else {
			throw new BACnetException("Device Not Found");
		}
	}

	//........................................................... Get datatypes of properties ...................................................................//

	public int readPropertyDataTypeInBytes(Encodable ack) {
		Class<? extends Encodable> ackType = ack.getClass();
		byte typeId = 0;
		try {
			if (!ackType.equals(ErrorClassAndCode.class)) {
				if (ackType.equals(SequenceOf.class)) {
					SequenceOf<Primitive> primitives = (SequenceOf<Primitive>) ack;
					typeId = primitives.get(0).getTypeId();
				} else {
					Primitive primitives = (Primitive) ack;
					typeId = primitives.getTypeId();
				}
				return typeId;
			}
		} catch (Exception e) {
			System.out.println("Error fetching Primitives ");
		}
		return -1;
	}


	public List<BacnetObjectDTO> getBacnetObjectData(RemoteDevice remoteDevice, List<ObjectIdentifierDTO> objectidentifierDTOList) {
        try {
            bacnetUtils.setRemoteDeviceInformation(localDevice, remoteDevice, false);
            List<BacnetObjectDTO> bacnetObjectList = new ArrayList<>();
            try {
                List<ObjectIdentifier> objectidentifierList = bacnetUtils.decodeObjectList(objectidentifierDTOList);
				System.out.println("size: "+objectidentifierList.size());
                for (ObjectIdentifier id : objectidentifierList) {

                    try {
						List<BacnetAttributesDTO> attributeList = new ArrayList<>();
                        BacnetObjectDTO BACnetObject = new BacnetObjectDTO();
                        BACnetObject.setType(id.getObjectType().intValue());
                        List<ReadAccessSpecification> specs = new ArrayList<>();
                        specs.add(new ReadAccessSpecification(id, PropertyIdentifier.all));
                        SequenceOf<ReadAccessResult> readAccessResults = new SequenceOf<>();

                        if (remoteDevice.getServicesSupported().isReadPropertyMultiple()) {
                            try {
                                ReadPropertyMultipleRequest multipleRequest = new ReadPropertyMultipleRequest(new SequenceOf<>(specs));
                                ReadPropertyMultipleAck send = localDevice.send(remoteDevice, multipleRequest).get();
                                readAccessResults = send.getListOfReadAccessResults();
                            }catch (AbortAPDUException e) {
                                List<PropertyIdentifier> propertyIdentifiers = bacnetUtils.getPropertyIdentifiers();
                                for (PropertyIdentifier propertyIdentifier : propertyIdentifiers) {
                                    try {
                                        ReadPropertyRequest readRequest = new ReadPropertyRequest(id, propertyIdentifier);
                                        ReadPropertyAck readPropertyAck = localDevice.send(remoteDevice, readRequest).get();
                                        this.setBacnetObjectDataFromReadResult(propertyIdentifier, readPropertyAck.getValue(), BACnetObject,attributeList);
										BACnetObject.setBacnet_attributes(attributeList);
                                    } catch (BACnetException ex) {
                                    	System.out.println("Read Single Fetch failed : ");
                                    	ex.printStackTrace();
                                    }
                                }
                            }
                        } else if (remoteDevice.getServicesSupported().isReadProperty()) {
                            List<PropertyIdentifier> propertyIdentifiers = bacnetUtils.getPropertyIdentifiers();
                            for (PropertyIdentifier propertyIdentifier : propertyIdentifiers) {
                                try {
                                    ReadPropertyRequest readRequest = new ReadPropertyRequest(id, propertyIdentifier);
                                    ReadPropertyAck readPropertyAck = localDevice.send(remoteDevice, readRequest).get();
                                    this.setBacnetObjectDataFromReadResult(propertyIdentifier, readPropertyAck.getValue(), BACnetObject,attributeList);
									BACnetObject.setBacnet_attributes(attributeList);
                                } catch (BACnetException e) {
                                    //                                System.out.println("Read Single Fetch failed ");
                                }
                            }
                        }
                        if (readAccessResults != null && readAccessResults.size() > 0 && !readAccessResults.get(0).getListOfResults().get(0).isError()) {
                            for (ReadAccessResult result : readAccessResults) {
                                for (ReadAccessResult.Result r : result.getListOfResults()) {
                                    try {
                                        this.setBacnetObjectDataFromReadResult(r.getPropertyIdentifier(), r.getReadResult().getDatum(), BACnetObject,attributeList);
										BACnetObject.setBacnet_attributes(attributeList);
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        }


                        //*********************************************************************************/
                        //  Decoding the object data and updating the present value
                        //*********************************************************************************/
                        BacnetObjectDecode objectDecode = new BacnetObjectDecode();
                        try {
                            if (BACnetObject.getType() != null) {
                                switch (BACnetObject.getType()) {
                                    case 3://ObjectType.binaryInput.intValue()
                                        BACnetObject.setPresent_value(objectDecode.decodeBinaryObject(BACnetObject));

                                        break;
                                    case 5://ObjectType.binaryValue.intValue()
                                        BACnetObject.setPresent_value(objectDecode.decodeBinaryObject(BACnetObject));
                                        break;

                                    case 19://ObjectType.multiStateValue.intValue()
                                        BACnetObject.setPresent_value(objectDecode.decodeMultipleObject(BACnetObject));
                                        break;

                                    case 13://ObjectType.multiStateInput.intValue()
                                        BACnetObject.setPresent_value(objectDecode.decodeMultipleObject(BACnetObject));
                                        break;


                                    default:
                                        break;
                                }
                            }

							BacnetAttributesDTO presentValue = new BacnetAttributesDTO();
							presentValue.setDisplay_name("Present value");
							presentValue.setName("present_value");
							presentValue.setValue(BACnetObject.getPresent_value());
							attributeList.add(presentValue);

                            BACnetObject.setInstance(id.getInstanceNumber());
                            BACnetObject.setId(id.getObjectType().toString() + "_" + id.getInstanceNumber());
							if(attributeList.size()>0){
								for(BacnetAttributesDTO dto:attributeList){
									if(dto.getName().equals("present_value")){
										dto.setUnit(BACnetObject.getUnit());
									} else if (dto.getName().equals("in_alarm")) {
										dto.setEvent_state(BACnetObject.getEvent_state());
									} else if(dto.getName().equals("fault")){
										dto.setEvent_state(BACnetObject.getReliability());
									}
								}
							}
//							BACnetObject.setBacnetAttributes();
                            bacnetObjectList.add(BACnetObject);
							//System.out.println("bacnet object list : "+bacnetObjectList);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                    } catch (Exception e) {
                        System.out.println("FAILED TO FETCH THE OBJECT " + id.getInstanceNumber() + " type " + id.getObjectType().toString() + " " + e.getMessage());
                        e.printStackTrace();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!bacnetObjectList.isEmpty()) {
            	return bacnetObjectList;
            }
            

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }



	private void setBacnetObjectDataFromReadResult(PropertyIdentifier propertyIdentifier, Encodable value, BacnetObjectDTO BACnetObject,List<BacnetAttributesDTO> bacnetAttributes) {
		try {


			//List<BacnetAttributesDTO> bacnetAttributes = new ArrayList<>();
			if (propertyIdentifier.equals(PropertyIdentifier.objectName)) {
				BACnetObject.setName(value.toString());
			} else if (propertyIdentifier.equals(PropertyIdentifier.presentValue)) {
				BACnetObject.setPresent_value(value.toString());
//				BacnetAttributesDTO presentValue = new BacnetAttributesDTO();
//				presentValue.setDisplay_name("Present value");
//				presentValue.setName("present_value");
//				presentValue.setValue(value.toString());
//				bacnetAttributes.add(presentValue);
				try {
					BACnetObject.setPresent_value_data_type(readPropertyDataTypeInBytes(value));
				} catch (Exception e) {
					System.out.println("Cannot set present value data type" + e);
				}

			} else if (propertyIdentifier.equals(PropertyIdentifier.statusFlags)) {
				StatusFlags status = (StatusFlags) value;
				BACnetObject.setValidity(status.allFalse());
				BacnetAttributesDTO alarmValue= new BacnetAttributesDTO();
				alarmValue.setDisplay_name("In alarm");
				alarmValue.setName("in_alarm");
				alarmValue.setValue(String.valueOf(status.isInAlarm()));
				bacnetAttributes.add(alarmValue);
				BacnetAttributesDTO faultValue=new BacnetAttributesDTO();
				faultValue.setDisplay_name("Fault");
				faultValue.setName("fault");
				faultValue.setValue(String.valueOf(status.isFault()));
				bacnetAttributes.add(faultValue);
				BacnetAttributesDTO outOfServiceValue=new BacnetAttributesDTO();
				outOfServiceValue.setDisplay_name("Out of service");
				outOfServiceValue.setName("out_of_service");
				outOfServiceValue.setValue(String.valueOf(status.isOutOfService()));
				bacnetAttributes.add(outOfServiceValue);
				BacnetAttributesDTO overriddenValue=new BacnetAttributesDTO();
				overriddenValue.setDisplay_name("Overridden");
				overriddenValue.setName("overridden");
				overriddenValue.setValue(String.valueOf(status.isOverridden()));
				bacnetAttributes.add(overriddenValue);
			}
			else if(propertyIdentifier.equals(PropertyIdentifier.reliability)){
				BACnetObject.setReliability(value.toString());
			}
			else if (propertyIdentifier.equals(PropertyIdentifier.units)) {
				String unit = value.toString();
				StringBuilder sb = new StringBuilder();
				for (int i = 0; i < unit.length(); i++) {
					final char c = unit.charAt(i);
					if (c == '-') {
						sb.append(Character.toUpperCase(unit.charAt(i + 1)));
						i++;
					} else {
						sb.append(c);
					}
				}

				BACnetObject.setUnit(EngineeringUnitConversion.units.get(sb.toString()));
			} else if (propertyIdentifier.equals(PropertyIdentifier.stateText)) {
				SequenceOf<CharacterString> data = (SequenceOf<CharacterString>) value;
				StringBuilder states = new StringBuilder();
				for (int i = 0; i < data.size(); i++) {
					if (i == data.size() - 1)
						states.append(data.get(i).toString());
					else
						states.append(data.get(i).toString()).append(",");
				}
				String stateText = verifyStateText(BACnetObject, states.toString());
				BACnetObject.setState_text(stateText);

			} else if (propertyIdentifier.equals(PropertyIdentifier.polarity)) {
				BACnetObject.setPolarity(value.toString());
			} else if (propertyIdentifier.equals(PropertyIdentifier.activeText)) {
				String stateText = verifyStateText(BACnetObject, value.toString());
				BACnetObject.setState_text(stateText);
				BACnetObject.setActive_text(value.toString());
			} else if (propertyIdentifier.equals(PropertyIdentifier.inactiveText)) {
				String stateText = verifyStateText(BACnetObject, value.toString());
				BACnetObject.setState_text(stateText);
				BACnetObject.setInactive_text(value.toString());
			} else if (propertyIdentifier.equals(PropertyIdentifier.highLimit)) {
				BACnetObject.setHigh_limit(value.toString());
			} else if (propertyIdentifier.equals(PropertyIdentifier.lowLimit)) {
				BACnetObject.setLow_limit(value.toString());
			}

			else if(propertyIdentifier.equals(PropertyIdentifier.eventState)){
				BACnetObject.setEvent_state(value.toString());
//				BacnetAttributesDTO eventState= new BacnetAttributesDTO();
//				eventState.setName("event_state");
//				eventState.setValue(value.toString());
//				bacnetAttributes.add(eventState);
				//attributes.setEvent_state(value.toString());
				//BACnetObject.setEvent_state(value.toString());
			}
			else if(propertyIdentifier.equals(PropertyIdentifier.eventEnable)){
				EventTransitionBits event=(EventTransitionBits) value;
				BACnetObject.setOff_normal(event.isToOffnormal());
				BACnetObject.setFault(event.isToFault());
				BACnetObject.setNormal(event.isToNormal());
			}


		} catch (Exception e) {
			System.out.println("Set failed for some property ");
		}
	}

	private String verifyStateText(BacnetObjectDTO baCnetObject, String value) {
		String stateText = "";
		if (baCnetObject.getState_text() != null && baCnetObject.getState_text().length() > 0) {
			stateText = baCnetObject.getState_text();
			String[] stateTextList = stateText.split(",");
			boolean presentInStateText = false;
			for (String statetext : stateTextList) {
				if (value.toString().equals(statetext)) {
					presentInStateText = true;
					break;
				}
			}
			if (!presentInStateText) {
				stateText = stateText + ",";
				stateText = stateText + value.toString();
			}
		} else {
			stateText = value.toString();
		}
		return stateText;
	}

	//............................................................... fetching object list data for remote device on BROADCAST ....................................................//

	public List<ObjectIdentifierDTO> getObjectListByRemoteDevice(RemoteDevice remoteDevice) throws
	AbortAPDUException {
		try {
			bacnetUtils.setRemoteDeviceInformation(localDevice, remoteDevice, false);
			List<ReadAccessSpecification> specs = new ArrayList<>();
			List<ObjectIdentifierDTO> oidList = new ArrayList<>();
			specs.add(new ReadAccessSpecification(remoteDevice.getObjectIdentifier(), PropertyIdentifier.objectList));
			ReadPropertyMultipleRequest multipleRequest = new ReadPropertyMultipleRequest(new SequenceOf<>(specs));
			ReadPropertyMultipleAck send = null;
			SequenceOf<ObjectIdentifier> oids = null;
			if (remoteDevice.getServicesSupported().isReadPropertyMultiple()) {
				try {
					send = localDevice.send(remoteDevice, multipleRequest).get();
					SequenceOf<ReadAccessResult> readAccessResults = send.getListOfReadAccessResults();
					oids = readAccessResults.get(0).getListOfResults().get(0).getReadResult().getDatum();
				} catch (AbortAPDUException e) {
					try {
						oids = RequestUtils.getObjectList(localDevice, remoteDevice);
					} catch (BACnetException baCnetException) {
						System.out.println("Read Single Exception : " + baCnetException);
					}
				}
			} else if (remoteDevice.getServicesSupported().isReadProperty()) {             //Handling read multiple request exception for object list
				try {
					oids = RequestUtils.getObjectList(localDevice, remoteDevice);
				} catch (BACnetException baCnetException) {
					baCnetException.printStackTrace();
				}
			}
			if (oids != null && oids.size() > 0) {
				for (int i = 0; i < oids.size(); i++) {
					if (!oids.get(i).getObjectType().equals(ObjectType.device)) {//eliminate device object
						ObjectIdentifierDTO oidDTO = new ObjectIdentifierDTO();
						oidDTO.setInstance(oids.get(i).getInstanceNumber());
						oidDTO.setType(oids.get(i).getObjectType().intValue());
						oidList.add(oidDTO);
					}
				}
			}
			if (!oidList.isEmpty()) {
				return oidList;
			}
			
		} catch (BACnetException e) {
			System.out.println(" Remote device property not set ");
			e.printStackTrace();
		}
		return null;
	}
	//................................................................... Setting bacnet device by read requests ....................................................................//


	private BacnetDeviceDTO setBacnetDeviceProperties(RemoteDevice remoteDevice) {
		bacnetUtils.setRemoteDeviceInformation(localDevice, remoteDevice, true);
		BacnetDeviceDTO BACnetDevice = new BacnetDeviceDTO();
		BACnetDevice.setName(remoteDevice.getName());
		BACnetDevice.setVendor(remoteDevice.getVendorName());
		BACnetDevice.setModel(remoteDevice.getModelName());
		if(remoteDevice.getServicesSupported() != null) {
			BACnetDevice.setSubscribe_cov(remoteDevice.getServicesSupported().isSubscribeCov());
		}
		
//		BACnetDevice.setSubscribe_cov_property(remoteDevice.getServicesSupported().isSubscribeCovProperty());
//		BACnetDevice.setSubscribe_cov_property_multiple(remoteDevice.getServicesSupported().isSubscribeCovPropertyMultiple());
		if(remoteDevice.getServicesSupported() != null) {
			BACnetDevice.setWrite_property(remoteDevice.getServicesSupported().isWriteProperty());
		}
		
		return BACnetDevice;
	}


	//....................................................... getting the remote devices with properties ........................................................................//

	public RemoteDevice getRemoteDeviceWithProperties(BacnetDeviceDTO bacnetDeviceDTO) {
		ObjectIdentifier device_Oid = new ObjectIdentifier(ObjectType.device, bacnetDeviceDTO.getId());
		RemoteDevice remoteDevice = new RemoteDevice(localDevice, bacnetDeviceDTO.getId(), bacnetUtils.getAddress(bacnetDeviceDTO));

		if (bacnetDeviceDTO.getSegmentation_support() != null) {
			remoteDevice.setObjectProperty(device_Oid, PropertyIdentifier.segmentationSupported, null, Segmentation.forId(bacnetDeviceDTO.getSegmentation_support()));
		} else {
			remoteDevice.setObjectProperty(device_Oid, PropertyIdentifier.segmentationSupported, null, Segmentation.noSegmentation);
		}

		if (bacnetDeviceDTO.getMax_apdu() != null) {
			remoteDevice.setObjectProperty(device_Oid, PropertyIdentifier.maxApduLengthAccepted, null, new UnsignedInteger(bacnetDeviceDTO.getMax_apdu()));
		}else {
			remoteDevice.setObjectProperty(device_Oid, PropertyIdentifier.maxApduLengthAccepted, null, MaxApduLength.UP_TO_50.getMaxLength());
		}
		if (bacnetDeviceDTO.getVendor_id() != null) {
			remoteDevice.setObjectProperty(device_Oid, PropertyIdentifier.vendorIdentifier, null, new UnsignedInteger(bacnetDeviceDTO.getVendor_id()));
		}
		return remoteDevice;
	}


	//---------------------discover remote device by ranges of ids--------------------------------------------------------------------------------------------------//
	public List<BacnetDeviceDTO> getRemoteDevice(Integer startid, Integer endid) {
		List<BacnetDeviceDTO> discoveredDevices = new ArrayList<>();
		for (int id = startid; id <= endid; id++) {
			RemoteDeviceFinder.RemoteDeviceFuture remoteFuture = RemoteDeviceFinder.findDevice(localDevice, id);
			RemoteDevice remoteDevice = null;
			try {
				remoteDevice = remoteFuture.get();
				BacnetDeviceDTO BACnetDevice = this.setBacnetDeviceProperties(remoteDevice);
				BACnetDevice.setId(remoteDevice.getInstanceNumber());
				System.out.println("REMOTE DEVICE ID:"+BACnetDevice.getId());
				if (remoteDevice.getAddress().getNetworkNumber().intValue() == 0) {
					BACnetDevice.setIp_address(IpNetworkUtils.toIpString(remoteDevice.getAddress().getMacAddress()));
					BACnetDevice.setBacnet_type(0);
				} else {
					BACnetDevice.setMac_address(BacnetUtils.toMacString(remoteDevice.getAddress().getMacAddress()));
					BACnetDevice.setNetwork_no(remoteDevice.getAddress().getNetworkNumber().intValue());
					BACnetDevice.setBacnet_type(1);
					try {
						String network_router = IpNetworkUtils.toIpPortString((OctetString) this.transport.getNetwork().getTransport().getNetworkRouters().get(BACnetDevice.getNetwork_no()));
						BACnetDevice.setNetwork_router(network_router);
					} catch (Exception var8) {
						System.out.println(" Setting network router failed : ");
					}
				}
				BACnetDevice.setMax_apdu(remoteDevice.getMaxAPDULengthAccepted());
				BACnetDevice.setSegmentation_support(remoteDevice.getSegmentationSupported().intValue());
				BACnetDevice.setVendor_id(remoteDevice.getVendorIdentifier());
				discoveredDevices.add(BACnetDevice);
			} catch (Exception e) {
				System.out.println("Remote device not found:" + id);
			}
		}
		return discoveredDevices;
	}
	public List<ObjectIdentifierDTO> getDeviceObjectListByDevice(BacnetDeviceDTO bacnetDeviceDTO) {
		if (bacnetDeviceDTO != null) {
			if (bacnetDeviceDTO.getNetwork_no() != null && bacnetDeviceDTO.getNetwork_router() != null && bacnetDeviceDTO.getNetwork_no() != 0) {
				if (transport.getNetwork().getTransport().getNetworkRouters().get(bacnetDeviceDTO.getNetwork_no()) == null)
					transport.addNetworkRouter(bacnetDeviceDTO.getNetwork_no(), IpNetworkUtils.toOctetString(bacnetDeviceDTO.getNetwork_router()));
			}
			RemoteDevice remoteDevice = getRemoteDeviceWithProperties(bacnetDeviceDTO);
			try {
				return getDeviceObjectListByRemoteDevice(remoteDevice);
			} catch (AbortAPDUException e) {
				e.printStackTrace();
			}
		}
		return null;
	}
	public List<ObjectIdentifierDTO> getDeviceObjectListByRemoteDevice(RemoteDevice remoteDevice) throws AbortAPDUException {
		try {
			bacnetUtils.setRemoteDeviceInformation(localDevice, remoteDevice, false);
			List<ReadAccessSpecification> specs = new ArrayList<>();
			List<ObjectIdentifierDTO> oidList = new ArrayList<>();
			specs.add(new ReadAccessSpecification(remoteDevice.getObjectIdentifier(), PropertyIdentifier.objectList));
			ReadPropertyMultipleRequest multipleRequest = new ReadPropertyMultipleRequest(new SequenceOf<>(specs));
			ReadPropertyMultipleAck send = null;
			SequenceOf<ObjectIdentifier> oids = null;
			if (remoteDevice.getServicesSupported().isReadPropertyMultiple()) {
				try {
					send = localDevice.send(remoteDevice, multipleRequest).get();
					SequenceOf<ReadAccessResult> readAccessResults = send.getListOfReadAccessResults();
					oids = readAccessResults.get(0).getListOfResults().get(0).getReadResult().getDatum();
				} catch (AbortAPDUException e) {
					try {
						oids = RequestUtils.getObjectList(localDevice, remoteDevice);
					} catch (BACnetException baCnetException) {
						System.out.println("Read Single Exception : " + baCnetException);
					}
				}
			} else if (remoteDevice.getServicesSupported().isReadProperty()) {             //Handling read multiple request exception for object list
				try {
					oids = RequestUtils.getObjectList(localDevice, remoteDevice);
				} catch (BACnetException baCnetException) {
					baCnetException.printStackTrace();
				}
			}
			if (oids != null && oids.size() > 0) {
				for (int i = 0; i < oids.size(); i++) {
					if (oids.get(i).getObjectType().equals(ObjectType.device)) {//eliminate device object
						ObjectIdentifierDTO oidDTO = new ObjectIdentifierDTO();
						oidDTO.setInstance(oids.get(i).getInstanceNumber());
						oidDTO.setType(oids.get(i).getObjectType().intValue());
						oidList.add(oidDTO);
					}
				}
			}
			if (!oidList.isEmpty()) {
				return oidList;
			}

		} catch (BACnetException e) {
			System.out.println(" Remote device property not set ");
			e.printStackTrace();
		}
		return null;
	}


}

