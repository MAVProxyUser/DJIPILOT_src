package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.data.model.FlightOverviewModel;
import java.util.ArrayList;
import java.util.List;

public class FlightOverviewEntity {
    private String area;
    private String boardNum;
    private String city;
    private Long id;
    private Double latitude;
    private Double longitude;
    private String street;
    private String subStreet;
    private Long timestamp;
    private Double totalDistance;
    private Integer totalFlightTime;
    private Long totalTime;
    private Integer version;

    public FlightOverviewEntity() {
    }

    public FlightOverviewEntity(Long long0, String s, Double double0, Double double1, Long long1, String s1, String s2, Integer integer0, Long long2, Double double2, Integer integer1, String s3, String s4) {
    }

    public Long Ny() {
    }

    public FlightOverviewModel VY() {
        FlightOverviewModel flightOverviewModel0 = new FlightOverviewModel();
        flightOverviewModel0.setId(ConvertUtil.toLong(this.id));
        flightOverviewModel0.setCity(this.city);
        flightOverviewModel0.setLongitude(ConvertUtil.toDouble(this.longitude));
        flightOverviewModel0.setLatitude(ConvertUtil.toDouble(this.latitude));
        flightOverviewModel0.setTimestamp(ConvertUtil.toLong(this.timestamp));
        flightOverviewModel0.setArea(this.area);
        flightOverviewModel0.setBoardNum(this.boardNum);
        flightOverviewModel0.setVersion(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.version));
        flightOverviewModel0.IIlllll(ConvertUtil.toLong(this.totalTime));
        flightOverviewModel0.Wwwwwwwwwwwwwwwwwwwwwww(ConvertUtil.toDouble(this.totalDistance));
        flightOverviewModel0.jD(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.totalFlightTime));
        flightOverviewModel0.setStreet(this.street);
        flightOverviewModel0.setSubStreet(this.subStreet);
        return flightOverviewModel0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public static FlightOverviewEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewModel flightOverviewModel0) {
        return flightOverviewModel0 == null ? null : new FlightOverviewEntity(flightOverviewModel0.getId(), flightOverviewModel0.getCity(), flightOverviewModel0.getLongitude(), flightOverviewModel0.getLatitude(), flightOverviewModel0.getTimestamp(), flightOverviewModel0.getArea(), flightOverviewModel0.getBoardNum(), flightOverviewModel0.getVersion(), flightOverviewModel0.getTotalTime(), flightOverviewModel0.ZJ(), flightOverviewModel0.ZK(), flightOverviewModel0.getStreet(), flightOverviewModel0.getSubStreet());
    }

    public String getArea() {
    }

    public String getBoardNum() {
        return this.boardNum;
    }

    public String getCity() {
    }

    public Double getLatitude() {
    }

    public Double getLongitude() {
    }

    public String getStreet() {
        return this.street;
    }

    public String getSubStreet() {
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public Double getTotalDistance() {
    }

    public Integer getTotalFlightTime() {
    }

    public Long getTotalTime() {
        return this.totalTime;
    }

    public Integer getVersion() {
    }

    public void setArea(String s) {
    }

    public void setBoardNum(String s) {
        this.boardNum = s;
    }

    public void setCity(String s) {
        this.city = s;
    }

    public void setLatitude(Double double0) {
    }

    public void setLongitude(Double double0) {
    }

    public void setStreet(String s) {
    }

    public void setSubStreet(String s) {
    }

    public void setTimestamp(Long long0) {
        this.timestamp = long0;
    }

    public void setTotalDistance(Double double0) {
    }

    public void setTotalFlightTime(Integer integer0) {
    }

    public void setTotalTime(Long long0) {
    }

    public void setVersion(Integer integer0) {
    }

    public static List toModelList(List list0) {
        List list1 = new ArrayList();
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                list1.add(((FlightOverviewEntity)object0).VY());
            }
        }
        return list1;
    }
}

