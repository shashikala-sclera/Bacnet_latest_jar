package com.serotonin.bacnet4j.discover.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ObjectIdentifierDTO {

    private String id;
    private Integer type;
    private Integer instance;
    private String present_value;
    private String property_key;
    private Object property_value;
    private Integer present_value_data_type;
    private String recipient;
    private String timeRemaining;
    private Integer cov_subscription;

    public ObjectIdentifierDTO(Integer type, Integer instance, String timeRemaining, String recipient) {
        this.type = type;
        this.instance = instance;
        this.timeRemaining = timeRemaining;
        this.recipient = recipient;
    }

    public ObjectIdentifierDTO(Integer type, Integer instance) {
        this.type = type;
        this.instance = instance;
    }

    public ObjectIdentifierDTO(Integer type, Integer instance, Integer cov_subscription) {
        this.type = type;
        this.instance = instance;
        this.cov_subscription = cov_subscription;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getInstance() {
        return instance;
    }

    public void setInstance(Integer instance) {
        this.instance = instance;
    }

    public String getProperty_key() {
        return property_key;
    }

    public void setProperty_key(String property_key) {
        this.property_key = property_key;
    }

    public Object getProperty_value() {
        return property_value;
    }

    public void setProperty_value(Object property_value) {
        this.property_value = property_value;
    }

    public Integer getPresent_value_data_type() {
        return present_value_data_type;
    }

    public void setPresent_value_data_type(Integer present_value_data_type) {
        this.present_value_data_type = present_value_data_type;
    }

    public String getTimeRemaining() {
        return timeRemaining;
    }

    public void setTimeRemaining(String timeRemaining) {
        this.timeRemaining = timeRemaining;
    }


    public Integer getCov_subscription() {
        return cov_subscription;
    }

    public void setCov_subscription(Integer cov_subscription) {
        this.cov_subscription = cov_subscription;
    }

    public String getPresent_value() {
        return present_value;
    }

    public void setPresent_value(String present_value) {
        this.present_value = present_value;
    }

    @Override
    public String toString() {
        return "ObjectIdentifierDTO{" +
                "type=" + type +
                ", instance=" + instance +
                ", timeRemaining='" + timeRemaining + '\'' +
                '}';
    }

    public ObjectIdentifierDTO(Integer type, Integer instance, String property_key, Object property_value, Integer present_value_data_type) {
        super();
        this.type = type;
        this.instance = instance;
        this.property_key = property_key;
        this.property_value = property_value;
        this.present_value_data_type = present_value_data_type;
    }

    public ObjectIdentifierDTO(int type, int instance, String recipient) {
        super();
        this.type = type;
        this.instance = instance;
        this.recipient = recipient;
    }


    public ObjectIdentifierDTO() {
        super();
        // TODO Auto-generated constructor stub
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((instance == null) ? 0 : instance.hashCode());
        result = prime * result + ((type == null) ? 0 : type.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        ObjectIdentifierDTO other = (ObjectIdentifierDTO) obj;
        if (instance == null) {
            if (other.instance != null)
                return false;
        } else if (!instance.equals(other.instance))
            return false;
        if (type == null) {
            if (other.type != null)
                return false;
        } else if (!type.equals(other.type))
            return false;
        return true;
    }


}
