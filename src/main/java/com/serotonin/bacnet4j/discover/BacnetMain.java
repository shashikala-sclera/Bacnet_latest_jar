package com.serotonin.bacnet4j.discover;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

import com.serotonin.bacnet4j.discover.DTO.BacnetDeviceDTO;
import com.serotonin.bacnet4j.discover.DTO.ObjectIdentifierDTO;
import com.serotonin.bacnet4j.exception.*;
import com.serotonin.bacnet4j.type.primitive.*;
import com.serotonin.bacnet4j.util.RemoteDeviceFinder;


public class BacnetMain {

    public static void main(String[] args) throws BACnetException, ClassCastException, BACnetServiceException {


        BacnetDeviceDTO bacnetDevice = new BacnetDeviceDTO();
        BacnetDiscover bacnet = new BacnetDiscover();
//		bacnet.bacnetInit(args[0],Integer.parseInt(args[1]));
//		List<BacnetDeviceDTO> devices = bacnet.sendBroadcastWhois("172.24.24.45");
//		System.out.println(devices.size());
//		for (BacnetDeviceDTO bacnetDeviceDTO : devices) {
//			if(bacnetDeviceDTO.getBacnet_type() == 1) {
//				System.out.println(bacnetDeviceDTO.toString());
//			}
//		}
        System.out.println("COMPLETE");
//		bacnet.getBroadcastDevice();
//		        bacnetDevice.setId(1);
//		        bacnetDevice.setIp_address(null);
//		        bacnetDevice.setMac_address("1:0:0:0:0:0");
//		        bacnetDevice.setNetwork_no(20);
//		        bacnetDevice.setMax_apdu(1476);
////		        bacnetDevice.setPort(47808);
//		        bacnetDevice.setVendor_id(123);
//		        bacnetDevice.setNetwork_router("192.168.20.186:47808");

//		bacnetDevice.setId(1619052);
//        bacnetDevice.setId(3373);
//        bacnetDevice.setIp_address("192.168.20.81");
        bacnetDevice.setIp_address("10.2.30.28");
//		//        bacnetDevice.setMac_address(null);
//		bacnetDevice.setMac_address("34");
//        bacnetDevice.setNetwork_no(0);
//        bacnetDevice.setMax_apdu(1476);
//		bacnetDevice.setPort(0);
//		bacnetDevice.setVendor_id(16);
//		//        bacnetDevice.setWrite_property(true);
//		bacnetDevice.setBacnet_type(1);
//        bacnetDevice.setPort(47808);
        bacnetDevice.setSegmentation_support(0);
//		//        bacnetDevice.setNetwork_router("c0:a8:01:66:ba:c0");
//        bacnetDevice.setNetwork_router("192.168.20.81:47808");

        // Ashwin Update at 13/05/22 11:05 AM
        // daintree panama
        bacnetDevice.setId(555);
        bacnetDevice.setIp_address("10.2.31.30");
//		        bacnetDevice.setMac_address("1:0:0:0:0:0");
        bacnetDevice.setNetwork_no(0);
//        bacnetDevice.setMax_apdu(1476);
        bacnetDevice.setPort(47808);
//		        bacnetDevice.setVendor_id(123);
//		        bacnetDevice.setNetwork_router("192.168.20.186:47808");


        List<ObjectIdentifierDTO> objListforIP = new ArrayList<ObjectIdentifierDTO>();
     //   objListforIP.add(new ObjectIdentifierDTO(8, 1000, 1));
//		
//		
//		List<BacnetDeviceDTO> remoteDevices = bacnet.sendBroadcastWhois("172.24.24.45");
//		for (BacnetDeviceDTO bacnetDeviceDTO : remoteDevices) {
//				System.out.println("************************************************** Device Start *********************************************************");
//				System.out.println(" Device id : " + bacnetDeviceDTO.getId()+" Device Ip Address : " + bacnetDeviceDTO.getIp_address() + " Device name : "+bacnetDeviceDTO.getName()+
//						" Device model : " + bacnetDeviceDTO.getModel()+" Device vendor : " + bacnetDeviceDTO.getVendor() + " Device max apdu : "+bacnetDeviceDTO.getMax_apdu());
//				System.out.println("************************************************** Device End   *********************************************************");
////				System.out.println("object list datat with broadcast : "+bacnet.listBacnetObjectData(bacnetDeviceDTO,objListforIP));
//		}
//
//		//ip device
//
//		
//		System.out.println("**************************************************   *********************************************************");
//		System.out.println("object list datat for ip : "+bacnet.getObjectListByDevice(bacnetDevice));
        //        bacnetDevice.setNetwork_router("a:2:29:14:ba:c0");
        //        bacnetDevice.setNetwork_router("a:2:28:11:ba:c0");

        //        bacnetDevice.setNetwork_router("10.2.41.222");

        //        bacnetDevice.setNetwork_router("b0:7d:64:cb:ae:5d");


        //        bacnetDevice.setId(1);
        //        bacnetDevice.setIp_address(null);
        //        bacnetDevice.setMac_address("01:00:00:00");
        //        bacnetDevice.setNetwork_no(20);
        //        bacnetDevice.setMax_apdu(1476);
        //        bacnetDevice.setPort(0);
        //        bacnetDevice.setVendor_id(123);
        //        bacnetDevice.setNetwork_router("c0:a8:01:66:ba:c0");
        //        bacnetDevice.setWrite_property(true);
        ////
        //        bacnetDevice.setId(144795);
        //        bacnetDevice.setInstanceNumber(144795);
        //        bacnetDevice.setIp_address("192.168.1.145");
        //        bacnetDevice.setMac_address(null);
        //        bacnetDevice.setNetwork_no(0);
        //        bacnetDevice.setMax_apdu(600);
        //        bacnetDevice.setPort(47808);
        //        bacnetDevice.setVendor_id(148);
        //        bacnetDevice.setWriteProperty(true);

        //US Office
        //        bacnetDevice.setId(2749);
        //        bacnetDevice.setIp_address("192.168.1.131");
        //        bacnetDevice.setMac_address(null);
        //        bacnetDevice.setNetwork_no(0);
        //        bacnetDevice.setMax_apdu(1476);
        //        bacnetDevice.setPort(47808);
        //        bacnetDevice.setVendor_id(245);
        //        bacnetDevice.setWrite_property(true);


        //        List<ObjectIdentifierDTO> objListforIP = new ArrayList<ObjectIdentifierDTO>();
        //
        //
        //        //ip device
        //
        //        objListforIP.add(new ObjectIdentifierDTO(3, 1, 0));
        //        objListforIP.add(new ObjectIdentifierDTO(5, 2, 1));
        //        objListforIP.add(new ObjectIdentifierDTO(13,5,  1));
        //        objListforIP.add(new ObjectIdentifierDTO(5,14,  1));
        //        objListforIP.add(new ObjectIdentifierDTO(0,3,  1));
        //        objListforIP.add(new ObjectIdentifierDTO(13, 0, 1));
        //        objListforIP.add(new ObjectIdentifierDTO(4,18,  1));
        //        objListforIP.add(new ObjectIdentifierDTO(13,17,  true));
        //        objListforIP.add(new ObjectIdentifierDTO(1,8,  true));

        //        objListforIP.add(new ObjectIdentifierDTO(3, 0, true));
//        objListforIP.add(new ObjectIdentifierDTO(3, 0, 0));
//        objListforIP.add(new ObjectIdentifierDTO(3, 1, 0));
//        objListforIP.add(new ObjectIdentifierDTO(5, 0, 0));
//        objListforIP.add(new ObjectIdentifierDTO(9, 0, 0));
//        objListforIP.add(new ObjectIdentifierDTO(3, 1, 0));
//        objListforIP.add(new ObjectIdentifierDTO(0, 0, 0));
        objListforIP.add(new ObjectIdentifierDTO(0, 0, 0));


//        bacnet.bacnetInit("192.168.20.255", 24);
        //        bacnet.bacnetInit("10.2.41.255", 23);
        //        bacnet.bacnetInit("10.64.1.255", 24);
        //        bacnet.bacnetInit("192.168.1.255", 24);
        bacnet.bacnetInit("10.2.31.255", 23);


        //        bacnet.bacnetInit(args[0],Integer.parseInt(args[1]));

        //C0:A8:14:58


        //        sending broadcast and fetching remote devices
//        String localdeviceIp = "192.168.20.87";
        //        String localdeviceIp = "10.2.41.232";
        //        String localdeviceIp = "192.168.1.123";
        //        String localdeviceIp = "192.168.1.102";
        String localdeviceIp = "10.2.30.28";




        List<BacnetDeviceDTO> remoteDevices = bacnet.sendBroadcastWhois();

        //        for (BacnetDeviceDTO bacnetDeviceDTO : remoteDevices) {
        //            System.out.println("************************************************** Device Start *********************************************************");
        //            System.out.println(" Device id : " + bacnetDeviceDTO.getId()+" Device Ip Address : " + bacnetDeviceDTO.getIp_address() + " Device name : "+bacnetDeviceDTO.getName()+
        //                    " Device model : " + bacnetDeviceDTO.getModel()+" Device vendor : " + bacnetDeviceDTO.getVendor() + " Device max apdu : "+bacnetDeviceDTO.getMax_apdu()+
        //                    " Device segmentation support : " + bacnetDeviceDTO.getSegmentation_supported()+" Device subscribe cov : " + bacnetDeviceDTO.getSubscribe_cov() + " Device cov property : "+bacnetDeviceDTO.getSubscribe_cov_property()+
        //                    " Device subscribe cov property multiple : " + bacnetDeviceDTO.getSubscribe_cov_property_multiple()+" Device object count : " + bacnetDeviceDTO.getBacnet_object().size() + " Device active cov subscription count : "+bacnetDeviceDTO.getActive_cov_subscription().size()+
        //                    " Device write_property : " + bacnetDeviceDTO.getWrite_property()+" Device network number : " + bacnetDeviceDTO.getNetwork_no()+ " Device mac address : "+bacnetDeviceDTO.getMac_address()+
        //                    " Device bacnet_type : " + bacnetDeviceDTO.getBacnet_type()+" Device port : " + bacnetDeviceDTO.getPort()+ " Device network router : "+bacnetDeviceDTO.getNetwork_router()
        //            );
        //            System.out.println("************************************************** Device End   *********************************************************");
        //    }
//
        for (BacnetDeviceDTO bacnetDeviceDTO : remoteDevices) {
            System.out.println("bacnet device : " + bacnetDeviceDTO.getId() +  " : "+bacnetDeviceDTO.getIp_address());
        }


        //intialising the COV listener to recieve data
        //        bacnet.initiateCovListner(initCov());


        //COV subscription method by ip and mac
        //        boolean subscribeToCov = false;
        //    boolean subscribeToCov = true;
        //        System.out.println("cov subscribe for ip device : " + bacnet.CovSubscribe(bacnetDevice, objListforIP, new UnsignedInteger(1800)));


        // fetching objectlist data for ip devices as well as non ip devices

        //        System.out.println("object lsit datats for mac : " + bacnet.listObjectListData(bacnetDevice, objListforMac));


        // listing active COV object suscriptions
        //        System.out.println("Change of value subscribers Address : " + bacnet.listActiveCovSubscription(bacnetDevice, localdeviceIp));
//		        System.out.println("list object data : "+bacnet.getObjectListByDevice(bacnetDevice));
        System.out.println("list object data : " + bacnet.listBacnetObjectData(bacnetDevice, objListforIP));
        System.out.println("****************************************************");
      //   bacnet.listBacnetObjectDataAlarm(bacnetDevice,objListforIP);
      //  System.out.println(bacnet.listBacnetObjectDataWhileSyncing(bacnetDevice,objListforIP));
      //  bacnet.listBacnetObjectDataalarm(bacnetDevice);

        //        ObjectIdentifierDTO objListforIPDevice = new ObjectIdentifierDTO(0, 3, "present-value", 10.00, 4);
        //    List<ObjectIdentifierDTO> ObjectIdentifierDTOList = new ArrayList<ObjectIdentifierDTO>();
        ////        ObjectIdentifierDTO objListforIPDevice1 = new ObjectIdentifierDTO(8, 3373, "object-name", "BacnetTestt", 7);
        //        ObjectIdentifierDTO objListforIPDevice2 = new ObjectIdentifierDTO(5, 14, "present-value", "OFF", 9);
        //        ObjectIdentifierDTO objListforIPDevice3 = new ObjectIdentifierDTO(4, 18, "present-value", 3, 9);
        ////        ObjectIdentifierDTO objListforIPDevice3 = new ObjectIdentifierDTO(2, 10, "present-value", 10.0, 4);
        //        ObjectIdentifierDTO objListforIPDevice4 = new ObjectIdentifierDTO(2, 16, "present-value", 12.0, 4);
        //
        ////        ObjectIdentifierDTOList.add(objListforIPDevice1);
        //        ObjectIdentifierDTOList.add(objListforIPDevice2);
        //        ObjectIdentifierDTOList.add(objListforIPDevice3);
        ////        ObjectIdentifierDTOList.add(objListforIPDevice4);
        //
        //        try {
        //            for (ObjectIdentifierDTO objListforIPDevices : ObjectIdentifierDTOList) {
        //                System.out.println("write :" + bacnet.writeToBacnetDevice(bacnetDevice, objListforIPDevices));
        //            }
        //        } catch (BACnetException | BACnetServiceException e) {
        //            System.out.println(" Bacnet Exception "+e);
        //        }

    }

    //    static CovListener initCov() {
    //
    //        CovListener covListener = new CovListener() {
    //
    //            public void covNotificationReceived(UnsignedInteger subscriberProcessIdentifier, ObjectIdentifierDTO monitoredObjectIdentifier, String value) {
    //                System.out.println("Results : " + monitoredObjectIdentifier);
    //                System.out.println("Changed Value : " + value);
    //                System.out.println("subscribed device Id : " + subscriberProcessIdentifier);
    //            }
    //        };
    //        return covListener;
    //    }
    //

}


