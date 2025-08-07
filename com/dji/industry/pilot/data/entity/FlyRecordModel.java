package com.dji.industry.pilot.data.entity;

import com.dji.industry.pilot.domain.model.FlyRecord;

public class FlyRecordModel {
    private Float altitude;
    private Long date;
    private String droneId;
    private String droneType;
    private Integer flightTime;
    private Double latitude;
    private Double longitude;
    private String orderId;
    private String platform;
    private Double speed;
    private String version;
    private Double yaw;

    public FlyRecord fromModel() {
    }

    public Float getAltitude() {
    }

    public Long getDate() {
    }

    public String getDroneId() {
    }

    public String getDroneType() {
    }

    public Integer getFlightTime() {
    }

    public Double getLatitude() {
    }

    public Double getLongitude() {
    }

    public String getOrderId() {
    }

    public String getPlatform() {
    }

    public Double getSpeed() {
        return this.speed;
    }

    public String getVersion() {
    }

    public double getYaw() {
        return (double)this.yaw;
    }

    public void setAltitude(Float float0) {
    }

    public void setDate(Long long0) {
    }

    public void setDroneId(String s) {
        this.droneId = s;
    }

    public void setDroneType(String s) {
    }

    public void setFlightTime(Integer integer0) {
        this.flightTime = integer0;
    }

    public void setLatitude(Double double0) {
    }

    public void setLongitude(Double double0) {
        this.longitude = double0;
    }

    public void setOrderId(String s) {
        this.orderId = s;
    }

    public void setPlatform(String s) {
    }

    public void setSpeed(Double double0) {
    }

    public void setVersion(String s) {
        this.version = s;
    }

    public void setYaw(double f) {
    }

    public static FlyRecordModel toModel(FlyRecord flyRecord0) {
        FlyRecordModel flyRecordModel0 = new FlyRecordModel();
        flyRecordModel0.setOrderId(flyRecord0.getOrderId());
        flyRecordModel0.setDroneId(flyRecord0.getDroneId());
        flyRecordModel0.setDroneType(flyRecord0.getDroneType());
        flyRecordModel0.setVersion(flyRecord0.getVersion());
        flyRecordModel0.setDate(flyRecord0.getDate());
        flyRecordModel0.setLongitude(Double.valueOf(flyRecord0.getLongitude()));
        flyRecordModel0.setLatitude(Double.valueOf(flyRecord0.getLatitude()));
        flyRecordModel0.setAltitude(Float.valueOf(flyRecord0.getAltitude()));
        flyRecordModel0.setSpeed(Double.valueOf(flyRecord0.apK()));
        flyRecordModel0.setYaw(flyRecord0.getYaw());
        flyRecordModel0.setFlightTime(Integer.valueOf(flyRecord0.anX()));
        flyRecordModel0.setPlatform(flyRecord0.getPlatform());
        return flyRecordModel0;
    }
}

