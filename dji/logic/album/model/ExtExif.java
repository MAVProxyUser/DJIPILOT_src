package dji.logic.album.model;

import com.dji.cmd.v1.base.ProtocolBytesUtil;
import java.io.Serializable;

public class ExtExif implements Serializable {
    public static final int DATA_LENGTH;
    private byte[] innerData;

    public ExtExif() {
        this.innerData = null;
        this.innerData = new byte[35];
    }

    public ExtExif(byte[] arr_b) {
    }

    public static ExtExif dataFromBytes(byte[] arr_b) {
    }

    public static ExtExif dataFromBytes(byte[] arr_b, int v) {
    }

    public byte[] getBytes() {
    }

    public int getEnableExposureCompensation() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.innerData, 0, 1, 4, 1);
    }

    public int getEnableExposureProgram() {
    }

    public int getEnableExposureTime() {
    }

    public int getEnableFnumber() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.innerData, 0, 1, 1, 1);
    }

    public int getEnableFocalLength35mmFormat() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.innerData, 0, 1, 7, 1);
    }

    public int getEnableIso() {
    }

    public int getEnableLightSource() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.innerData, 0, 1, 6, 1);
    }

    public int getEnableMeteringMode() {
    }

    public int getExposureCompensationDen() {
    }

    public int getExposureCompensationNum() {
    }

    public int getExposureProgram() {
    }

    public long getExposureTimeDen() {
    }

    public long getExposureTimeNum() {
    }

    public long getFnumberDen() {
    }

    public long getFnumberNum() {
    }

    public int getFocalLength35mmFormat() {
    }

    public int getIso() {
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.innerData, 19, 2);
    }

    public int getLightSource() {
    }

    public int getMeteringMode() {
    }

    public ExtExif setEnableExposureCompensation(int v) {
        ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.innerData, 0, 1, 4, 1);
        return this;
    }

    public ExtExif setEnableExposureProgram(int v) {
    }

    public ExtExif setEnableExposureTime(int v) {
    }

    public ExtExif setEnableFnumber(int v) {
    }

    public ExtExif setEnableFocalLength35mmFormat(int v) {
    }

    public ExtExif setEnableIso(int v) {
    }

    public ExtExif setEnableLightSource(int v) {
    }

    public ExtExif setEnableMeteringMode(int v) {
    }

    public ExtExif setExposureCompensationDen(int v) {
    }

    public ExtExif setExposureCompensationNum(int v) {
    }

    public ExtExif setExposureProgram(int v) {
    }

    public ExtExif setExposureTimeDen(long v) {
    }

    public ExtExif setExposureTimeNum(long v) {
    }

    public ExtExif setFnumberDen(long v) {
    }

    public ExtExif setFnumberNum(long v) {
        ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.innerData, 9, 4);
        return this;
    }

    public ExtExif setFocalLength35mmFormat(int v) {
        ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, this.innerData, 33, 2);
        return this;
    }

    public ExtExif setIso(int v) {
    }

    public ExtExif setLightSource(int v) {
    }

    public ExtExif setMeteringMode(int v) {
    }
}

