package dji.fr.adapter;

import android.content.Context;
import dji.fr.logic.FRBaseAdapter;
import dji.midware.data.model.P3.DataFlycGetPushAvoidParam;
import dji.midware.data.model.P3.DataFlycGetPushDeformStatus;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class FRFCAdapter extends FRBaseAdapter implements DJIParamAccessListener {
    public FRFCAdapter(Context context0) {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSR() {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSS() {
    }

    private void cTc() {
    }

    private void cTd() {
    }

    private void cTe() {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushAvoidParam dataFlycGetPushAvoidParam0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushDeformStatus dataFlycGetPushDeformStatus0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheKey0 == null) {
            return;
        }
        int v = -1;
        switch(dJISDKCacheKey0.dXy()) {
            case "AircraftName": {
                v = 1;
                break;
            }
            case "FlightFailSafeOperation": {
                v = 2;
                break;
            }
            case "SerialNumber": {
                v = 0;
            }
        }
        switch(v) {
            case 0: {
                this.cTc();
                return;
            }
            case 1: {
                this.cTd();
                return;
            }
            case 2: {
                this.cTe();
                return;
            }
            default: {
                return;
            }
        }
    }
}

