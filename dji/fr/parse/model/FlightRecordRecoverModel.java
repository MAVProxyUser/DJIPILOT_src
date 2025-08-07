package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataGimbalGetPushType.DJIGimbalType;
import java.nio.charset.Charset;

public class FlightRecordRecoverModel extends DataBase {
    public String appVersion;
    private static final Charset charset;
    private String eGc;
    public int jfp;
    public int jfw;
    private byte jhA;
    private byte[] jhB;
    private String jhC;
    private long jhD;
    private String jhE;
    private String jhF;
    private String jhG;
    private DJIGimbalType jhH;
    private static final int length;

    static {
    }

    public FlightRecordRecoverModel(boolean z) {
    }

    public boolean Ill(byte[] arr_b) {
    }

    private byte[] Illl(byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalType dataGimbalGetPushType$DJIGimbalType0) {
    }

    public String akD() {
    }

    private int bY(int v, int v1) {
        return v < v1 ? v : v1;
    }

    public String bZd() {
    }

    public long cUi() {
    }

    public String cUj() {
    }

    public String cUk() {
        return this.jhF;
    }

    public String cUl() {
        return this.jhG;
    }

    public DJIGimbalType cUm() {
        return this.jhH;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public void f(long v) {
        this.jhD = v;
    }

    public int getDroneType() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
    }

    public void setDroneType(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    public void vi(String s) {
    }

    public void vj(String s) {
    }

    public void vk(String s) {
    }

    public void vl(String s) {
        this.jhF = s;
    }

    public void vm(String s) {
    }
}

