package com.dji.cmd.v1.protocol;

import com.dji.cmd.v1.base.ProtocolBytesUtil;

public class TimeLapseWaypointInfo {
    public static int DATA_LENGTH;
    private byte[] innerData;

    static {
    }

    public TimeLapseWaypointInfo() {
        this.innerData = null;
        this.innerData = new byte[TimeLapseWaypointInfo.DATA_LENGTH];
    }

    public TimeLapseWaypointInfo(byte[] arr_b) {
    }

    public TimeLapseWaypointInfo Kkkkkkk(long v) {
    }

    public TimeLapseWaypointInfo Kkkkkkkk(long v) {
    }

    public float MY() {
    }

    public float MZ() {
    }

    public float Na() {
    }

    public TimeLapseWaypointInfo O0(float f) {
        ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.innerData, 16, 4);
        return this;
    }

    public TimeLapseWaypointInfo O00(float f) {
    }

    public TimeLapseWaypointInfo O000(float f) {
    }

    public TimeLapseWaypointInfo OO00000(float f) {
        ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.innerData, 52, 4);
        return this;
    }

    public TimeLapseWaypointInfo OO000000(float f) {
        ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.innerData, 0x20, 4);
        return this;
    }

    public TimeLapseWaypointInfo OO0000000(float f) {
    }

    public TimeLapseWaypointInfo OO00000000(float f) {
        ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.innerData, 24, 4);
        return this;
    }

    public TimeLapseWaypointInfo OO000000000(float f) {
        ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.innerData, 20, 4);
        return this;
    }

    public static TimeLapseWaypointInfo Wwwwwwwww(byte[] arr_b) {
    }

    public TimeLapseWaypointInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwww(double f) {
    }

    public TimeLapseWaypointInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f) {
    }

    public float getAltitude() {
    }

    public byte[] getBytes() {
    }

    public float getGimbalPitch() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.innerData, 24, 4);
    }

    public float getGimbalRoll() {
    }

    public float getGimbalYaw() {
    }

    public float getHeight() {
    }

    public long getIndex() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.innerData, 36, 8);
    }

    public long getTrajId() {
    }

    @Override
    public String toString() {
    }
}

