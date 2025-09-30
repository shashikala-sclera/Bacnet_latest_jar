package com.serotonin.bacnet4j.discover.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BacnetDeviceDTO {
    private Integer id;
    private String ip_address;
    private String name;
    private String model;
    private String vendor;
    private Integer vendor_id;
    private Integer max_apdu;
    private Integer segmentation_support;
    private Boolean subscribe_cov;
    private Boolean subscribe_cov_property;
    private Boolean subscribe_cov_property_multiple;
    private List<ObjectIdentifierDTO> bacnet_object;
    private List<ObjectIdentifierDTO> active_cov_subscription;
    private Boolean write_property;
    private Integer network_no;
    private String mac_address;
    private Integer bacnet_type;
    private Integer port;
    private String network_router;
    private Integer connectivity_status;


    public String getIp_address() {
        return ip_address;
    }

    public void setIp_address(String ip_address) {
        this.ip_address = ip_address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getVendor_id() {
        return vendor_id;
    }

    public void setVendor_id(Integer vendor_id) {
        this.vendor_id = vendor_id;
    }

    public Integer getMax_apdu() {
        return max_apdu;
    }

    public void setMax_apdu(Integer max_apdu) {
        this.max_apdu = max_apdu;
    }

    public Integer getSegmentation_support() {
        return segmentation_support;
    }

    public void setSegmentation_support(Integer segmentation_support) {
        this.segmentation_support = segmentation_support;
    }

    public Boolean getSubscribe_cov() {
        return subscribe_cov;
    }

    public void setSubscribe_cov(Boolean subscribe_cov) {
        this.subscribe_cov = subscribe_cov;
    }

    public Boolean getSubscribe_cov_property() {
        return subscribe_cov_property;
    }

    public void setSubscribe_cov_property(Boolean subscribe_cov_property) {
        this.subscribe_cov_property = subscribe_cov_property;
    }

    public Boolean getSubscribe_cov_property_multiple() {
        return subscribe_cov_property_multiple;
    }

    public void setSubscribe_cov_property_multiple(Boolean subscribe_cov_property_multiple) {
        this.subscribe_cov_property_multiple = subscribe_cov_property_multiple;
    }

    public List<ObjectIdentifierDTO> getBacnet_object() {
        return bacnet_object;
    }

    public void setBacnet_object(List<ObjectIdentifierDTO> bacnet_object) {
        this.bacnet_object = bacnet_object;
    }

    public List<ObjectIdentifierDTO> getActive_cov_subscription() {
        return active_cov_subscription;
    }

    public void setActive_cov_subscription(List<ObjectIdentifierDTO> active_cov_subscription) {
        this.active_cov_subscription = active_cov_subscription;
    }

    public Integer getNetwork_no() {
        return network_no;
    }

    public void setNetwork_no(Integer network_no) {
        this.network_no = network_no;
    }

    public String getMac_address() {
        return mac_address;
    }

    public void setMac_address(String mac_address) {
        this.mac_address = mac_address;
    }

    public Integer getBacnet_type() {
        return bacnet_type;
    }

    public void setBacnet_type(Integer bacnet_type) {
        this.bacnet_type = bacnet_type;
    }


    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

	public Boolean getWrite_property() {
		return write_property;
	}

	public void setWrite_property(Boolean write_property) {
		this.write_property = write_property;
	}

	public String getNetwork_router() {
		return network_router;
	}

	public void setNetwork_router(String network_router) {
		this.network_router = network_router;
	}

    public Integer getConnectivity_status() {
        return connectivity_status;
    }

    public void setConnectivity_status(Integer connectivity_status) {
        this.connectivity_status = connectivity_status;
    }

    @Override
    public String toString() {
        return "BacnetDeviceDTO{" +
                "id=" + id +
                ", ip_address='" + ip_address + '\'' +
                ", name='" + name + '\'' +
                ", model='" + model + '\'' +
                ", vendor='" + vendor + '\'' +
                ", vendor_id=" + vendor_id +
                ", max_apdu=" + max_apdu +
                ", segmentation_support=" + segmentation_support +
                ", subscribe_cov=" + subscribe_cov +
                ", subscribe_cov_property=" + subscribe_cov_property +
                ", subscribe_cov_property_multiple=" + subscribe_cov_property_multiple +
                ", bacnet_object=" + bacnet_object +
                ", active_cov_subscription=" + active_cov_subscription +
                ", write_property=" + write_property +
                ", network_no=" + network_no +
                ", mac_address='" + mac_address + '\'' +
                ", bacnet_type=" + bacnet_type +
                ", port=" + port +
                ", network_router='" + network_router + '\'' +
                ", connectivity_status=" + connectivity_status +
                '}';
    }
}
