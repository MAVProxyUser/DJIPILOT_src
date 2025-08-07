package com.dji.industry.pilot.flightbase.livevideo;

import com.dji.frame.util.V_JsonUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.internal.airlink.CameraVideoStream;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;

public class M200V2LvProxyManager extends M200LvProxyManager implements KeyView {
    private static final String TAG;
    CameraRepository cNe;
    private static final int dFd;
    protected CameraIndex dFe;
    private boolean dFf;
    protected List dFg;
    private Disposable dFh;
    protected DJIKey dFi;
    private DJIKey dFj;
    private Disposable dFk;
    protected List dFl;
    CameraStreamRepository dFm;
    protected KeyPresenter dtQ;

    private void Illllll(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void Llll(List list0) {
    }

    protected boolean Uuuuuuu(List list0) {
    }

    private void Uuuuuuuu(List list0) {
    }

    protected List Uuuuuuuuu(List list0) {
        List list1 = new ArrayList();
        if(list0 != null && !list0.isEmpty()) {
            for(int v = 0; v < list0.size(); ++v) {
                CameraVideoStream cameraVideoStream0 = (CameraVideoStream)list0.get(v);
                CameraType settingsDefinitions$CameraType0 = cameraVideoStream0 == null ? null : cameraVideoStream0.cWo();
                if(settingsDefinitions$CameraType0 != null && settingsDefinitions$CameraType0 != CameraType.OTHER) {
                    list1.add(new LiveVideoStream(this.dFm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraVideoStream0.cWr())));
                }
                else {
                    list1.add(null);
                }
            }
        }
        return list1;
    }

    private void Uuuuuuuuuu(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected boolean Uuuuuuuuuuuu(List list0) {
        Boolean boolean0 = Boolean.valueOf(false);
        if(this.awZ()) {
            return false;
        }
        if(list0 != null && list0.size() != 0) {
            CameraIndex[] arr_cameraIndex = new CameraIndex[2];
            for(int v = 0; v < list0.size() && v < 2; ++v) {
                arr_cameraIndex[v] = list0.get(v) == null ? CameraIndex.UNKNOWN : ((LiveVideoStream)list0.get(v)).getCameraIndex();
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_cameraIndex);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_cameraIndex);
            DJILog.d("M200V2LvProxyManager", "realSetSDRVideoCameras = " + V_JsonUtil.toJson(arr_cameraIndex), new Object[0]);
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dEQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_cameraIndex).retry(2L).onErrorReturnItem(boolean0).subscribe());
            return true;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dEQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CameraIndex[]{null, null}).retry(1L).onErrorReturnItem(boolean0).subscribe());
        return true;
    }

    private static Boolean Wwwwwwwwwwwwwwwwwww(Object[] arr_object) throws Exception {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex[] arr_cameraIndex) {
        if(arr_cameraIndex[0] == CameraIndex.FPV) {
            arr_cameraIndex[0] = arr_cameraIndex[1];
            arr_cameraIndex[1] = CameraIndex.FPV;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex[] arr_cameraIndex) {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoCameraParam videoCameraParam0) {
    }

    private void a(CameraIndex cameraIndex0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void atQ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    public void awH() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void awN() {
        if(this.awZ()) {
            this.axa();
            return;
        }
        if(this.awV()) {
            this.awY();
            return;
        }
        super.awN();
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void awO() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void awP() {
    }

    protected void awT() {
    }

    private boolean awU() {
    }

    public boolean awV() {
    }

    protected void awW() {
        List list0 = this.awX();
        if(list0 != null && !list0.isEmpty()) {
            this.Uuuuuuuuuu(list0);
            return;
        }
        this.axa();
    }

    private List awX() {
    }

    protected void awY() {
    }

    protected boolean awZ() {
    }

    protected void axa() {
    }

    protected boolean axb() {
    }

    protected void axc() {
    }

    private void axd() {
        this.axa();
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    protected void initKeyListener() {
    }

    public static void lambda$H8Y9BSZsRMT4_rW8NQBSMvnvN5E(M200V2LvProxyManager m200V2LvProxyManager0, CameraIndex cameraIndex0) {
    }

    public static void lambda$Ib-5Avd1BoB4-JqtTU4xDfI-368(M200V2LvProxyManager m200V2LvProxyManager0, Throwable throwable0) {
        m200V2LvProxyManager0.Kkkkkkkkkkkkkkkkkk(throwable0);
    }

    public static Boolean lambda$LkedOoxCmymv21iXxl1rNFgU3zw(Object[] arr_object) {
        return M200V2LvProxyManager.Wwwwwwwwwwwwwwwwwww(arr_object);
    }

    public static ObservableSource lambda$cS9mLI2ghTFET5Sn4ReWq9OZc24(Observable observable0) {
    }

    public static void lambda$gFVbG72PuMwp095tLBnv6YqtjxM(M200V2LvProxyManager m200V2LvProxyManager0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.M200LvProxyManager
    public void onDestroy() {
    }

    private boolean sometimesNaive(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(this.dFi.equals(dJIKey0)) {
            this.dFg.clear();
            if(((CameraVideoStream[])object0) != null && ((CameraVideoStream[])object0).length >= 2) {
                DJILog.logWriteD("M200V2LvProxyManager", "videos = " + V_JsonUtil.toJson(((CameraVideoStream[])object0)), "M200V2LvProxyManager");
                for(int v = 0; v < ((CameraVideoStream[])object0).length; ++v) {
                    this.dFg.add(((CameraVideoStream[])object0)[v]);
                }
            }
            if(!this.awV()) {
                this.awW();
                return;
            }
        }
        else if(this.dFj.equals(dJIKey0)) {
            if(this.dFf == ((Boolean)object0).booleanValue()) {
                return;
            }
            this.dFf = ((Boolean)object0).booleanValue();
            if(this.awV()) {
                if(this.dFe != null && this.dFe != CameraIndex.UNKNOWN) {
                    this.awY();
                    return;
                }
                return;
            }
            this.awW();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

