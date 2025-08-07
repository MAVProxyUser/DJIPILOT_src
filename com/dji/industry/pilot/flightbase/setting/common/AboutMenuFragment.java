package com.dji.industry.pilot.flightbase.setting.common;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.PayloadDeviceType;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.GimbalKey;
import dji.keysdk.ProductKey;
import dji.keysdk.RemoteControllerKey;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.uas.RidWorkingStatusPush;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;

public class AboutMenuFragment extends MenuFragment implements KeyView {
    private static final String TAG;
    private final int dOc;
    private final int dOd;
    private static final int dQa;
    private static final int dQb;
    private static final String dQc;
    private Presenter dQd;
    private PayloadDeviceType dQe;
    private PayloadDeviceType dQf;
    private PayloadDeviceType dQg;
    private DJIKey dQh;
    private DJIKey dQi;
    private DJIKey dQj;
    private DJIKey dQk;
    private DJIKey dQl;
    private DJIKey dQm;
    private DJIKey dQn;
    private DJIKey dQo;
    private DJIKey dQp;
    private DJIKey dQq;
    private String dQr;
    private RidWorkingStatusPush dQs;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey dtR;
    private DJIKey dwe;
    private DJIKey dwg;
    TextCell mAppVerCell;
    LinearLayout mBatterVersionLayout;
    TextCell mBsVerCell;
    TextCell mCamera1VerCell;
    TextCell mCamera2VerCell;
    TextCell mCamera3VerCell;
    TextCell mFlycRidSerialCell;
    TextCell mFlycSerialCell;
    TextCell mGimbal1VerCell;
    TextCell mGimbal2VerCell;
    TextCell mGimbal3VerCell;
    TextCell mRcSerialCell;
    TextCell mRcVerCell;
    TextCell mRtkSerialCell;
    TextCell mSkyport1Sn;
    TextCell mSkyport1Version;
    TextCell mSkyport2Sn;
    TextCell mSkyport2Version;
    TextCell mSkyport3Sn;
    TextCell mSkyport3Version;
    TextCell mXT2CameraVerCell;

    public AboutMenuFragment() {
        this.dOc = 6;
        this.dOd = 2;
        this.dQs = new RidWorkingStatusPush();
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Model model0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dQd.g(cameraIndex0).subscribe(new -..Lambda.AboutMenuFragment.BNgOld0CHpiJUNYwQpVLgjGtHcU(this, cameraIndex0)));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dQd.Illllllllllllllllll(cameraIndex0).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.AboutMenuFragment.WlRsfg7lB1JZkb2v0LGUWdzPSRw(this, cameraIndex0)));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dQd.Illlllllllllllllllll(cameraIndex0).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.AboutMenuFragment.kmBzD9TasQX1GrCuCgMUEZtpQkI(this, cameraIndex0)));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dQd.Illllllllllllllllllll(cameraIndex0).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.AboutMenuFragment.8snZsjbCz32pp36IZbMlmLh80OM(this, cameraIndex0)));
        if(this.dQd.Kkkkkkkkkkkkkk(cameraIndex0)) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dQd.h(cameraIndex0).subscribe(new -..Lambda.AboutMenuFragment.mWkDX7FNB5UtzrRj7RNQ9YgYDLM(this)));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, String s) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, String s) throws Exception {
        if(!TextUtils.isEmpty(s)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, s);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, String s) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z, String s) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextCell textCell0, String s) throws Exception {
        textCell0.setVisibility(0);
        if(!TextUtils.isEmpty(s)) {
            textCell0.setContent(s);
            return;
        }
        textCell0.setContent("");
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextCell textCell0, Throwable throwable0) throws Exception {
        textCell0.setVisibility(8);
        this.mBatterVersionLayout.removeView(textCell0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, PayloadDeviceType payloadDeviceType0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, String s) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadDeviceType payloadDeviceType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, String s, String s1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter commonMenuContract$Presenter0) {
        this.dQd = commonMenuContract$Presenter0;
    }

    private void aBk() {
    }

    private void aBl() {
    }

    private void aBm() {
    }

    public Presenter aBn() {
        return this.dQd;
    }

    private void aBo() {
    }

    private void amQ() {

        class com.dji.industry.pilot.flightbase.setting.common.AboutMenuFragment.1 implements Consumer {
            final AboutMenuFragment dQt;

            com.dji.industry.pilot.flightbase.setting.common.AboutMenuFragment.1(AboutMenuFragment aboutMenuFragment0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void eY(String s) throws Exception {
            }
        }

    }

    private void asD() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
        return "About";
    }

    private void d(CameraIndex cameraIndex0) {
    }

    private void e(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public void hj(String s) {
    }

    public void hk(String s) {
    }

    public void hl(String s) {
        this.mRcSerialCell.setContent(s);
    }

    public void hm(String s) {
    }

    private void hn(String s) throws Exception {
    }

    private void ho(String s) throws Exception {
    }

    private void hp(String s) throws Exception {
    }

    private void hq(String s) throws Exception {
        this.dQr = s;
        this.hj(s);
        this.aBo();
    }

    public static void lambda$8jJMzOkGw-vWJ3o4P5DkJWZFUOk(AboutMenuFragment aboutMenuFragment0, String s) {
        aboutMenuFragment0.hq(s);
    }

    public static void lambda$8snZsjbCz32pp36IZbMlmLh80OM(AboutMenuFragment aboutMenuFragment0, CameraIndex cameraIndex0, String s) {
        aboutMenuFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, s);
    }

    public static void lambda$AX8zJYPWFqmpX6-5-fb7kCfz8U8(AboutMenuFragment aboutMenuFragment0, String s) {
    }

    public static void lambda$BNgOld0CHpiJUNYwQpVLgjGtHcU(AboutMenuFragment aboutMenuFragment0, CameraIndex cameraIndex0, String s) {
    }

    public static void lambda$GctIwuLZXIW2hjsaQLC4VD0vn9U(AboutMenuFragment aboutMenuFragment0, TextCell textCell0, Throwable throwable0) {
    }

    public static void lambda$NGXaLnNbC6bFCVe2u932QKchppw(AboutMenuFragment aboutMenuFragment0, String s) {
    }

    public static void lambda$WlRsfg7lB1JZkb2v0LGUWdzPSRw(AboutMenuFragment aboutMenuFragment0, CameraIndex cameraIndex0, PayloadDeviceType payloadDeviceType0) {
    }

    public static void lambda$kmBzD9TasQX1GrCuCgMUEZtpQkI(AboutMenuFragment aboutMenuFragment0, CameraIndex cameraIndex0, String s) {
    }

    public static void lambda$mWkDX7FNB5UtzrRj7RNQ9YgYDLM(AboutMenuFragment aboutMenuFragment0, String s) {
    }

    public static void lambda$tuT9izORGqnHzNQWCXYuXe2yHBA(AboutMenuFragment aboutMenuFragment0, Model model0) {
    }

    public static void lambda$vNtfBruNrGVaap0fGMXnXEtxkUo(AboutMenuFragment aboutMenuFragment0, CameraIndex cameraIndex0, boolean z, String s) {
        aboutMenuFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, z, s);
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dtR = ProductKey.create("ModelName");
        this.dQh = FlightControllerKey.createRTKKey("RtkConnectType");
        this.dwg = FlightControllerKey.createRTKKey("RTKBaseStationConnectionState");
        this.dQi = FlightControllerKey.createRTKKey("FirmwareVersion");
        this.dQj = FlightControllerKey.createRTKKey("SerialNumber");
        this.dwe = RemoteControllerKey.create("MultiDeviceAggregationState");
        this.dQk = RemoteControllerKey.create("FirmwareVersion");
        this.dQl = GimbalKey.create("Connection", CameraIndex.CAMERA_1.gimbalIndex());
        this.dQm = GimbalKey.create("Connection", CameraIndex.CAMERA_2.gimbalIndex());
        this.dQn = GimbalKey.create("Connection", CameraIndex.CAMERA_3.gimbalIndex());
        this.dQo = FlightControllerKey.create("SerialNumber");
        this.dQp = RemoteControllerKey.create("SerialNumber");
        this.dQq = FlightControllerKey.create("ridWorkingStatus");
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        if(this.dQd != null) {
            this.amQ();
        }
        this.asD();
        DJIEventBusUtil.getDefault().register(this);
        return this.ceR;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
        DJIEventBusUtil.getDefault().unregister(this);
        super.onDestroyView();
    }

    public void onEvent3MainThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
        this.drg.onStop();
        super.onStop();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.common.AboutMenuFragment.2 {
        static final int[] dfs;

        static {
        }
    }

}

