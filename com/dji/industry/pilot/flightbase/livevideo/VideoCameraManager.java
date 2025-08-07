package com.dji.industry.pilot.flightbase.livevideo;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import java.util.List;

public class VideoCameraManager implements KeyView {
    public static class Holder {
        private static VideoCameraManager dFD;

        static {
        }

        static VideoCameraManager axq() {
            return Holder.dFD;
        }
    }

    private static final String TAG;
    private List dFA;
    private LiveVideoProxyManager dFB;
    private Model dFC;
    private LiveVideoStream dFy;
    private LiveVideoStream dFz;
    private KeyPresenter drg;
    private DJIKey dtR;

    private VideoCameraManager() {
    }

    VideoCameraManager(com.dji.industry.pilot.flightbase.livevideo.VideoCameraManager.1 videoCameraManager$10) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream[] arr_liveVideoStream) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoDisplay liveVideoDisplay0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoDisplay liveVideoDisplay0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraParam videoCameraParam0) {
        LiveVideoProxyManager liveVideoProxyManager0 = this.dFB;
        if(liveVideoProxyManager0 != null) {
            liveVideoProxyManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoCameraParam0);
        }
    }

    public void awH() {
    }

    public void axk() {
        Class class0;
        __monitor_enter(this);
        try {
            if(this.dFC != null && this.dFC != Model.UNKNOWN_AIRCRAFT) {
                if((ProductTypeUtils.Wwwwwwwwwwwww(this.dFC)) || (ProductTypeUtils.Wwwwwwwwwwww(this.dFC)) || (ProductTypeUtils.Www(this.dFC))) {
                    class0 = M200LvProxyManager.class;
                }
                else if(ProductTypeUtils.Kkkk(this.dFC)) {
                    class0 = M200V2LvProxyManager.class;
                }
                else if(ProductTypeUtils.Wwwwwwwww(this.dFC)) {
                    class0 = M200V3LvProxyManager.class;
                }
                else {
                    class0 = SingleCamLvProxyManager.class;
                }
                if(this.dFB != null && this.dFB.getClass() != class0) {
                    DJILog.logWriteE("VideoCameraManager", "class = " + this.dFB.getClass().getSimpleName() + " onDestroy", "VideoCameraManager");
                    this.dFB.onDestroy();
                    this.dFB = null;
                }
                DJILog.logWriteE("VideoCameraManager", "find proxy manager = " + class0.getSimpleName() + " product= " + this.dFC, "VideoCameraManager");
                if(this.dFB == null || this.dFB.getClass() != class0) {
                    try {
                        this.dFB = (LiveVideoProxyManager)class0.newInstance();
                        this.dFB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                        this.dFB.onCreate();
                        DJILog.logWriteE("VideoCameraManager", "exec onCreate success", "VideoCameraManager");
                    }
                    catch(InstantiationException instantiationException0) {
                        instantiationException0.printStackTrace();
                    }
                    catch(IllegalAccessException illegalAccessException0) {
                        illegalAccessException0.printStackTrace();
                        goto label_33;
                    label_31:
                        __monitor_exit(this);
                        throw throwable0;
                    }
                }
                goto label_33;
            }
            goto label_35;
        }
        catch(Throwable throwable0) {
            goto label_31;
        }
    label_33:
        __monitor_exit(this);
        return;
    label_35:
        __monitor_exit(this);
    }

    public void axl() {
        LiveVideoStream liveVideoStream0 = this.dFy;
        this.dFy = this.dFz;
        this.dFz = liveVideoStream0;
        this.axo();
    }

    public LiveVideoStream axm() {
    }

    public LiveVideoStream axn() {
    }

    private void axo() {
    }

    private void axp() {
    }

    public VideoStreamSource b(CameraIndex cameraIndex0) {
    }

    public static VideoCameraManager getInstance() {
    }

    public static void lambda$2dvHvnrOV_9K5yuhwrjKJ0eJddw(VideoCameraManager videoCameraManager0) {
        videoCameraManager0.axp();
    }

    public void pause() {
    }

    public void resume() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.livevideo.VideoCameraManager.1 {
    }

}

