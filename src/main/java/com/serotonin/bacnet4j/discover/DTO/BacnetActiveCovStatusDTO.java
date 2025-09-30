package com.serotonin.bacnet4j.discover.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BacnetActiveCovStatusDTO {

    private String id;
    private Integer active_cov;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getActive_cov() {
        return active_cov;
    }

    public void setActive_cov(Integer active_cov) {
        this.active_cov = active_cov;
    }

    @Override
    public String toString() {
        return "BacnetActiveCovStatusDTO [id=" + id + ", active_cov=" + active_cov + "]";
    }

    public BacnetActiveCovStatusDTO(String id, Integer active_cov) {
        super();
        this.id = id;
        this.active_cov = active_cov;
    }
}
