package com.dji.industry.pilot.data.model;

import android.text.TextUtils;
import dji.fr.parse.logic.FlightRecordInfoModel;
import java.util.List;

public class FlightOverviewModel {
    private String area;
    private String boardNum;
    private long cLA;
    private int cLB;
    public float cLC;
    public long cLD;
    public float cLE;
    public long cLF;
    public float cLG;
    public long cLH;
    public float cLI;
    public long cLJ;
    public List cLK;
    public String cLL;
    public long cLM;
    public String cLN;
    public static final String cLz;
    private String city;
    private long id;
    private double latitude;
    private double longitude;
    public int mDroneType;
    private String street;
    private String subStreet;
    private long timestamp;
    private double totalDistance;
    private int version;

    public void IIl(long v) {
        this.cLJ = v;
    }

    public void IIll(long v) {
    }

    public void IIlll(long v) {
    }

    public void IIllll(long v) {
    }

    public void IIlllll(long v) {
        this.cLA = v;
    }

    public void Illllllllllll(List list0) {
    }

    public void Sssss(float f) {
    }

    public void Ssssss(float f) {
    }

    public void Sssssss(float f) {
    }

    public void Ssssssss(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewModel flightOverviewModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewModel flightOverviewModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
        this.mDroneType = flightRecordInfoModel0.droneType;
        if(TextUtils.isEmpty(this.cLL)) {
            this.cLL = flightRecordInfoModel0.jfn;
        }
        if(flightRecordInfoModel0.jfb > this.timestamp) {
            this.longitude = flightRecordInfoModel0.longitude;
            this.latitude = flightRecordInfoModel0.latitude;
            this.subStreet = flightRecordInfoModel0.jeU;
            this.street = flightRecordInfoModel0.street;
            this.city = flightRecordInfoModel0.city;
            this.area = flightRecordInfoModel0.area;
            this.timestamp = flightRecordInfoModel0.jfb;
        }
        if((flightRecordInfoModel0.eAG > this.cLC)) {
            this.cLC = flightRecordInfoModel0.eAG;
            this.cLD = flightRecordInfoModel0.jfb;
        }
        if(((flightRecordInfoModel0.jfe > this.cLE)) && (FlightRecordInfoModel.cp(flightRecordInfoModel0.jfe))) {
            this.cLE = flightRecordInfoModel0.jfe;
            this.cLF = flightRecordInfoModel0.jfb;
        }
        if(((flightRecordInfoModel0.maxHorizontalSpeed > this.cLG)) && (FlightRecordInfoModel.co(flightRecordInfoModel0.maxHorizontalSpeed))) {
            this.cLG = flightRecordInfoModel0.maxHorizontalSpeed;
            this.cLH = flightRecordInfoModel0.jfb;
        }
        float f = flightRecordInfoModel0.takeOffAltitude * 0.1f;
        if(((f > this.cLI)) && (FlightRecordInfoModel.cq(f))) {
            this.cLI = f;
            this.cLJ = flightRecordInfoModel0.jfb;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, String s) {
    }

    public double ZJ() {
        return this.totalDistance;
    }

    public int ZK() {
    }

    public float ZL() {
    }

    public long ZM() {
    }

    public float ZN() {
    }

    public long ZO() {
    }

    public float ZP() {
        return this.cLG;
    }

    public long ZQ() {
        return this.cLH;
    }

    public float ZR() {
    }

    public long ZS() {
    }

    public List ZT() {
    }

    public String getArea() {
    }

    public String getBoardNum() {
    }

    public String getCity() {
    }

    public long getId() {
        return this.id;
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public String getStreet() {
    }

    public String getSubStreet() {
    }

    public long getTimestamp() {
    }

    public long getTotalTime() {
    }

    public int getVersion() {
    }

    public void jD(int v) {
    }

    public void reset() {
    }

    public void setArea(String s) {
    }

    public void setBoardNum(String s) {
    }

    public void setCity(String s) {
    }

    public void setId(long v) {
    }

    public void setLatitude(double f) {
        this.latitude = f;
    }

    public void setLongitude(double f) {
    }

    public void setStreet(String s) {
    }

    public void setSubStreet(String s) {
    }

    public void setTimestamp(long v) {
    }

    public void setVersion(int v) {
    }
}

