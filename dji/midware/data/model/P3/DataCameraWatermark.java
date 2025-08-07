package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataCameraWatermark extends DataBase implements DJIDataSyncListener {
    private boolean koq;
    private byte kor;
    private int kos;
    private byte[] kot;
    private int kou;
    private byte[] kov;
    public static int kow;
    private static final int kox;
    private int version;

    static {
    }

    public DataCameraWatermark Lf(int v) {
    }

    public DataCameraWatermark Lg(int v) {
    }

    private void Lh(int v) {
    }

    public DataCameraWatermark Li(int v) {
    }

    public DataCameraWatermark Lj(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataCameraWatermark drd() {
    }

    public boolean dre() {
    }

    public boolean drf() {
    }

    public boolean drg() {
        return this._recData != null && this._recData.length > 0 && (((int)(((Integer)this.get(0, 1, Integer.class)))) & 4) != 0;
    }

    public boolean drh() {
    }

    public boolean dri() {
    }

    public boolean drj() {
        return this._recData != null && this._recData.length > 0 && (((int)(((Integer)this.get(1, 5, Integer.class)))) >> 7 & 1) != 0;
    }

    public boolean drk() {
    }

    public String drl() {
    }

    private int drm() {
    }

    public int drn() {
    }

    public int dro() {
        return this._recData == null || this._recData.length <= 0 ? -1 : ((byte)(((Byte)this.get(4, 1, Byte.class)))) >> 3 & 1;
    }

    public int drp() {
    }

    public DataCameraWatermark drq() {
        DataCameraWatermark dataCameraWatermark0 = new DataCameraWatermark();
        dataCameraWatermark0.kor = (byte)(((Byte)this.get(0, 1, Byte.class)));
        dataCameraWatermark0.kos = (int)(((Integer)this.get(1, 5, Integer.class)));
        dataCameraWatermark0.version = this.getVersion();
        if(this.getVersion() == DataCameraWatermark.kow) {
            byte[] arr_b = this.getRecData(5, this.drm(), -1);
            dataCameraWatermark0.kou = this.drm();
            if(arr_b != null) {
                dataCameraWatermark0.kov = arr_b;
                return dataCameraWatermark0;
            }
        }
        else {
            byte[] arr_b1 = this.getRecData(5, 20, -1);
            if(arr_b1 != null) {
                dataCameraWatermark0.kot = arr_b1;
            }
        }
        return dataCameraWatermark0;
    }

    public int getVersion() {
        if(this._recData == null) {
            return this.version;
        }
        return this.drm() != 0 || this._recData.length == 5 ? DataCameraWatermark.kow : 1;
    }

    public boolean isCameraSnEnabled() {
    }

    public boolean isCameraTypeEnabled() {
    }

    public boolean isDateTimeEnabled() {
        return this._recData != null && this._recData.length > 0 && (((int)(((Integer)this.get(1, 5, Integer.class)))) >> 4 & 1) != 0;
    }

    public boolean isDroneSnEnabled() {
        return this._recData != null && this._recData.length > 0 && (((int)(((Integer)this.get(1, 5, Integer.class)))) >> 1 & 1) != 0;
    }

    public boolean isManufacturerEnabled() {
    }

    public boolean isTimeZoneEnabled() {
    }

    public DataCameraWatermark rI(boolean z) {
    }

    public DataCameraWatermark rJ(boolean z) {
    }

    public DataCameraWatermark rK(boolean z) {
    }

    public DataCameraWatermark rL(boolean z) {
    }

    public DataCameraWatermark rM(boolean z) {
    }

    public DataCameraWatermark rN(boolean z) {
    }

    public DataCameraWatermark rO(boolean z) {
        this.kos = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kos, 2, ((byte)z));
        return this;
    }

    public DataCameraWatermark rP(boolean z) {
    }

    public DataCameraWatermark rQ(boolean z) {
        this.kos = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kos, 4, ((byte)z));
        return this;
    }

    public DataCameraWatermark rR(boolean z) {
    }

    public DataCameraWatermark rS(boolean z) {
    }

    public DataCameraWatermark rT(boolean z) {
    }

    public DataCameraWatermark rU(boolean z) {
    }

    public DataCameraWatermark rV(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataCameraWatermark xN(String s) {
    }

    private DataCameraWatermark xO(String s) {
    }
}

