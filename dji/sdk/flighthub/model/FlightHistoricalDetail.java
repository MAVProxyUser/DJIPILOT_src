package dji.sdk.flighthub.model;

import java.util.Date;

public final class FlightHistoricalDetail {
    private String account;
    private String address;
    private double iHG;
    private String lFS;
    private String lFT;
    private String lFU;
    private long lFV;
    private double lFW;
    private int lFX;
    private int lFY;
    private double lFZ;
    private String lGa;
    private String sn;

    public double cGT() {
    }

    public String dNS() {
        return this.lFU;
    }

    public Date dNT() {
    }

    public double dNU() {
        return this.lFW;
    }

    public int dNV() {
    }

    public int dNW() {
    }

    public double dNX() {
    }

    public String dNY() {
    }

    public String getAccount() {
    }

    public String getAddress() {
    }

    public String getDeviceModel() {
        return this.lFT;
    }

    public String getOrderId() {
    }

    public String getSn() {
        return this.sn;
    }

    @Override
    public String toString() {
        return "FlightHistoricalDetail{orderId=\'" + this.lFS + '\'' + ", sn=\'" + this.sn + '\'' + ", device=" + this.lFT + ", teamId=\'" + this.lFU + '\'' + ", account=\'" + this.account + '\'' + ", address=\'" + this.address + '\'' + ", startTime=\'" + this.lFV + '\'' + ", peakHeight=" + this.lFW + ", maxFlightTime=" + this.lFX + ", minFlightTime=" + this.lFY + ", distance=" + this.iHG + ", duration=" + this.lFZ + ", contact=\'" + this.lGa + '\'' + '}';
    }
}

