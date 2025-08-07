package dji.internal.camera.Lens;

import dji.common.camera.FocusState.Callback;
import dji.common.camera.FocusState;
import dji.common.camera.LaserMeasureInformation;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class GD610ZoomLens extends BaseLens {
    private static final String TAG;
    private Callback jri;
    private dji.common.camera.LaserMeasureInformation.Callback jrj;
    private FocusState jrk;
    private LaserMeasureInformation jrl;
    private DJIParamAccessListener listener;

    static {
        GD610ZoomLens.TAG = GD610ZoomLens.class.getName();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ZoomLens gD610ZoomLens0) {
    }

    static LaserMeasureInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ZoomLens gD610ZoomLens0) {
        return gD610ZoomLens0.jrl;
    }

    static dji.common.camera.LaserMeasureInformation.Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ZoomLens gD610ZoomLens0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ZoomLens gD610ZoomLens0) {
    }

    static FocusState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ZoomLens gD610ZoomLens0) {
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ZoomLens gD610ZoomLens0) {
    }

    static FocusState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ZoomLens gD610ZoomLens0, FocusState focusState0) {
    }

    static LaserMeasureInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ZoomLens gD610ZoomLens0, LaserMeasureInformation laserMeasureInformation0) {
        gD610ZoomLens0.jrl = laserMeasureInformation0;
        return laserMeasureInformation0;
    }

    @Override  // dji.internal.camera.Lens.BaseLens
    protected void cXU() {

        class dji.internal.camera.Lens.GD610ZoomLens.1 implements DJIParamAccessListener {
            final GD610ZoomLens jrn;

            dji.internal.camera.Lens.GD610ZoomLens.1(GD610ZoomLens gD610ZoomLens0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    @Override  // dji.internal.camera.Lens.BaseLens
    protected void cXV() {
    }

    private void cYd() {

        class dji.internal.camera.Lens.GD610ZoomLens.2 implements Runnable {
            final GD610ZoomLens jrn;

            dji.internal.camera.Lens.GD610ZoomLens.2(GD610ZoomLens gD610ZoomLens0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void cYe() {
        CallbackThreadMgr.post(new Runnable() {
            final GD610ZoomLens jrn;

            @Override
            public void run() {
            }
        });
    }

    @Override  // dji.internal.camera.Lens.BaseLens
    public void destroy() {
    }

    @Override  // dji.internal.camera.Lens.BaseLens
    protected void removeAllListeners() {
    }

    @Override  // dji.sdk.camera.Lens
    public void setFocusStateCallback(Callback focusState$Callback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setLaserMeasureInformationCallback(dji.common.camera.LaserMeasureInformation.Callback laserMeasureInformation$Callback0) {
    }
}

