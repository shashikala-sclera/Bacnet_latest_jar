package com.serotonin.bacnet4j.discover.DTO;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BacnetObjectDTO {
    private String id;
    private String name;
    private Integer instance;
    private Integer type;
    private String present_value;
    private Boolean validity;
    private String unit;
    private Boolean cov_state;
    private String state_text;
    private String active_text;
    private String inactive_text;
    private String polarity;
    // Step update time 03/01/22 9:57 AM
    private Integer present_value_data_type;
    private Integer name_data_type;
    private Integer cov_inc_data_type;
    private String cov_increment;
    private String high_limit;
    private String low_limit;
    private Integer cov_subscription;
    //    private Boolean is_in_alarm;
//    private Boolean is_in_fault;
//    private Boolean is_out_of_service;
//    private Boolean is_overridden;
    private String event_state;
    private Boolean off_normal;
    private Boolean fault;
    private Boolean normal;
    private String reliability;
    private List<BacnetAttributesDTO> bacnet_attributes;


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

    public Integer getInstance() {
        return instance;
    }

    public void setInstance(Integer instance) {
        this.instance = instance;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getPresent_value() {
        return present_value;
    }

    public void setPresent_value(String present_value) {
        this.present_value = present_value;
    }

    public Boolean getValidity() {
        return validity;
    }

    public void setValidity(Boolean validity) {
        this.validity = validity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Boolean getCov_state() {
        return cov_state;
    }

    public void setCov_state(Boolean cov_state) {
        this.cov_state = cov_state;
    }

    public String getState_text() {
        return state_text;
    }

    public void setState_text(String state_text) {
        this.state_text = state_text;
    }

    public String getActive_text() {
        return active_text;
    }

    public void setActive_text(String active_text) {
        this.active_text = active_text;
    }

    public String getInactive_text() {
        return inactive_text;
    }

    public void setInactive_text(String inactive_text) {
        this.inactive_text = inactive_text;
    }

    public String getPolarity() {
        return polarity;
    }

    public void setPolarity(String polarity) {
        this.polarity = polarity;
    }

    public Integer getPresent_value_data_type() {
        return present_value_data_type;
    }

    public void setPresent_value_data_type(Integer present_value_data_type) {
        this.present_value_data_type = present_value_data_type;
    }

    public Integer getName_data_type() {
        return name_data_type;
    }

    public void setName_data_type(Integer name_data_type) {
        this.name_data_type = name_data_type;
    }

    public Integer getCov_inc_data_type() {
        return cov_inc_data_type;
    }

    public void setCov_inc_data_type(Integer cov_inc_data_type) {
        this.cov_inc_data_type = cov_inc_data_type;
    }

    public String getHigh_limit() {
        return high_limit;
    }

    public void setHigh_limit(String high_limit) {
        this.high_limit = high_limit;
    }

    public String getLow_limit() {
        return low_limit;
    }

    public void setLow_limit(String low_limit) {
        this.low_limit = low_limit;
    }

    public String getCov_increment() {
        return cov_increment;
    }

    public void setCov_increment(String cov_increment) {
        this.cov_increment = cov_increment;
    }

    public Integer getCov_subscription() {
        return cov_subscription;
    }

    public void setCov_subscription(Integer cov_subscription) {
        this.cov_subscription = cov_subscription;
    }


    public Boolean getOff_normal() {
        return off_normal;
    }

    public void setOff_normal(Boolean off_normal) {
        this.off_normal = off_normal;
    }

    public Boolean getFault() {
        return fault;
    }

    public void setFault(Boolean fault) {
        this.fault = fault;
    }

    public Boolean getNormal() {
        return normal;
    }

    public void setNormal(Boolean normal) {
        this.normal = normal;
    }

    public List<BacnetAttributesDTO> getBacnet_attributes() {
        return bacnet_attributes;
    }

    public void setBacnet_attributes(List<BacnetAttributesDTO> bacnet_attributes) {
        this.bacnet_attributes = bacnet_attributes;
    }

    public String getEvent_state() {
        return event_state;
    }

    public void setEvent_state(String event_state) {
        this.event_state = event_state;
    }

    public String getReliability() {
        return reliability;
    }

    public void setReliability(String reliability) {
        this.reliability = reliability;
    }

    @Override
    public String toString() {
        return "BacnetObjectDTO{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", instance=" + instance +
                ", type=" + type +
                ", present_value='" + present_value + '\'' +
                ", validity=" + validity +
                ", unit='" + unit + '\'' +
                ", cov_state=" + cov_state +
                ", state_text='" + state_text + '\'' +
                ", active_text='" + active_text + '\'' +
                ", inactive_text='" + inactive_text + '\'' +
                ", polarity='" + polarity + '\'' +
                ", present_value_data_type=" + present_value_data_type +
                ", name_data_type=" + name_data_type +
                ", cov_inc_data_type=" + cov_inc_data_type +
                ", cov_increment='" + cov_increment + '\'' +
                ", high_limit='" + high_limit + '\'' +
                ", low_limit='" + low_limit + '\'' +
                ", cov_subscription=" + cov_subscription +
                ", event_state='" + event_state + '\'' +
                ", off_normal=" + off_normal +
                ", fault=" + fault +
                ", normal=" + normal +
                ", reliability='" + reliability + '\'' +
                ", bacnet_attributes=" + bacnet_attributes +
                '}';
    }
}
