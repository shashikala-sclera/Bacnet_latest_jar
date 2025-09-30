package com.serotonin.bacnet4j.discover;

import java.util.Arrays;
import java.util.List;

import com.serotonin.bacnet4j.discover.DTO.BacnetObjectDTO;

public class BacnetObjectDecode {


    public String decodeBinaryObject(BacnetObjectDTO BACnetObject) {
        try {
            if (BACnetObject.getPolarity() != null && BACnetObject.getPolarity() == "reverse") {
                if (BACnetObject.getPresent_value().equalsIgnoreCase("inactive")) {
                    BACnetObject.setPresent_value("active");
                } else if (BACnetObject.getPresent_value().equalsIgnoreCase("active")) {
                    BACnetObject.setPresent_value("inactive");
                }
            }

            switch (BACnetObject.getPresent_value()) {
                case "active":
                    if (BACnetObject.getActive_text() != null)
                        BACnetObject.setPresent_value(BACnetObject.getActive_text());
                    break;
                case "inactive":
                    if (BACnetObject.getActive_text() != null)
                        BACnetObject.setPresent_value(BACnetObject.getInactive_text());
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BACnetObject.getPresent_value();

    }


    public String decodeMultipleObject(BacnetObjectDTO BACnetObject) {
        try {
            if (BACnetObject.getState_text() != null && BACnetObject.getState_text() != "") {
                String[] elements = BACnetObject.getState_text().split(",");
                List<String> stateTexts = Arrays.asList(elements);
                BACnetObject.setPresent_value(stateTexts.get(Integer.parseInt(BACnetObject.getPresent_value()) - 1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BACnetObject.getPresent_value();
    }
}
