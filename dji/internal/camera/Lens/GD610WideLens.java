package dji.internal.camera.Lens;

import dji.common.camera.FocusState.Callback;
import dji.common.camera.FocusState;
import dji.common.camera.LaserMeasureInformation;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class GD610WideLens extends BaseLens {
    private static final String TAG;
    private Callback jri;
    private dji.common.camera.LaserMeasureInformation.Callback jrj;
    private FocusState jrk;
    private LaserMeasureInformation jrl;
    private DJIParamAccessListener listener;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610WideLens gD610WideLens0) {
    }

    static LaserMeasureInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610WideLens gD610WideLens0) {
    }

    static dji.common.camera.LaserMeasureInformation.Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610WideLens gD610WideLens0) {
        return gD610WideLens0.jrj;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610WideLens gD610WideLens0) {
    }

    static FocusState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610WideLens gD610WideLens0) {
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610WideLens gD610WideLens0) {
    }

    static FocusState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610WideLens gD610WideLens0, FocusState focusState0) {
    }

    static LaserMeasureInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610WideLens gD610WideLens0, LaserMeasureInformation laserMeasureInformation0) {
    }

    @Override  // dji.internal.camera.Lens.BaseLens
    protected void cXU() {
        super.cXU();
        this.listener = new DJIParamAccessListener() {
            final GD610WideLens jrm;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        };
    }

    @Override  // dji.internal.camera.Lens.BaseLens
    protected void cXV() {
    }

    private void cYd() {

        class dji.internal.camera.Lens.GD610WideLens.2 implements Runnable {
            final GD610WideLens jrm;

            dji.internal.camera.Lens.GD610WideLens.2(GD610WideLens gD610WideLens0) {
            }

            @Override
            public void run() {
                if(GD610WideLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrm) != null && GD610WideLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrm) != null) {
                    GD610WideLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrm).onUpdate(GD610WideLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrm));
                }
            }
        }

    }

    private void cYe() {

        class dji.internal.camera.Lens.GD610WideLens.3 implements Runnable {
            final GD610WideLens jrm;

            dji.internal.camera.Lens.GD610WideLens.3(GD610WideLens gD610WideLens0) {
            }

            @Override
            public void run() {
            }
        }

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

