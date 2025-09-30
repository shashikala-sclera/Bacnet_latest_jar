package com.serotonin.bacnet4j.discover.DTO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown = true)
public class BacnetDeviceCovDTO {

	private Integer instance;
	private List<BacnetActiveCovStatusDTO> activeCovSubscribeList;
	
	
	public Integer getInstance() {
		return instance;
	}
	public void setInstance(Integer instance) {
		this.instance = instance;
	}
	public List<BacnetActiveCovStatusDTO> getActiveCovSubscribeList() {
		return activeCovSubscribeList;
	}
	public void setActiveCovSubscribeList(List<BacnetActiveCovStatusDTO> activeCovSubscribeList) {
		this.activeCovSubscribeList = activeCovSubscribeList;
	}
	@Override
	public String toString() {
		return "BacnetDeviceCovDTO [instance=" + instance + ", activeCovSubscribeList=" + activeCovSubscribeList + "]";
	}
	
	
	
	
}
