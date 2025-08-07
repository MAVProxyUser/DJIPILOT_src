package dji.fr.adapter;

import android.content.Context;
import dji.fr.logic.FRBaseAdapter;
import dji.midware.data.model.P3.DataCenterGetPushBatteryCommon;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class FRBatteryAdapter extends FRBaseAdapter implements DJIParamAccessListener {
    private static final int jcT;
    private static final int jcU;
    private static final int jcV;
    private static final int jcW;

    public FRBatteryAdapter(Context context0) {
        super(context0);
    }

    private void FA(int v) {
    }

    private void FB(int v) {
    }

    private void Fz(int v) {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSR() {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSS() {
    }

    private int cSX() {
    }

    private void cSY() {
    }

    public void onEvent3BackgroundThread(DataCenterGetPushBatteryCommon dataCenterGetPushBatteryCommon0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.fr.adapter.FRBatteryAdapter.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$ProductType;

        static {
        }
    }

}

