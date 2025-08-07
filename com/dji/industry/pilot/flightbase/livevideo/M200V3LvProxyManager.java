package com.dji.industry.pilot.flightbase.livevideo;

import com.dji.frame.util.V_JsonUtil;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.internal.airlink.CameraVideoStream;
import dji.internal.liveview.DJIVideoChannelManager;
import dji.keysdk.AirLinkKey;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import dji.log.DJILog;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class M200V3LvProxyManager extends M200V2LvProxyManager {
    private static final String TAG;
    private static final VideoStreamSource[] dFp;
    private DJIKey dFq;
    private DJIKey dFr;
    private DJIKey dFs;
    protected List dFt;
    private Disposable dFu;
    protected boolean dFv;
    private Object dFw;

    static {
    }

    public M200V3LvProxyManager() {
        this.dFt = new ArrayList();
        this.dFw = new Object() {
            final M200V3LvProxyManager dFx;

            public void onStartVideoCompare(Boolean boolean0) {
            }
        };
        this.dFq = AirLinkKey.createOcuSyncLinkKey("AvailableVideoStreams");
        this.dFr = ProductKey.create("ModelName");
        this.dFs = AirLinkKey.createOcuSyncLinkKey("OtherRoleSdrVideoStreamCameras");
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void Ll(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    public void Lllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected List Llllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager
    protected List Uuuuuuuuu(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void Uuuuuuuuuuu(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager
    protected boolean Uuuuuuuuuuuu(List list0) {
    }

    private LiveVideoStream[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream[] arr_liveVideoStream) {
    }

    public LiveVideoStream[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream[] arr_liveVideoStream) {
    }

    private LiveVideoStream[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream[] arr_liveVideoStream) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream[] arr_liveVideoStream) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream[] arr_liveVideoStream) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void awM() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager
    protected void awN() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager
    protected void awO() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager
    protected void awT() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager
    protected void axa() {
    }

    protected void axe() {
    }

    private void axf() {
    }

    private void axg() {
        if(this.dFg != null && !this.dFv && !this.awV()) {
            int v = 0;
            for(Object object0: this.dFg) {
                CameraVideoStream cameraVideoStream0 = (CameraVideoStream)object0;
                if(cameraVideoStream0 == null || cameraVideoStream0.cWo() == CameraType.OTHER) {
                    continue;
                }
                ++v;
            }
            if(this.dFu != null && !this.dFu.isDisposed()) {
                this.dFu.dispose();
            }
            if(v == 0) {
                this.dFu = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.M200V3LvProxyManager.gKEhZ1ecGU_1KdDweGwJksc8q04(this), 1000L, TimeUnit.MILLISECONDS);
                this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dFu);
            }
        }
    }

    private void axh() {
    }

    private boolean axi() {
        return (DJIVideoChannelManager.jyn) && this.dFe != CameraIndex.UNKNOWN;
    }

    private void axj() {
    }

    public static void lambda$gKEhZ1ecGU_1KdDweGwJksc8q04(M200V3LvProxyManager m200V3LvProxyManager0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    public void onCreate() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    public void onResume() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200V2LvProxyManager
    public void transformValue(DJIKey dJIKey0, Object object0) {
        super.transformValue(dJIKey0, object0);
        if(!this.dFq.equals(dJIKey0) && !this.dFr.equals(dJIKey0)) {
            if(this.dFs.equals(dJIKey0)) {
                this.dFt.clear();
                if(((CameraVideoStream[])object0) != null && ((CameraVideoStream[])object0).length >= 2) {
                    DJILog.logWriteD("M200V3ProxyManager", "other videos = " + V_JsonUtil.toJson(((CameraVideoStream[])object0)[0]) + " " + V_JsonUtil.toJson(((CameraVideoStream[])object0)[1]), "M200V3ProxyManager");
                    this.dFt.add(((CameraVideoStream[])object0)[0]);
                    this.dFt.add(((CameraVideoStream[])object0)[1]);
                }
                this.axe();
                return;
            }
            if(this.dFi.equals(dJIKey0)) {
                this.axg();
                return;
            }
        }
        else {
            if(this.dtQ.getValue(this.dFr) == null) {
                return;
            }
            List list0 = this.dEP.acL();
            if(this.dEU.equals(list0)) {
                return;
            }
            this.Lllll(list0);
            this.awN();
        }
    }
}

