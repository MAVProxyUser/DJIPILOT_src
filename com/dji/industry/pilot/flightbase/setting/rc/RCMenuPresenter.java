package com.dji.industry.pilot.flightbase.setting.rc;

import com.dji.industry.pilot.data.model.RcModelName;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CustomButtonTag;
import com.dji.industry.pilot.domain.model.MasterSlaverVersion;
import com.dji.industry.pilot.domain.model.RCMappingStyle;
import com.dji.industry.pilot.domain.model.RcMasterSlaverState;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.remotecontroller.PairingState;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;

public class RCMenuPresenter implements Presenter {
    private final String TAG;
    private CompositeDisposable dTP;
    RemoteControllerInteractor dsQ;
    private MasterSlaverVersion eiC;
    private String eiU;
    private View eiV;
    private boolean eiW;
    KeyManagerDataRepository eiX;
    private CompositeDisposable eiY;
    private DJIKey eiZ;
    private DJIKey eja;
    private DJIKey ejb;
    private DJIKey ejc;
    private static final int ejd;
    private static final int eje;
    AircraftInteractor mAircraftInteractor;

    public RCMenuPresenter(View rCMenuContract$View0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private void O00000000(Throwable throwable0) throws Exception {
    }

    private void O000000000(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
        return this.dsQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerMode0).observeOn(AndroidSchedulers.eiu());
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle rCMappingStyle0) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle rCMappingStyle0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSlaverVersion masterSlaverVersion0) throws Exception {
    }

    private RemoteControllerMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSlaverVersion masterSlaverVersion0) throws Exception {
        this.eiC = masterSlaverVersion0;
        this.eiV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eiW, this.eiC);
        return GlobalParamsManager.getInstance().agy();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcMasterSlaverState rcMasterSlaverState0) throws Exception {
    }

    private static CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlGimbalBehavior controlGimbalBehavior0) throws Exception {
        if(controlGimbalBehavior0 == ControlGimbalBehavior.BOTH_MOVE) {
            return CameraIndex.ALL;
        }
        return controlGimbalBehavior0 == ControlGimbalBehavior.ONLY_RIGHT_MOVE ? CameraIndex.CAMERA_2 : CameraIndex.CAMERA_1;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomButtonTag customButtonTag0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1) {
    }

    private void Zzzz(Boolean boolean0) throws Exception {
    }

    private void Zzzzz(Boolean boolean0) throws Exception {
    }

    private void Zzzzzz(Boolean boolean0) throws Exception {
    }

    private ObservableSource Zzzzzzz(Boolean boolean0) throws Exception {
    }

    private void Zzzzzzzz(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public boolean aDt() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable aIY() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable aIZ() {
        return this.dsQ.Zp().observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(RemoteControllerMode.NORMAL);
    }

    private void aJB() {
    }

    private void aJC() {
    }

    private void aJD() {
    }

    private void aJE() {

        class com.dji.industry.pilot.flightbase.setting.rc.RCMenuPresenter.1 implements Function {
            int ejf;
            final RCMenuPresenter ejg;

            com.dji.industry.pilot.flightbase.setting.rc.RCMenuPresenter.1(RCMenuPresenter rCMenuPresenter0) {
            }

            private ObservableSource O0000000(Throwable throwable0) throws Exception {
            }

            public ObservableSource apply(Observable observable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public static ObservableSource lambda$52CmC8ro3g-QZgR1RWpv8sGgFbc(com.dji.industry.pilot.flightbase.setting.rc.RCMenuPresenter.1 rCMenuPresenter$10, Throwable throwable0) {
            }
        }

    }

    private void aJF() {
    }

    private boolean aJG() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable aJa() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable aJb() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable aJc() {
        return this.dsQ.Zs().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable aJd() {
        return this.dsQ.agH().observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable aJe() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public boolean aJf() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public boolean aJg() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public boolean aJh() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public boolean aJi() {
        return RcModelName.eE(this.getDisplayName());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public boolean aJj() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public void aJk() {
        this.aJC();
        this.aJE();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public String aJl() {
    }

    private static PairingState aQ(Object object0) throws Exception {
        return (PairingState)object0;
    }

    private static Boolean aR(Object object0) throws Exception {
    }

    private static Boolean aS(Object object0) throws Exception {
    }

    private static Boolean aT(Object object0) throws Exception {
    }

    private static ControlGimbalBehavior aU(Object object0) throws Exception {
        return (ControlGimbalBehavior)object0;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public boolean acg() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable agD() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable agF() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable agL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable agO() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable agm() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable agn() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable ago() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable agp() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable agq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable ahb() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public boolean aow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable asi() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable fa(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public String getDisplayName() {
        return this.eiU;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable hE(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable hF(String s) {
        return this.dsQ.eZ(s).observeOn(AndroidSchedulers.eiu());
    }

    private boolean hK(String s) {
    }

    private boolean hL(String s) {
    }

    private boolean hM(String s) {
        return ("DJI Smart Controller".equalsIgnoreCase(s)) || ("DJI Smart Controller Enterprise".equalsIgnoreCase(s));
    }

    private boolean hN(String s) {
    }

    public static boolean hO(String s) {
    }

    private void hP(String s) throws Exception {
    }

    private void hQ(String s) throws Exception {
    }

    private void hR(String s) throws Exception {
    }

    public static Boolean lambda$2KxwfZJ2PjNCBPe0WKHIerDIrAE(Object object0) {
    }

    public static void lambda$4cxAthLxardDrrXuOL28o6t1FNI(RCMenuPresenter rCMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$7UdGHkHgNBNd8kc_6BspWneeAmY(RCMenuPresenter rCMenuPresenter0, Throwable throwable0) {
    }

    public static ControlGimbalBehavior lambda$89kcsnQXQQvQxrSL2QuXLBOwHtY(Object object0) {
    }

    public static Integer lambda$H9m-TGEY3e4HU05NITDJIj9bXZ4(RCMappingStyle rCMappingStyle0) {
    }

    public static void lambda$K58ucQS-sPGnJqb7zTOX34qEDok(RCMenuPresenter rCMenuPresenter0, String s) {
    }

    public static boolean lambda$N_wHtMEnOO4zz3TyaFfJ2hGf9-Y(RCMappingStyle rCMappingStyle0) {
    }

    public static void lambda$Nd2xj7r6EyHqJ2KzfnYQ-ljX3Cs(RCMenuPresenter rCMenuPresenter0, CameraIndex cameraIndex0) {
    }

    public static void lambda$TI75m_VjYrZQ1Gx6RLovikgDVwI(RCMenuPresenter rCMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$VM_5gNnUsEz4zp6mhL8FcDI8qF0(RCMenuPresenter rCMenuPresenter0, RemoteControllerMode remoteControllerMode0) {
    }

    public static void lambda$WZCMHcGW15f4IehwN4u24V8N1Kk(RCMenuPresenter rCMenuPresenter0, MasterSlaverVersion masterSlaverVersion0) {
    }

    public static void lambda$Z6qWepOetkPR9IabCei7BLkWoCQ(RCMenuPresenter rCMenuPresenter0, RcMasterSlaverState rcMasterSlaverState0) {
        rCMenuPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rcMasterSlaverState0);
    }

    public static void lambda$aVn8zkdQQXyzI8q-oF1vRv6UAzY(RCMenuPresenter rCMenuPresenter0, String s) {
    }

    public static Boolean lambda$aztWmLaF1r50cn9qCeBgYLPkd3E(Object object0) {
    }

    public static void lambda$b0theVhcVrfz7oq7TVooRR2DzkE(RCMenuPresenter rCMenuPresenter0, Boolean boolean0) {
    }

    public static Boolean lambda$bzbobbsniH35ZJLiFoAyPF4iuuI(Object object0) {
    }

    public static void lambda$cCMqY6pCCgVn8JupJ6DDnosl7L0(RCMenuPresenter rCMenuPresenter0, Throwable throwable0) {
        rCMenuPresenter0.O000000000(throwable0);
    }

    public static PairingState lambda$d4gqDSKrxPZXVo5D62a9mQlv7pE(Object object0) {
    }

    public static void lambda$eRYpCrzt4VrOhd3ngTLM9Zyojfc(RCMenuPresenter rCMenuPresenter0, Boolean boolean0) {
        rCMenuPresenter0.Zzzzzz(boolean0);
    }

    public static void lambda$elUyeWp8Vlt76F4N1bSmTZopd34(RCMenuPresenter rCMenuPresenter0, String s) {
    }

    public static void lambda$h_e9v10y41wWFOXTnNmkC_rDmVA(RCMenuPresenter rCMenuPresenter0, CustomButtonTag customButtonTag0) {
    }

    public static ObservableSource lambda$hpdwOHnK7s-lKXy9hs6SGPvVuc8(RCMenuPresenter rCMenuPresenter0, Boolean boolean0) {
    }

    public static void lambda$lHn2HBAUe7mi5RH9XtjLKAjIAeE(RCMenuPresenter rCMenuPresenter0, Throwable throwable0) {
    }

    public static CameraIndex lambda$nNNCdFD2c6vAV7uStqLNFrRBaZo(ControlGimbalBehavior controlGimbalBehavior0) {
    }

    public static RemoteControllerMode lambda$xqGrYBn4yUUgsBzW3kVJE7CCS68(RCMenuPresenter rCMenuPresenter0, MasterSlaverVersion masterSlaverVersion0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$Presenter
    public Observable mL(int v) {
    }

    private void o(CameraIndex cameraIndex0) throws Exception {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onRcModeChangeEvent(RemoteControllerMode remoteControllerMode0) {
        if(remoteControllerMode0 != null) {
            this.aJE();
        }
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        if(this.dTP != null && !this.dTP.isDisposed()) {
            this.dTP.dispose();
        }
        this.aJF();
        RxBusUtil.unregister(this);
    }
}

