package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import com.dji.frame.util.V_JsonUtil;
import com.dji.industry.pandora.uikit.dialog.BubbleDialog;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcGimbalStateListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.utils.GimbalSourceManager;
import com.dji.industry.pilot.utils.Navigator;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.gimbal.BothControlGimbals;
import dji.keysdk.DJIKey;
import dji.keysdk.RemoteControllerKey;
import dji.log.DJILog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MultiCtrlGimbalsPopupWindow extends PopupWindow implements KeyView, MultiRcGimbalStateListener {
    private static final String TAG;
    private CompositeDisposable cCd;
    private KeyPresenter drg;
    CameraRepository feW;
    private DJIKey feX;
    private DJIKey feY;
    private DJIKey feZ;
    private DJIKey ffa;
    private DJIKey ffb;
    private DJIKey ffd;
    private boolean[] ffe;
    private DJIKey fff;
    private BothControlGimbals ffg;
    MultiGimbalView mTvGimbalState1;
    MultiGimbalView mTvGimbalState2;
    MultiGimbalView mTvGimbalState3;

    static {
        MultiCtrlGimbalsPopupWindow.TAG = "MultiCtrlGimbalsPopupWindow";
    }

    public MultiCtrlGimbalsPopupWindow(Context context0) {
    }

    private void A(CameraIndex cameraIndex0) {
        BubbleDialog bubbleDialog0 = new BubbleDialog(new Builder(Navigator.getCurrentActivity()).Kkkkkkkkk("You do not have control over this gimbal. Tap to gain control and connect gimbal").gA(0x7F1100E0).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MultiCtrlGimbalsPopupWindow.5nIZ4ClTxamqjwcqWopugfz8VrA(this, cameraIndex0)).fZ(0x7F07038D).ga(0x7F07038C));  // string:app_cancel "Cancel"
        bubbleDialog0.fR(0);
        bubbleDialog0.w(this.G(cameraIndex0));
    }

    private void B(CameraIndex cameraIndex0) {
        if(CameraIndex.CAMERA_1.equals(cameraIndex0)) {
            if(this.ffe[0]) {
                ToastBox.iT(0x7F1113D9);  // string:multi_rc_can_not_surpass_gca "Unable to obtain current gimbal control"
                return;
            }
        }
        else if(CameraIndex.CAMERA_2.equals(cameraIndex0)) {
            if(this.ffe[1]) {
                ToastBox.iT(0x7F1113D9);  // string:multi_rc_can_not_surpass_gca "Unable to obtain current gimbal control"
                return;
            }
        }
        else if((CameraIndex.CAMERA_3.equals(cameraIndex0)) && (this.ffe[2])) {
            ToastBox.iT(0x7F1113D9);  // string:multi_rc_can_not_surpass_gca "Unable to obtain current gimbal control"
            return;
        }
        RemoteControllerKey remoteControllerKey0 = RemoteControllerKey.create("MultiRcControlAuthoritySurpass");
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerKey0, new Object[]{new ArrayList(Collections.singletonList(GimbalSourceManager.getInstance().af(cameraIndex0)))}).onErrorReturnItem(Boolean.valueOf(false)).observeOn(AndroidSchedulers.eiu()).subscribe(-..Lambda.MultiCtrlGimbalsPopupWindow.sOm-LuqBDThDTQLjIj2Y6qnKhTM.INSTANCE));
    }

    private void C(CameraIndex cameraIndex0) {
        List list0 = this.bhd();
        MultiGimbalView multiGimbalView0 = this.G(cameraIndex0);
        if(multiGimbalView0 == null) {
            return;
        }
        if(list0.isEmpty()) {
            multiGimbalView0.setState(3);
            return;
        }
        multiGimbalView0.setState(4);
        this.bhc();
        list0.add(cameraIndex0);
        DJILog.d(MultiCtrlGimbalsPopupWindow.TAG, "select = " + V_JsonUtil.Kkkkkkk(list0), new Object[0]);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, list0);
    }

    private void D(CameraIndex cameraIndex0) {
    }

    private boolean E(CameraIndex cameraIndex0) {
    }

    private void F(CameraIndex cameraIndex0) {
    }

    private MultiGimbalView G(CameraIndex cameraIndex0) {
    }

    private int H(CameraIndex cameraIndex0) {
    }

    private void Ooo(Context context0) {
    }

    private void Oooooooooo(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.B(cameraIndex0);
    }

    private int Xxxxxxxxxxx(CameraIndex cameraIndex0) {
    }

    private void asD() {
    }

    private void bI(Boolean boolean0) throws Exception {
    }

    private static void bJ(Boolean boolean0) throws Exception {
    }

    private void bhb() {
    }

    private void bhc() {
    }

    private List bhd() {
    }

    @Override  // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        this.drg.onStop();
        if(this.cCd != null && !this.cCd.isDisposed()) {
            this.cCd.dispose();
        }
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private CameraIndex kS(int v) {
    }

    public static void lambda$5nIZ4ClTxamqjwcqWopugfz8VrA(MultiCtrlGimbalsPopupWindow multiCtrlGimbalsPopupWindow0, CameraIndex cameraIndex0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$UHAzYXW8gWtmQ5QKziSQJJRs4sk(MultiCtrlGimbalsPopupWindow multiCtrlGimbalsPopupWindow0) {
    }

    public static void lambda$sOm-LuqBDThDTQLjIj2Y6qnKhTM(Boolean boolean0) {
    }

    public static void lambda$u16z09fxsodOgab-vtoOJwgLhLE(MultiCtrlGimbalsPopupWindow multiCtrlGimbalsPopupWindow0, Boolean boolean0) {
    }

    public void onClick(View view0) {
    }

    public void onClickBack() {
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$MultiRcGimbalStateListener
    public void onMultiRcControlGimbalStateChanged(MultiRcAuthority multiRcAuthority0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(this.feX.equals(dJIKey0)) {
            this.F(CameraIndex.CAMERA_1);
            return;
        }
        if(this.feY.equals(dJIKey0)) {
            this.F(CameraIndex.CAMERA_2);
            return;
        }
        if(this.feZ.equals(dJIKey0)) {
            this.F(CameraIndex.CAMERA_3);
            return;
        }
        if(this.ffa.equals(dJIKey0)) {
            boolean[] arr_z = this.ffe;
            arr_z[0] = CameraMode.MEDIA_DOWNLOAD.equals(((CameraMode)object0));
            return;
        }
        if(this.ffb.equals(dJIKey0)) {
            boolean[] arr_z1 = this.ffe;
            arr_z1[1] = CameraMode.MEDIA_DOWNLOAD.equals(((CameraMode)object0));
            return;
        }
        if(this.ffd.equals(dJIKey0)) {
            boolean[] arr_z2 = this.ffe;
            arr_z2[2] = CameraMode.MEDIA_DOWNLOAD.equals(((CameraMode)object0));
            return;
        }
        if(this.fff.equals(dJIKey0)) {
            this.ffg = (BothControlGimbals)object0;
            DJILog.d(MultiCtrlGimbalsPopupWindow.TAG, "update multi gimbals " + V_JsonUtil.toJson(this.ffg), new Object[0]);
            this.bhb();
        }
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.MultiCtrlGimbalsPopupWindow.1 {
        static final int[] dfs;

        static {
            com.dji.industry.pilot.manualflight.livevideo.widgets.MultiCtrlGimbalsPopupWindow.1.dfs = new int[CameraIndex.values().length];
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.MultiCtrlGimbalsPopupWindow.1.dfs[CameraIndex.CAMERA_1.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.MultiCtrlGimbalsPopupWindow.1.dfs[CameraIndex.CAMERA_2.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.MultiCtrlGimbalsPopupWindow.1.dfs[CameraIndex.CAMERA_3.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

