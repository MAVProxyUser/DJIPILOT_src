package com.dji.industry.pilot.data.service.dto;

import com.dji.industry.pilot.data.cache.po.FlightOverviewEntity;
import java.util.List;

public class FlightOverviewObject {
    private String area;
    private String boardNum;
    private String city;
    private Double latitude;
    private Double longitude;
    private String street;
    private String subStreet;
    private Long timestamp;
    private Double totalDistance;
    private Integer totalFlightTime;
    private Long totalTime;
    private Integer version;

    public String getArea() {
        return this.area;
    }

    public String getBoardNum() {
    }

    public String getCity() {
    }

    public Double getLatitude() {
    }

    public Double getLongitude() {
    }

    public String getStreet() {
    }

    public String getSubStreet() {
    }

    public Long getTimestamp() {
    }

    public Double getTotalDistance() {
    }

    public Integer getTotalFlightTime() {
        return this.totalFlightTime;
    }

    public Long getTotalTime() {
        return this.totalTime;
    }

    public Integer getVersion() {
        return this.version;
    }

    public void setArea(String s) {
    }

    public void setBoardNum(String s) {
    }

    public void setCity(String s) {
    }

    public void setLatitude(Double double0) {
    }

    public void setLongitude(Double double0) {
    }

    public void setStreet(String s) {
    }

    public void setSubStreet(String s) {
        this.subStreet = s;
    }

    public void setTimestamp(Long long0) {
    }

    public void setTotalDistance(Double double0) {
    }

    public void setTotalFlightTime(Integer integer0) {
    }

    public void setTotalTime(Long long0) {
    }

    public void setVersion(Integer integer0) {
    }

    public FlightOverviewEntity toEntity() {
    }

    public static List toEntityList(List list0) {
    }
}

