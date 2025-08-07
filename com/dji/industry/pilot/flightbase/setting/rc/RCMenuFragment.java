package com.dji.industry.pilot.flightbase.setting.rc;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView.OnEditorActionListener;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell.OnValueChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.exception.ComponentException;
import com.dji.industry.pilot.data.exception.ErrorCode.MasterSlaverError;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.MasterSlaverVersion;
import com.dji.industry.pilot.domain.model.RcMasterSlaverState;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.SpinnerObserver;
import com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnDialog;
import com.dji.industry.pilot.flightbase.setting.rc.util.RcCommonUtils;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import dji.common.remotecontroller.PairingState;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeoutException;

public class RCMenuFragment extends MenuFragment implements OnValueChangedListener, OnItemSelectedListener, KeyView, View {
    private static final String TAG;
    private DJIKey cBS;
    private DJIKey dSy;
    private KeyPresenter drg;
    private short eiA;
    private short eiB;
    private MasterSlaverVersion eiC;
    private RcProCustomBtnDialog eij;
    public static int eik;
    private int eil;
    private SimpleDialog eim;
    private boolean ein;
    private RcMasterSlaverState eio;
    private int[] eip;
    private final String eiq;
    private final int eir;
    private int eis;
    private TextView.OnEditorActionListener eit;
    private TextView.OnEditorActionListener eiu;
    private boolean eiv;
    private boolean eiw;
    private Disposable eix;
    private CameraIndex eiy;
    Presenter eiz;
    private boolean hasGimbalControl;
    ImageView mC1C2ImgDes;
    SpinnerCell mC1Spinner;
    SpinnerCell mC2Spinner;
    TextCell mLcdScreenTc;
    TextView mMasterSlaveContentTv;
    TextView mMasterSlaveTitleTv;
    RelativeLayout mRCCustomized;
    android.view.View mRCCustomizedDivider;
    TextCell mRc5DTextCell;
    TextCell mRcCalibrationTc;
    TextCell mRcContrlModeTextCell;
    Button mRcLinkBtn;
    android.view.View mRcLinkDivider;
    TextView mRcMasterIDTv;
    android.view.View mRcMasterSlaveDivider;
    android.view.View mRcMasterSlaveInV1InfoDivider;
    RelativeLayout mRcMasterSlaveInV1InfoLayout;
    android.view.View mRcMasterSlaveInV2InfoDivider;
    RelativeLayout mRcMasterSlaveInV2InfoLayout;
    RelativeLayout mRcMasterSlaveLayout;
    Button mRcMasterSlaveReqGimbalBtn;
    android.view.View mRcMasterSlaveReqGimbalDivider;
    Button mRcMasterSlaveSearchBtn;
    android.view.View mRcMasterSlaveSearchDivider;
    SpinnerCell mRcMasterSlaveSpc;
    EditorCell mRcMasterSlaverAuthCell;
    TextView mRcMasterSlaverConnectedTv;
    EditText mRcMasterSlaverNameCell;
    EditText mRcMasterSlaverPswCell;
    TextView mRcMasterSlaverPswTv;
    TextCell mRcProTextCell;
    TextCell mRcSlaveContrlModeTextCell;
    TextView mRcSlaverIDTv;

    static {
    }

    private void IIlllll(Boolean boolean0) throws Exception {
        this.hideLoadingDialog();
        ToastBox.iT((boolean0.booleanValue() ? 0x7F111741 : 0x7F11173F));  // string:rc_release_success "Released gimbal control successfully."
        this.mRcMasterSlaveReqGimbalBtn.setText((boolean0.booleanValue() ? 0x7F111743 : 0x7F111740));  // string:rc_request_gibal_control "Request Gimbal Control"
        this.hasGimbalControl = boolean0.booleanValue() ^ 1;
    }

    private ObservableSource Kk(Long long0) throws Exception {
    }

    private void Llllllll(Boolean boolean0) throws Exception {
        this.hasGimbalControl = boolean0.booleanValue();
        this.hideLoadingDialog();
        ToastBox.iT((boolean0.booleanValue() ? 0x7F111745 : 0x7F111742));  // string:rc_request_success "Requested gimbal control successfully."
        this.mRcMasterSlaveReqGimbalBtn.setText((!this.ein || !boolean0.booleanValue() ? 0x7F111743 : 0x7F111740));  // string:rc_request_gibal_control "Request Gimbal Control"
    }

    private void Mmmmm(int v, int v1) {
    }

    private void Mmmmmm(int v, int v1) {
    }

    private void O0000000000(Throwable throwable0) throws Exception {
        this.hideLoadingDialog();
        if((throwable0 instanceof TimeoutException)) {
            ToastBox.iT(0x7F111746);  // string:rc_request_timeout "Response Timeout"
            return;
        }
        if((throwable0 instanceof ComponentException)) {
            if(MasterSlaverError.REJECTED.getCode() == ((ComponentException)throwable0).getCode()) {
                ToastBox.iT(0x7F111744);  // string:rc_request_refuse "Master Refused"
                return;
            }
            if(MasterSlaverError.GETTED.getCode() == ((ComponentException)throwable0).getCode()) {
                ToastBox.iT(0x7F11171D);  // string:rc_has_gimbal_control "Current controller already has gimbal control."
                this.hasGimbalControl = true;
                return;
            }
            if(MasterSlaverError.TIMEOUT.getCode() == ((ComponentException)throwable0).getCode()) {
                ToastBox.iT(0x7F111746);  // string:rc_request_timeout "Response Timeout"
                return;
            }
            ToastBox.iT(0x7F111742);  // string:rc_request_failure "Failed to request gimbal control."
            return;
        }
        ToastBox.iT(0x7F111742);  // string:rc_request_failure "Failed to request gimbal control."
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void UJ() {
        this.eiz.aJk();
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void UK() {
    }

    private void Wwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    private boolean Wwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void Wwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    private int Wwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
        Disposable disposable0 = (this.eiC == MasterSlaverVersion.V4 ? this.eiz.Wwwwwwwwwwwwwwwwwwwwwww(remoteControllerMode0) : this.eiz.agm()).subscribe(new -..Lambda.RCMenuFragment.Re5PDn7PtMbNcgWUGjFnr32cxv0(this));
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Boolean boolean0) throws Exception {
        if((boolean0.booleanValue()) && this.eiC == MasterSlaverVersion.V3) {
            this.pa(0x7F11034C);  // string:dialog_message_change_mode_rc_repairing "Switched successfully. Relink?"
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0.booleanValue(), v, v1);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.Mmmmmm(v, v1);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0) {
        if(this.eix != null && !this.eix.isDisposed()) {
            this.eix.dispose();
        }
        if(commonAlertDialog0 != null && (commonAlertDialog0.isShowing())) {
            try {
                commonAlertDialog0.dismiss();
            }
            catch(Exception exception0) {
                DJILog.saveLog(("countDownDialog.dismiss has error:" + exception0.getMessage()), "RCMenuFragment");
            }
        }
        this.aJt();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1) {
        this.eiA = v;
        this.eiB = v1;
        int v2 = this.pc(((int)v));
        int v3 = this.pc(((int)v1));
        if(v2 >= 0 && v2 <= this.mC1Spinner.getEntryCount()) {
            this.mC1Spinner.setOnItemSelectedListener(null);
            this.mC1Spinner.iL(v2);
        }
        else if(v2 < 0) {
            this.mC1Spinner.setOnItemSelectedListener(null);
            this.mC1Spinner.iL(this.mC1Spinner.getEntryCount() - 1);
        }
        if(v3 >= 0 && v3 <= this.mC2Spinner.getEntryCount()) {
            this.mC2Spinner.setOnItemSelectedListener(null);
            this.mC2Spinner.iL(v3);
        }
        else if(v3 < 0) {
            this.mC2Spinner.setOnItemSelectedListener(null);
            this.mC2Spinner.iL(this.mC2Spinner.getEntryCount() - 1);
        }
        this.mC1Spinner.setOnItemSelectedListener(this);
        this.mC2Spinner.setOnItemSelectedListener(this);
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSlaverVersion masterSlaverVersion0) {
        switch(com.dji.industry.pilot.flightbase.setting.rc.RCMenuFragment.3.eiF[masterSlaverVersion0.ordinal()]) {
            case 1: {
                return Arrays.asList(this.getResources().getStringArray(0x7F030085));  // array:rc_master_slaver_v3_mode
            }
            case 2: {
                return Arrays.asList(this.getResources().getStringArray(0x7F030086));  // array:rc_master_slaver_v4_mode
            }
            default: {
                return Arrays.asList(this.getResources().getStringArray(0x7F030084));  // array:rc_master_slaver_mode
            }
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMenuFragment rCMenuFragment0, RemoteControllerMode remoteControllerMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMenuFragment rCMenuFragment0, CommonAlertDialog commonAlertDialog0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0, PairingState pairingState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int[] arr_v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.EditorCell$OnValueChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0, int v, int v1) {
        if(editorCell0.getId() == 0x7F0A0AEB) {  // id:rc_auth_cell
            this.pd(v1);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcMasterSlaverState rcMasterSlaverState0) {
        if(rcMasterSlaverState0 != null && !rcMasterSlaverState0.equals(this.eio)) {
            this.mRcMasterIDTv.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F11172D, new Object[]{(TextUtils.isEmpty(rcMasterSlaverState0.getMasterId()) ? "null" : rcMasterSlaverState0.getMasterId())}));  // string:rc_master_id "Master ID: %s"
            if(!TextUtils.isEmpty(rcMasterSlaverState0.getSlaveId()) && !"null".equalsIgnoreCase(rcMasterSlaverState0.getSlaveId())) {
                this.mRcSlaverIDTv.setVisibility(0);
                this.mRcSlaverIDTv.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111752, new Object[]{rcMasterSlaverState0.getSlaveId()}));  // string:rc_slaver_id "Slave ID: %s"
            }
            else {
                this.mRcSlaverIDTv.setVisibility(4);
            }
            this.mRcMasterSlaverConnectedTv.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111716, new Object[]{(rcMasterSlaverState0.isConnected() ? "on" : "off")}));  // string:rc_conn_status "Connection Status: %s"
            this.oY((TextUtils.isEmpty(rcMasterSlaverState0.getAuthorizationCode()) ? -1 : Integer.parseInt(rcMasterSlaverState0.getAuthorizationCode())));
            this.eio = rcMasterSlaverState0;
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, MasterSlaverVersion masterSlaverVersion0) {
    }

    private void Xx(Boolean boolean0) throws Exception {
        this.hideLoadingDialog();
        if(boolean0.booleanValue()) {
            ToastBox.iT(0x7F111750);  // string:rc_setting_success "Set successfully."
            return;
        }
        ToastBox.iT(0x7F11174E);  // string:rc_setting_failure "Failed to set, please try again."
    }

    private void Zzzzzzzzz(Boolean boolean0) throws Exception {

        class com.dji.industry.pilot.flightbase.setting.rc.RCMenuFragment.2 implements OnClickListener {
            final RCMenuFragment eiD;
            final CommonAlertDialog eiE;

            com.dji.industry.pilot.flightbase.setting.rc.RCMenuFragment.2(RCMenuFragment rCMenuFragment0, CommonAlertDialog commonAlertDialog0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void Zzzzzzzzzz(Boolean boolean0) throws Exception {
    }

    private void Zzzzzzzzzzz(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void aJm() {
        this.mRcMasterSlaveInV2InfoLayout.setVisibility(8);
        this.mRcMasterSlaveInV2InfoDivider.setVisibility(8);
        this.mRcMasterSlaveInV1InfoLayout.setVisibility(8);
        this.mRcMasterSlaveInV1InfoDivider.setVisibility(8);
        this.mRcMasterSlaveSearchBtn.setVisibility(8);
        this.mRcMasterSlaveSearchDivider.setVisibility(8);
        this.mRcMasterSlaveReqGimbalBtn.setVisibility(8);
        this.mRcMasterSlaveReqGimbalDivider.setVisibility(8);
        this.mRcLinkBtn.setVisibility(0);
        this.mRcLinkDivider.setVisibility(0);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void aJn() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void aJo() {
        this.mRcMasterSlaveLayout.setVisibility(0);
        this.mRcMasterSlaveDivider.setVisibility(0);
        this.mRcMasterSlaverAuthCell.setVisibility(8);
        if(!ProductTypeUtils.isMultiRcSupported() && (RcCommonUtils.aLB())) {
            this.mRcContrlModeTextCell.setVisibility(8);
            this.mRcSlaveContrlModeTextCell.setVisibility(0);
        }
        else {
            this.mRcContrlModeTextCell.setVisibility(0);
            this.mRcSlaveContrlModeTextCell.setVisibility(8);
        }
        this.oZ(this.Wwwwwwwwwwwwwwwwwww((this.eiC == MasterSlaverVersion.V4 ? RemoteControllerMode.ChannelB : RemoteControllerMode.SLAVE)));
        if(this.eiC != MasterSlaverVersion.V3 && this.eiC != MasterSlaverVersion.V4) {
            this.mRcMasterSlaveSearchBtn.setVisibility(0);
            this.mRcMasterSlaveSearchDivider.setVisibility(0);
            this.mRcMasterSlaveReqGimbalBtn.setVisibility((!this.ein || (this.eiz.acg()) ? 0 : 8));
            this.mRcMasterSlaveReqGimbalDivider.setVisibility((!this.ein || (this.eiz.acg()) ? 0 : 8));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eiz.aJd().onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.RCMenuFragment.4Ju54UBq1y8vjBpDW-l-30Rq5cg(this)));
            this.mRcLinkBtn.setVisibility(8);
            this.mRcLinkDivider.setVisibility(8);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void aJp() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void aJq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void aJr() {
    }

    private void aJs() {
    }

    private void aJt() {
    }

    private void aJu() {
    }

    private void aJv() {
    }

    private void aJw() {
    }

    private void aJx() {
    }

    private void auz() {
        if(this.eim != null && (this.eim.isShowing())) {
            try {
                this.eim.dismiss();
            }
            catch(Exception unused_ex) {
            }
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
        return "Remote Controller Settings";
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void fx(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void fy(boolean z) {
        this.hasGimbalControl = z;
        this.mRcMasterSlaveReqGimbalBtn.setText((z ? 0x7F111740 : 0x7F111743));  // string:rc_release_gibal_control "Release Gimbal Control"
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void fz(boolean z) {
        this.mRcCalibrationTc.setVisibility((z ? 0 : 8));
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void hG(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void hH(String s) {
        this.mRcMasterSlaverPswCell.setText(s);
    }

    private void hI(String s) {
    }

    private void hJ(String s) {
    }

    private void initView() {
    }

    public static void lambda$0F7g7J0PK_Ua2t6-xmVpQaYMy2Y(RCMenuFragment rCMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$2uh-ZqdLSAji_mqOFcpSi6a1DiY(RCMenuFragment rCMenuFragment0, int v, Boolean boolean0) {
    }

    public static void lambda$4Ju54UBq1y8vjBpDW-l-30Rq5cg(RCMenuFragment rCMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$4SMIxdyvmVhE4v9aGRK1qk9n0CI(RCMenuFragment rCMenuFragment0, int v, int v1, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$9Aj-M76ln90V2t8VJ_Qj5u39U5Y(RCMenuFragment rCMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$EYQ1N-x9o087cONa9WZ3HcAtcPk(RCMenuFragment rCMenuFragment0, int v, int v1, Boolean boolean0) {
    }

    public static void lambda$JPCxWKghcvHhYRbsIPbkbOemTSo(RCMenuFragment rCMenuFragment0, Throwable throwable0) {
    }

    public static void lambda$L29NGU_4AVmosoTtN2rMQHlu9cg(RCMenuFragment rCMenuFragment0, Boolean boolean0) {
    }

    public static ObservableSource lambda$MNmSZlMuab_g92XU6RZDBQjXahk(RCMenuFragment rCMenuFragment0, Long long0) {
    }

    public static void lambda$QvAlr0DuBhLlm0F9R9xKiSdJ9lQ(RCMenuFragment rCMenuFragment0, RemoteControllerMode remoteControllerMode0) {
        rCMenuFragment0.Wwwwwwwwwwwwwwww(remoteControllerMode0);
    }

    public static void lambda$Re5PDn7PtMbNcgWUGjFnr32cxv0(RCMenuFragment rCMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$SIQBTtXEbkdr0jf-6DrbAumtu6w(RCMenuFragment rCMenuFragment0, CommonAlertDialog commonAlertDialog0, PairingState pairingState0) {
    }

    public static void lambda$VzOIGQ43LdutIxS4oRcG5uQp5vE(RCMenuFragment rCMenuFragment0, Boolean boolean0) {
        rCMenuFragment0.IIlllll(boolean0);
    }

    public static void lambda$_Zym0AnIJvICc1OIjtbw9DwYVYU(RCMenuFragment rCMenuFragment0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static boolean lambda$enOnvS1M-WX-fNHTm16PZUgK-eI(RCMenuFragment rCMenuFragment0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    public static boolean lambda$ud7HXKo7cUTi3XHrmZr-6bURemA(RCMenuFragment rCMenuFragment0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void n(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void oX(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void oY(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract$View
    public void oZ(int v) {
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
        if(v1 == v) {
            return;
        }
        switch(spinnerCell0.getId()) {
            case 0x7F0A0AEC: {  // id:rc_c1_spinner
                this.eiz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)this.eip[v1]), ((short)this.eip[this.mC2Spinner.getCurrentPosition()])).subscribe(new SpinnerObserver(this.mC1Spinner, v, this));
                return;
            }
            case 0x7F0A0AED: {  // id:rc_c2_spinner
                this.eiz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)this.eip[this.mC1Spinner.getCurrentPosition()]), ((short)this.eip[v1])).subscribe(new SpinnerObserver(this.mC2Spinner, v, this));
                return;
            }
            case 0x7F0A0B11: {  // id:rc_master_slave_spinner
                this.Mmmmm(v1, v);
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onRcConnected() {
        this.eiz.aJk();
        this.fz(true);
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onRcDisconnected() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onResume() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view0, Bundle bundle0) {
    }

    private void pa(int v) {
        CommonAlertDialog commonAlertDialog0 = new CommonAlertDialog(this.getContext());
        commonAlertDialog0.setContent(this.getString(v));
        commonAlertDialog0.Wwwwwwwwwwww(false, null);
        commonAlertDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnClickListener() {
            final RCMenuFragment eiD;

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        });
        commonAlertDialog0.show();
    }

    private RemoteControllerMode pb(int v) {
    }

    private int pc(int v) {
        for(int v1 = 0; true; ++v1) {
            int[] arr_v = this.eip;
            if(v1 >= arr_v.length) {
                return -1;
            }
            if(arr_v[v1] == v) {
                return v1;
            }
        }
        return -1;
    }

    private void pd(int v) {
        String s = String.valueOf(v);
        if(!TextUtils.isEmpty(s) && s.length() == 6) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eiz.hE(s).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.RCMenuFragment.2uh-ZqdLSAji_mqOFcpSi6a1DiY(this, v)));
            return;
        }
        ToastBox.iT(0x7F111714);  // string:rc_auth_code_length_warning "Input 6 digits"
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.rc.RCMenuFragment.3 {
        static final int[] eiF;

        static {
        }
    }

}

