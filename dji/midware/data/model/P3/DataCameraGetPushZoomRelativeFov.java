package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.camera.ExpansionParamRecvPack;

public class DataCameraGetPushZoomRelativeFov extends DataBase {
    private static DataCameraGetPushZoomRelativeFov instance;
    private ExpansionParamRecvPack paramRecPack;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getCurrentFovBottom() {
    }

    public float getCurrentFovLeft() {
    }

    public float getCurrentFovRight() {
    }

    public float getCurrentFovTop() {
    }

    public static DataCameraGetPushZoomRelativeFov getInstance() {
    }

    public ExpansionParamRecvPack getRecvPack() {
    }

    public float getTargetFovBottom() {
    }

    public float getTargetFovLeft() {
    }

    public float getTargetFovRight() {
    }

    public float getTargetFovTop() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }

    public void setExpansionParamRecPack(ExpansionParamRecvPack expansionParamRecvPack0) {
    }
}

