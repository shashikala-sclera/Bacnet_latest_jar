package com.serotonin.bacnet4j.discover.DTO;

import java.math.BigInteger;

public class BacnetAttributesDTO {
    private String id;

    private String name;

    private String value;

    private String bacnet_object_id;

    private String bacnet_object_bacnet_device_id;

    private String attribute_name;

    private BigInteger timestamp;

    private String unit;
    private String event_state;
    private String display_name;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getBacnet_object_id() {
        return bacnet_object_id;
    }

    public void setBacnet_object_id(String bacnet_object_id) {
        this.bacnet_object_id = bacnet_object_id;
    }

    public String getBacnet_object_bacnet_device_id() {
        return bacnet_object_bacnet_device_id;
    }

    public void setBacnet_object_bacnet_device_id(String bacnet_object_bacnet_device_id) {
        this.bacnet_object_bacnet_device_id = bacnet_object_bacnet_device_id;
    }

    public String getAttribute_name() {
        return attribute_name;
    }

    public void setAttribute_name(String attribute_name) {
        this.attribute_name = attribute_name;
    }

    public BigInteger getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(BigInteger timestamp) {
        this.timestamp = timestamp;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getEvent_state() {
        return event_state;
    }

    public void setEvent_state(String event_state) {
        this.event_state = event_state;
    }

    public String getDisplay_name() {
        return display_name;
    }

    public void setDisplay_name(String display_name) {
        this.display_name = display_name;
    }

    @Override
    public String toString() {
        return "BacnetAttributesDTO{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", value='" + value + '\'' +
                ", bacnet_object_id='" + bacnet_object_id + '\'' +
                ", bacnet_object_bacnet_device_id='" + bacnet_object_bacnet_device_id + '\'' +
                ", attribute_name='" + attribute_name + '\'' +
                ", timestamp=" + timestamp +
                ", unit='" + unit + '\'' +
                ", event_state='" + event_state + '\'' +
                ", display_name='" + display_name + '\'' +
                '}';
    }
}
