package com.autonavi.base.ae.gmap.glanimation;

import com.amap.api.maps.AMap.CancelableCallback;
import com.autonavi.base.ae.gmap.GLMapState;
import java.util.List;

public class AdglMapAnimationMgr {
    public interface MapAnimationListener {
        void onMapAnimationFinish(CancelableCallback arg1);
    }

    private List list;
    private CancelableCallback mCancelCallback;
    private MapAnimationListener mMapAnimationListener;

    public void addAnimation(AbstractAdglAnimation abstractAdglAnimation0, CancelableCallback aMap$CancelableCallback0) {
    }

    public void clearAnimations() {
    }

    public void doAnimations(GLMapState gLMapState0) {
    }

    public int getAnimationsCount() {
    }

    public CancelableCallback getCancelCallback() {
    }

    public void setMapAnimationListener(MapAnimationListener adglMapAnimationMgr$MapAnimationListener0) {
    }

    public void setMapCoreListener() {
    }
}

