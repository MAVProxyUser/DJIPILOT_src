package dji.fr.adapter;

import android.content.Context;
import dji.fr.logic.FRBaseAdapter;
import dji.fr.natives.FRCore;
import dji.midware.data.model.P3.DataEyeGetPushAvoidanceParam;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataEyeGetPushFrontAvoidance;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FRVisionAdapter extends FRBaseAdapter implements DJIParamAccessListener {
    public FRVisionAdapter(Context context0) {
        super(context0);
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSR() {
        if(DataEyeGetPushAvoidanceParam.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataEyeGetPushAvoidanceParam.getInstance());
        }
        if(DataEyeGetPushFrontAvoidance.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataEyeGetPushFrontAvoidance.getInstance());
        }
        if(DataEyeGetPushException.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataEyeGetPushException.getInstance());
        }
        this.cTo();
        this.cTp();
        this.cTq();
        this.cTr();
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwww(this, new String[]{"FlightControllerTrackMode", "FlightControllerIsInTracking", "FlightControllerTrackCircleY", "TrackingMaximumSpeed", "VisionPositioningEnabled", "IsUserAvoidEnable"});
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSS() {
    }

    public void cTo() {
    }

    private void cTp() {
    }

    private void cTq() {
    }

    private void cTr() {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushAvoidanceParam dataEyeGetPushAvoidanceParam0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushException dataEyeGetPushException0) {
        if(dataEyeGetPushException0.getRecData() != null) {
            FRCore.updateVisionWarningStatus(dataEyeGetPushException0.getRecData());
        }
    }

    public void onEvent3BackgroundThread(DataEyeGetPushFrontAvoidance dataEyeGetPushFrontAvoidance0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheKey0 == null) {
            return;
        }
        int v = -1;
        switch(dJISDKCacheKey0.dXy()) {
            case "CollisionAvoidanceEnabled": {
                v = 5;
                break;
            }
            case "FlightControllerIsInTracking": {
                v = 1;
                break;
            }
            case "FlightControllerTrackCircleY": {
                v = 2;
                break;
            }
            case "FlightControllerTrackMode": {
                v = 0;
                break;
            }
            case "TrackingMaximumSpeed": {
                v = 3;
                break;
            }
            case "VisionPositioningEnabled": {
                v = 4;
            }
        }
        switch(v) {
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                this.cTo();
                return;
            }
            case 5: {
                this.cTq();
                this.cTr();
                return;
            }
            default: {
                return;
            }
        }
    }
}

