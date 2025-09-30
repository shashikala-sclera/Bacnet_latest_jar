package com.serotonin.bacnet4j.discover;

import com.serotonin.bacnet4j.LocalDevice;
import com.serotonin.bacnet4j.RemoteDevice;
import com.serotonin.bacnet4j.discover.DTO.BacnetDeviceDTO;
import com.serotonin.bacnet4j.discover.DTO.ObjectIdentifierDTO;
import com.serotonin.bacnet4j.enums.MaxApduLength;
import com.serotonin.bacnet4j.exception.BACnetException;
import com.serotonin.bacnet4j.npdu.ip.IpNetworkUtils;
import com.serotonin.bacnet4j.service.acknowledgement.ReadPropertyAck;
import com.serotonin.bacnet4j.service.confirmed.ReadPropertyRequest;
import com.serotonin.bacnet4j.type.Encodable;
import com.serotonin.bacnet4j.type.constructed.Address;
import com.serotonin.bacnet4j.type.enumerated.ObjectType;
import com.serotonin.bacnet4j.type.enumerated.PropertyIdentifier;
import com.serotonin.bacnet4j.type.primitive.*;
import com.serotonin.bacnet4j.type.primitive.Double;
import com.serotonin.bacnet4j.util.BACnetUtils;
import com.serotonin.bacnet4j.util.PropertyReferences;
import com.serotonin.bacnet4j.util.PropertyValues;
import com.serotonin.bacnet4j.util.RequestUtils;

import java.lang.Boolean;
import java.util.ArrayList;
import java.util.List;

public class BacnetUtils {


	//.................................................................................................................................................................//
	//decoding object list
	public List<ObjectIdentifier> decodeObjectList(List<ObjectIdentifierDTO> objectIdentifierDTOList) {
		List<ObjectIdentifier> objList = new ArrayList<ObjectIdentifier>();
		try {
			for (int i = 0; i < objectIdentifierDTOList.size(); i++) {
				objList.add(new ObjectIdentifier(ObjectType.forId(objectIdentifierDTOList.get(i).getType()), objectIdentifierDTOList.get(i).getInstance()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objList;
	}

	public ObjectIdentifier decodeObject(ObjectIdentifierDTO objectIdentifierDTO) {
		try {
			return new ObjectIdentifier(ObjectType.forId(objectIdentifierDTO.getType()), objectIdentifierDTO.getInstance());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	//.................................................................................................................................................................//
	//fetching the address
	public Address getAddress(BacnetDeviceDTO bacnetDevice) {
		if (bacnetDevice.getIp_address() != null) {
			return IpNetworkUtils.toAddress(BACnetUtils.dottedStringToBytes(bacnetDevice.getIp_address()), bacnetDevice.getPort());
		} else if (bacnetDevice.getMac_address() != null) {
			return new Address(bacnetDevice.getNetwork_no(), new OctetString(macStringToBytes(bacnetDevice.getMac_address())), false);
			//            return IpNetworkUtils.toAddress(bacnetDevice.getNetwork_no(), macStringToBytes(bacnetDevice.getMac_address()), bacnetDevice.getPort());
		}
		return null;
	}

	//.................................................................................................................................................................//

	public byte[] macStringToBytes(String mac) {
		try {
			String[] parts = mac.split(":");
			byte[] b = new byte[parts.length];
			for (int i = 0; i < b.length; i++) {
				b[i] = (byte) Integer.parseInt(parts[i], 16);
			}
			return b;
		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}

	//.................................................................................................................................................................//

	public static String toMacString(OctetString mac) {
		try {
			//commented as mac address contains MS/TP address
			//            if (mac.getLength() != 6)
			//                throw new IllegalArgumentException("Not an I/P mac");
			final byte[] b = new byte[mac.getBytes().length];
			System.arraycopy(mac.getBytes(), 0, b, 0, mac.getBytes().length);
			//            if (b.length != 4)
			//                throw new IllegalArgumentException("IP address must have 4 parts");

			final StringBuilder sb = new StringBuilder();
			sb.append(Integer.toHexString(b[0] & 0xff));
			for (int i = 1; i < b.length; i++) {
				sb.append(':').append(Integer.toHexString(b[i] & 0xff));
			}

			return sb.toString();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}

	//.................................................................................................................................................................//
	//Get encodable primitive values

	public Encodable getEncodableValue(int typeId, Object propertyValue) {
		switch (typeId) {
		case 0:
			return new Null();
		case 1:
			if (propertyValue != null) {
				boolean booleanVal = (boolean) propertyValue;
				return new com.serotonin.bacnet4j.type.primitive.Boolean(booleanVal);
			}
		case 2:
			if (propertyValue != null) {
				int unsignedInteger = (int) propertyValue;
				return new UnsignedInteger(unsignedInteger);
			}
		case 3:
			if (propertyValue != null) {
				double doubleVal1 = (double) propertyValue;
				int signedInteger = (int) doubleVal1;
				return new SignedInteger(signedInteger);
			}
		case 4:
			if (propertyValue != null) {
				if (!propertyValue.getClass().equals(Integer.class)) {
					double doubleVal2 = (double) propertyValue;
					float floatVal = (float) doubleVal2;
					return new Real(floatVal);
				} else {
					float realVal = (int) propertyValue;
					return new Real(realVal);
				}
			}
		case 5:
			if (propertyValue != null) {
				double doubleVal3 = (double) propertyValue;
				return new Double(doubleVal3);
			}
		case 6:
			if (propertyValue != null) {
				return new OctetString(propertyValue.toString().getBytes());
			}
		case 7:
			if (propertyValue != null) {
				return new CharacterString(propertyValue.toString());
			}
		case 8:
			if (propertyValue != null) {
				BitString bitString = (BitString) (propertyValue);
				return new BitString(bitString);
			}
		case 9:
			if (propertyValue != null) {
				if (propertyValue.getClass().equals(Integer.class)) {
					int enumVal = (int) propertyValue;
					return new Enumerated(enumVal);
				}
				return new Enumerated(0);
			}
		case 10:
			if (propertyValue != null) {
				Date dateVal = (Date) propertyValue;
				return new Date(dateVal.getYear(), dateVal.getMonth(), dateVal.getDay(), dateVal.getDayOfWeek());
			}
		case 11:
			if (propertyValue != null) {
				return (Time) propertyValue;
			}
		case 12:
			if (propertyValue != null) {
				ObjectIdentifier oidVal = (ObjectIdentifier) propertyValue;
				return new ObjectIdentifier(oidVal.getObjectType(), oidVal.getInstanceNumber());
			}
		default:
			return null;
		}
	}

	//.................................................................................................................................................................//

	public PropertyIdentifier getPropertyByKey(String propertyKey) {
		if (propertyKey.equals(PropertyIdentifier.objectName.toString())) {
			return PropertyIdentifier.objectName;
		} else if (propertyKey.equals(PropertyIdentifier.presentValue.toString())) {
			return PropertyIdentifier.presentValue;
		} else if (propertyKey.equals(PropertyIdentifier.outOfService.toString())) {
			return PropertyIdentifier.outOfService;
		} else if (propertyKey.equals(PropertyIdentifier.objectType.toString())) {
			return PropertyIdentifier.objectType;
		} else if (propertyKey.equals(PropertyIdentifier.description.toString())) {
			return PropertyIdentifier.description;
		} else if (propertyKey.equals(PropertyIdentifier.covIncrement.toString())) {
			return PropertyIdentifier.covIncrement;
		} else return null;
	}

	//..................................................................................................................................................................//

	public List<PropertyIdentifier> getPropertyIdentifiers() {
		List<PropertyIdentifier> propertyIdentifiers = new ArrayList<>();
		propertyIdentifiers.add(PropertyIdentifier.objectName);
		propertyIdentifiers.add(PropertyIdentifier.stateText);
		propertyIdentifiers.add(PropertyIdentifier.highLimit);
		propertyIdentifiers.add(PropertyIdentifier.lowLimit);
		propertyIdentifiers.add(PropertyIdentifier.presentValue);
		propertyIdentifiers.add(PropertyIdentifier.units);
		propertyIdentifiers.add(PropertyIdentifier.activeText);
		propertyIdentifiers.add(PropertyIdentifier.inactiveText);
		propertyIdentifiers.add(PropertyIdentifier.polarity);
		propertyIdentifiers.add(PropertyIdentifier.statusFlags);
		propertyIdentifiers.add(PropertyIdentifier.reliability);
		return propertyIdentifiers;
	}

	//.................................................................................................................................................................//


	//.................................................................................................................................................................//
	//discovery methods
	public void setRemoteDeviceInformation(final LocalDevice localDevice, final RemoteDevice d, Boolean getDeviceObjectProperty)  //getDeviceObjectProperty is set true to retrieve device properties (for objects it shall be false)
			 {
		final ObjectIdentifier oid = d.getObjectIdentifier();


		// Get the device's supported services
		if (d.getServicesSupported() == null) {
			final ReadPropertyAck supportedServicesAck;
			try {
				if (d.getMaxAPDULengthAccepted() == 0) {
					d.setObjectProperty(oid, PropertyIdentifier.maxApduLengthAccepted, null, MaxApduLength.UP_TO_50.getMaxLength());
				}
				supportedServicesAck = localDevice.send(d, new ReadPropertyRequest(oid, PropertyIdentifier.protocolServicesSupported)).get();
				d.setDeviceProperty(PropertyIdentifier.protocolServicesSupported, supportedServicesAck.getValue());
			} catch (BACnetException e) {
				e.printStackTrace();
			}
		}

		// Uses the readProperties method here because this list will probably be extended.
		final PropertyReferences properties = new PropertyReferences();
		if (getDeviceObjectProperty) {
			//these are the device's extended properties
			addIfMissing(d, properties, PropertyIdentifier.objectName);
			addIfMissing(d, properties, PropertyIdentifier.modelName);
			addIfMissing(d, properties, PropertyIdentifier.vendorName);

			if (properties.size() > 0) {
				try {
					// Only send a request if we have to.
					final PropertyValues values = RequestUtils.readProperties(localDevice, d, properties, false, null);

					values.forEach((opr) -> {
						try {
							final Encodable value = values.getNullOnError(oid, opr.getPropertyIdentifier());
							d.setDeviceProperty(opr.getPropertyIdentifier(), value);
						} catch (Exception e) {
							e.printStackTrace();
						}
					});
				} catch (Exception e2) {
					e2.printStackTrace();
				}


			}
		}

	}

	private void addIfMissing(final RemoteDevice d, final PropertyReferences properties,
			final PropertyIdentifier pid) {
		if (d.getDeviceProperty(pid) == null)
			properties.add(d.getObjectIdentifier(), pid);
	}
	//.................................................................................................................................................................//


}
