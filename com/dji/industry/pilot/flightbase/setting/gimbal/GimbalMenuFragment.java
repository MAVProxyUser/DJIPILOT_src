package com.dji.industry.pilot.flightbase.setting.gimbal;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.thread.MainHandler;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.materialdialogs.internal.MDButton;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell.OnSeekBarChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.Axis;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.DiagnosticsError;
import com.dji.industry.pilot.domain.model.GimbalAdjustState;
import com.dji.industry.pilot.domain.model.GimbalAutoCalibrationState;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.gimbal.items.RollLineView;
import com.dji.industry.pilot.utils.FileProviderUtils;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.dji.industry.reporter.Reporter;
import com.hwangjr.rxbus.RxBus;
import dji.common.gimbal.GimbalMode;
import dji.common.gimbal.XPortState.DetectionResultOnAxis;
import dji.common.gimbal.XPortState.GimbalBalanceDetectionState;
import dji.common.gimbal.XPortState.GimbalCoaxialityDetectionState;
import dji.common.gimbal.XPortState.SuggestedDirectionAdjustment;
import dji.common.payload.PayloadDeviceType;
import dji.common.payload.PayloadProductPhase;
import dji.common.product.Model;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.GimbalKey;
import dji.keysdk.PayloadKey;
import dji.keysdk.ProductKey;
import dji.log.DJILog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class GimbalMenuFragment extends MenuFragment implements OnSeekBarChangeListener, OnItemSelectedListener, OnCheckedChangedListener, OnTabChangeListener, KeyView, View {
    private static final String TAG;
    private static final GimbalMode[] dVL;
    Presenter dVM;
    private SimpleDialog dVN;
    private SimpleDialog dVO;
    private SimpleDialog dVP;
    private SimpleDialog dVQ;
    private SimpleDialog dVR;
    private SimpleDialog dVS;
    private SimpleDialog dVT;
    private SimpleDialog dVU;
    private MDButton dVV;
    private ProgressBar dVW;
    private TextView dVX;
    private ProgressBar dVY;
    private TextView dVZ;
    private String[] dWA;
    private Disposable dWB;
    private RollLineView dWa;
    private GimbalBalanceDetectionState dWb;
    private GimbalCoaxialityDetectionState dWc;
    private int dWd;
    private int dWe;
    private int dWf;
    private boolean dWg;
    private boolean dWh;
    private boolean dWi;
    private DJIKey dWj;
    private DJIKey dWk;
    private DJIKey dWl;
    private DJIKey dWm;
    private DJIKey dWn;
    private DJIKey dWo;
    private DJIKey dWp;
    private DJIKey dWq;
    private float dWr;
    private PayloadProductPhase dWs;
    private PayloadDeviceType dWt;
    private Model dWu;
    private Runnable dWv;
    private Runnable dWw;
    private Runnable dWx;
    private Runnable dWy;
    private boolean dWz;
    private KeyPresenter drg;
    private SimpleDialog dti;
    Button mAxialCheckBtn;
    android.view.View mAxialCheckView;
    Button mBalanceBtn;
    android.view.View mBalanceView;
    private CompositeDisposable mCompositeDisposable;
    Button mControlParamResetBtn;
    android.view.View mControlParamResetView;
    Button mFineTuneBtn;
    android.view.View mFineTuneView;
    android.view.View mGimbalContainer;
    TabSelectCell mGimbalModeSelectCell;
    Button mGimbalParamResetBtn;
    TextView mGimbalProhibitText;
    android.view.View mGimbalResetLineView;
    Button mGimbalResetYawBtn;
    LinearLayout mGimbalResetYawLl;
    TabSelectCell mGimbalTabSelectCell;
    private Handler mHandler;
    SpinnerCell mMainCameraSpinnerCell;
    SeekBarCell mPitchDynamicsSeek;
    SwitcherCell mPitchLimitCell;
    SeekBarCell mPitchMaxSpeedSeek;
    SeekBarCell mPitchSmoothSeek;
    SeekBarCell mRollDynamicsSeek;
    Button mSelfTuningBtn;
    android.view.View mSelfTuningView;
    SeekBarCell mYawDynamicsSeek;
    SeekBarCell mYawMaxSpeedSeek;
    SeekBarCell mYawSmoothSeek;
    SpinnerCell mZoomMultiSpinnerCell;

    static {
    }

    private void Cc(int v, int v1) {
        if(this.dWB != null && !this.dWB.isDisposed()) {
            this.dWB.dispose();
        }
        Presenter gimbalMenuContract$Presenter0 = this.dVM;
        if(gimbalMenuContract$Presenter0 == null) {
            DJILog.d("GimbalMenuFragment", "setGimbalMode error, mPresenter is null.", new Object[0]);
            return;
        }
        GimbalMode gimbalMode0 = GimbalMenuFragment.dVL[v1];
        this.dWB = gimbalMenuContract$Presenter0.Ccc(gimbalMenuContract$Presenter0.aEw(), gimbalMode0.value()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.GimbalMenuFragment.H89ksmqOFu3mbo569Xw9DCK4pIs(this, v, gimbalMode0, v1));
    }

    private void Ill(Integer integer0) throws Exception {
        this.ot(integer0.intValue());
    }

    private void Illllllllllll(Throwable throwable0) throws Exception {
    }

    private void Illlllllllllll(Throwable throwable0) throws Exception {
    }

    private void Illllllllllllll(Throwable throwable0) throws Exception {
        this.aET();
    }

    private void Illlllllllllllll(Throwable throwable0) throws Exception {
        this.aET();
    }

    private void Llllllll(Boolean boolean0) throws Exception {
    }

    private void Lllllllll(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.dVM.aEv();
            ToastBox.iT(0x7F111AF5);  // string:setting_ui_gimbal_reset_params_success "Reset successful"
            return;
        }
        ToastBox.iT(0x7F111AF4);  // string:setting_ui_gimbal_reset_params_fail "Reset failed"
    }

    private void Llllllllll(Boolean boolean0) throws Exception {
    }

    private void Lllllllllll(Boolean boolean0) throws Exception {
    }

    private void Llllllllllll(Boolean boolean0) throws Exception {
    }

    private void Ooo(Boolean boolean0) throws Exception {
    }

    private void Oooo(Boolean boolean0) throws Exception {
    }

    private void Ooooo(Boolean boolean0) throws Exception {
    }

    private void Oooooo(Boolean boolean0) throws Exception {
    }

    private void Ooooooo(Boolean boolean0) throws Exception {
    }

    private void Oooooooo(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void Wwwww(int v, boolean z) {
    }

    private void Wwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.aEP();
    }

    private void Wwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.aER();
    }

    private void Wwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.aES();
    }

    private void Wwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.aEQ();
    }

    private void Wwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.aEB();
    }

    private void Wwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.aEC();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, int v) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMenuFragment gimbalMenuFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAdjustState gimbalAdjustState0) throws Exception {
        if(gimbalAdjustState0.apL() > 0) {
            if(gimbalAdjustState0.apM()) {
                if(this.dVP == null) {
                    this.dVP = new Builder(this.getContext()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, 0).ad(false).QY();
                }
                if(!this.dVP.isShowing()) {
                    this.dVP.show();
                }
                if(this.dVQ != null && (this.dVQ.isShowing())) {
                    this.dVQ.dismiss();
                }
                this.dVP.Illlllllllllllllllllllllllll(this.getResources().getString(0x7F111C66, new Object[]{gimbalAdjustState0.apL()}));  // string:setting_ui_self_tuning "Gimbal parameters auto-tuning in progress (%d%%). 
                                                                                                                                           // Do not move the aircraft."
                return;
            }
            SimpleDialog simpleDialog0 = this.dVP;
            if(simpleDialog0 != null) {
                simpleDialog0.dismiss();
            }
            this.aEU();
            if(gimbalAdjustState0.apN()) {
                this.ev(true);
                return;
            }
            this.ev(false);
        }
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SuggestedDirectionAdjustment suggestedDirectionAdjustment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAdjustState gimbalAdjustState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAutoCalibrationState gimbalAutoCalibrationState0) throws Exception {
        if(!this.dWz) {
            return;
        }
        if(gimbalAutoCalibrationState0.getCalibrationProgress() > 0) {
            if(gimbalAutoCalibrationState0.isCalibrating()) {
                if(this.dVN == null) {
                    this.dVN = new Builder(this.getContext()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, 0).ad(false).QY();
                }
                if(!this.dVN.isShowing()) {
                    this.dVN.show();
                }
                if(this.dVO != null && (this.dVO.isShowing())) {
                    this.dVO.dismiss();
                }
                this.dVN.Illlllllllllllllllllllllllll(this.getResources().getString(0x7F111AEC, new Object[]{gimbalAutoCalibrationState0.getCalibrationProgress()}));  // string:setting_ui_gimbal_caling "Gimbal calibration at %d%%. Please don\'t move 
                                                                                                                                                                       // the aircraft."
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gimbalAutoCalibrationState0);
            return;
        }
        if(gimbalAutoCalibrationState0.getCalibrationProgress() == 0 && !gimbalAutoCalibrationState0.isCalibrating()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gimbalAutoCalibrationState0);
        }
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SuggestedDirectionAdjustment suggestedDirectionAdjustment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, GimbalMode gimbalMode0, int v1, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            com.dji.industry.pilot.domain.model.Diagnostics.Builder diagnostics$Builder0 = new com.dji.industry.pilot.domain.model.Diagnostics.Builder(DiagnosticsType.GIMBAL).ma(-1);
            RxBus.aWN().post(diagnostics$Builder0.mb(DiagnosticsError.GIMBAL_SET_MODE_FAILED.value()).gv("Failed to change gimbal mode, please try again.").gw(null).apo());
            this.mGimbalModeSelectCell.setCurrentTab(v);
            return;
        }
        this.dVM.ok(gimbalMode0.value());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType.GIMBAL, this.dWA[v1]);
        Reporter.getInstance().Wwwwwwwwwww("DPilot_droneset_gimbal_mode", "edit_result", String.valueOf(gimbalMode0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, Axis axis0, int v) {

        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.1 implements Consumer {
            final Axis cPd;
            final SeekBarCell dWC;
            final GimbalMenuFragment dWD;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.1(GimbalMenuFragment gimbalMenuFragment0, Axis axis0, SeekBarCell seekBarCell0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {

                class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.1.1 implements Consumer {
                    final com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.1 dWE;

                    com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.1.1(com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.1 gimbalMenuFragment$10) {
                    }

                    public void Illllllllllll(Integer integer0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }
                }

            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.2 implements Consumer {
            final Axis cPd;
            final SeekBarCell dWC;
            final GimbalMenuFragment dWD;

            com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.2(Axis axis0, SeekBarCell seekBarCell0) {
                GimbalMenuFragment.this = gimbalMenuFragment0;
                this.cPd = axis0;
                this.dWC = seekBarCell0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {

                class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.2.1 implements Consumer {
                    final com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.2 dWF;

                    com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.2.1(com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.2 gimbalMenuFragment$20) {
                    }

                    public void Illllllllllll(Integer integer0) throws Exception {
                        this.dWF.dWC.setOnSeekBarChangeListener(null);
                        this.dWF.dWC.setProgress(integer0.intValue());
                        this.dWF.dWC.setOnSeekBarChangeListener(GimbalMenuFragment.this);
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }
                }

            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, Integer integer0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, SeekBarCell seekBarCell0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAdjustState gimbalAdjustState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAutoCalibrationState gimbalAutoCalibrationState0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v, boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSelectCell$OnTabChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSelectCell tabSelectCell0, int v, int v1) {
    }

    private void aAW() {
        this.mPitchSmoothSeek.Xxx(((int)this.getResources().getDimension(0x7F0704A8)), ((int)this.getResources().getDimension(0x7F0704A7)));  // dimen:gimbal_seekbar_width
        this.mYawSmoothSeek.Xxx(((int)this.getResources().getDimension(0x7F0704A8)), ((int)this.getResources().getDimension(0x7F0704A7)));  // dimen:gimbal_seekbar_width
        this.mPitchMaxSpeedSeek.Xxx(((int)this.getResources().getDimension(0x7F0704A8)), ((int)this.getResources().getDimension(0x7F0704A7)));  // dimen:gimbal_seekbar_width
        this.mYawMaxSpeedSeek.Xxx(((int)this.getResources().getDimension(0x7F0704A8)), ((int)this.getResources().getDimension(0x7F0704A7)));  // dimen:gimbal_seekbar_width
        this.mPitchDynamicsSeek.Xxx(((int)this.getResources().getDimension(0x7F0704A8)), ((int)this.getResources().getDimension(0x7F0704A7)));  // dimen:gimbal_seekbar_width
        this.mYawDynamicsSeek.Xxx(((int)this.getResources().getDimension(0x7F0704A8)), ((int)this.getResources().getDimension(0x7F0704A7)));  // dimen:gimbal_seekbar_width
        this.mRollDynamicsSeek.Xxx(((int)this.getResources().getDimension(0x7F0704A8)), ((int)this.getResources().getDimension(0x7F0704A7)));  // dimen:gimbal_seekbar_width
    }

    private void aDv() {
    }

    private void aEA() {
    }

    private void aEB() {
        SimpleDialog simpleDialog0 = new Builder(this.getContext()).Kkkkkkkkkk("Device Test").fZ(0x7F0704A2).ga(0x7F07049A).gs(0x7F111AD9).gA(0x7F111ACE).Wwwwwwwwwwwww(0x7F0D0156, false).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.GimbalMenuFragment.C-a4iERKbzuThEgGHDSBFpfaf9w(this)).ae(false).QY();  // dimen:gimbal_check_dialog_width
        android.view.View view0 = simpleDialog0.getCustomView().findViewById(0x7F0A0343);  // id:dialog_roll_line_view
        if((view0 instanceof RollLineView)) {
            this.dWa = (RollLineView)view0;
        }
        this.dVV = simpleDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction.POSITIVE);
        simpleDialog0.show();
        MainHandler.getInstance().postDelayed(new -..Lambda.GimbalMenuFragment.YF41wDwbFmXXNT4HBxPpXdSHLXw(this), 200L);
    }

    private void aEC() {
    }

    private String aED() {
    }

    private String aEE() {
        this.dWe = -1;
        this.getResources().getString(0x7F111849);  // string:separator ","
        GimbalCoaxialityDetectionState gimbalCoaxialityDetectionState0 = this.dWc;
        if(gimbalCoaxialityDetectionState0 == null) {
            return "";
        }
        if(gimbalCoaxialityDetectionState0.getResultOnPitch() == DetectionResultOnAxis.BAD) {
            this.dWe = FileProviderUtils.lW("gimbal_axial_pitch");
        }
        return "";
    }

    private void aEF() {
        SimpleDialog simpleDialog0 = this.dVN;
        if(simpleDialog0 != null) {
            simpleDialog0.dismiss();
        }
        this.eu(false);
    }

    private void aEG() {
    }

    private void aEH() {
    }

    private void aEI() {
    }

    private void aEJ() {
    }

    private void aEK() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dVM.aEn().subscribe(new -..Lambda.GimbalMenuFragment.NSW_x4Nda2uCXIBIoDTQT9HSucA(this)));
    }

    private void aEL() {
    }

    private void aEM() {
    }

    private void aEN() {
    }

    private void aEO() {
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        if(this.dWB != null && !this.dWB.isDisposed()) {
            this.dWB.dispose();
        }
    }

    private void aEP() {
    }

    private void aEQ() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dVM.aEk().subscribe(new -..Lambda.GimbalMenuFragment.IzLDJ1MVehT-UyqBsIcXK1OHWIY(this), new -..Lambda.GimbalMenuFragment.wBIkbWmQ8WNNrf58M9kct3kj284(this)));
        this.aEU();
        this.mHandler.postDelayed(this.dWw, 300000L);
    }

    private void aER() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dVM.aEl().subscribe(new -..Lambda.GimbalMenuFragment.ElYSdsFxmmSSonroTUV_QYgVRxw(this), new -..Lambda.GimbalMenuFragment.SdbW1aWrdjzDYK5lvMuX5K4gBC8(this)));
        this.aEU();
        this.mHandler.postDelayed(this.dWx, 300000L);
    }

    private void aES() {
    }

    private void aET() {
    }

    private void aEU() {
        Handler handler0 = this.mHandler;
        if(handler0 != null) {
            handler0.removeCallbacksAndMessages(null);
        }
    }

    private void aEV() {
    }

    private void aEW() {
    }

    private void aEX() {
        if(this.mGimbalResetYawLl != null) {
            this.dWu = this.dWu == null ? ((Model)this.drg.getValue(this.dWk)) : this.dWu;
            this.mGimbalResetYawLl.setVisibility((this.dWt == PayloadDeviceType.DJI_SKYPORT_1 || !ProductTypeUtils.Illllllllllllllllll(this.dWu) ? 8 : 0));
        }
    }

    private boolean aEY() {
    }

    private void aEZ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void aEx() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void aEy() {
    }

    private void aEz() {
    }

    private void aFa() {
    }

    private void ajs() {
        this.drg = new com.dji.industry.pilot.common.keyprovider.KeyModel.Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dWj = GimbalKey.create("YawControllerSmoothingFactor", 1);
        this.dWk = ProductKey.create("ModelName");
        this.dWl = PayloadKey.create("PayloadProductPhase", this.dVM.aEw());
        this.dWm = PayloadKey.create("PayloadDeviceType", this.dVM.aEw());
        this.dWn = FlightControllerKey.create("AttitudeRoll");
        this.dWo = GimbalKey.create("Connection", CameraIndex.CAMERA_1.gimbalIndex());
        this.dWp = GimbalKey.create("Connection", CameraIndex.CAMERA_2.gimbalIndex());
        this.dWq = GimbalKey.create("Connection", CameraIndex.CAMERA_3.gimbalIndex());
        this.dWn = FlightControllerKey.create("AttitudeRoll");
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void et(boolean z) {
    }

    private void eu(boolean z) {
    }

    private void ev(boolean z) {
    }

    private void ew(boolean z) {
    }

    private void ex(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$2XZZFLnysRxFJlLDm0Qi2BHNnpo(GimbalMenuFragment gimbalMenuFragment0, SeekBarCell seekBarCell0, Integer integer0) {
    }

    public static void lambda$A1kmtTT3Lk4KlBrSrUjaEj9EdRE(GimbalMenuFragment gimbalMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$C-a4iERKbzuThEgGHDSBFpfaf9w(GimbalMenuFragment gimbalMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$F1LBTVSebww3VWDTlI-aKW2Lloo(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$FFPSpdl6Z6U4nHcqiDT74kEZ5nA(GimbalMenuFragment gimbalMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$GYKhEzrAcnEDHsKKNz7ce8Bxtss(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$GipXisl_NzpZy26mJIasidfICWQ(GimbalMenuFragment gimbalMenuFragment0, boolean z, Boolean boolean0) {
        gimbalMenuFragment0.Wwwwwwwwwwwwwwwwwwww(z, boolean0);
    }

    public static void lambda$H89ksmqOFu3mbo569Xw9DCK4pIs(GimbalMenuFragment gimbalMenuFragment0, int v, GimbalMode gimbalMode0, int v1, Boolean boolean0) {
    }

    public static void lambda$IzLDJ1MVehT-UyqBsIcXK1OHWIY(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$Ja_49MJlnoorRUqlxDtdxCLlm88(GimbalMenuFragment gimbalMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$Jpq41O7ykiokSYpDOgTTn1Tt3dg(GimbalMenuFragment gimbalMenuFragment0) {
    }

    public static void lambda$Jqpj5_bFC39ZWZjBMzKnsf9BbDU(GimbalMenuFragment gimbalMenuFragment0) {
    }

    public static void lambda$NRoDRWr8Vos48rPM_ApHX9LVesI(GimbalMenuFragment gimbalMenuFragment0) {
        gimbalMenuFragment0.aEG();
    }

    public static void lambda$NSW_x4Nda2uCXIBIoDTQT9HSucA(GimbalMenuFragment gimbalMenuFragment0, GimbalAutoCalibrationState gimbalAutoCalibrationState0) {
        gimbalMenuFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gimbalAutoCalibrationState0);
    }

    public static void lambda$QU2tHIutd89BdUGMIrinx-U67QM(GimbalMenuFragment gimbalMenuFragment0) {
        gimbalMenuFragment0.aEF();
    }

    public static void lambda$SCUJzHm7qjx4K0S8b77uHiIItQ0(GimbalMenuFragment gimbalMenuFragment0, GimbalAdjustState gimbalAdjustState0) {
    }

    public static void lambda$SdbW1aWrdjzDYK5lvMuX5K4gBC8(GimbalMenuFragment gimbalMenuFragment0, Throwable throwable0) {
    }

    public static void lambda$T3bVacUTfEF2fkuF0Md-pg4tLDk(GimbalMenuFragment gimbalMenuFragment0, GimbalAdjustState gimbalAdjustState0) {
    }

    public static void lambda$WUWo-AJrBlJ3pGeZY9dgOgKx8ko(GimbalMenuFragment gimbalMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$WmP2BjgTP-47ClwDQjw9pLZlOkA(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$YSampNOPPRBlUlPeDKRqQuXXT74(GimbalMenuFragment gimbalMenuFragment0, Integer integer0) {
    }

    public static void lambda$f2u_ei2Dq2RPnGnHx0b19j1736U(GimbalMenuFragment gimbalMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$ffeyMp8UmE0JJZmI_mO3vwCTE50(GimbalMenuFragment gimbalMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        gimbalMenuFragment0.Wwwwwwwwwwwwwwwwww(materialDialog0, dialogAction0);
    }

    public static void lambda$gb6_Qm4Xlg0Pn4egXsfmVvhZEek(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$i_aD1nxZHzxcO2OD-rur_zPHNLs(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$iltVY2Dd4-VQDGh6TQU0p4FPeSM(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$muaR8dgByTwYSpKIo9NuwoIjwEs(GimbalMenuFragment gimbalMenuFragment0) {
    }

    public static void lambda$n-3ctZVp0g2LZ59qjCBIR1FuRrU(GimbalMenuFragment gimbalMenuFragment0, Throwable throwable0) {
    }

    public static void lambda$nfycqX52BEGY0t1Mn_lQm9ZPSnM(GimbalMenuFragment gimbalMenuFragment0, Throwable throwable0) {
    }

    public static void lambda$oD4V_OacLT49fY3u_VHcmwPK_-c(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$om5QJ6TPhdTO2AhCEAt_0PVdOD4(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$srXTgN1dOmtFqyk2_IzSXf1AYms(GimbalMenuFragment gimbalMenuFragment0, Axis axis0, SeekBarCell seekBarCell0, Boolean boolean0) {
    }

    public static void lambda$wBIkbWmQ8WNNrf58M9kct3kj284(GimbalMenuFragment gimbalMenuFragment0, Throwable throwable0) {
    }

    public static void lambda$yvjDGM3KAuhRoDBp-dxvWLi4SvU(GimbalMenuFragment gimbalMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        gimbalMenuFragment0.Wwwwwwwwwwwwwwwwwwww(materialDialog0, dialogAction0);
    }

    public static void lambda$zhIzGHA4CZeyjHxSwXFLmYG4Nj0(GimbalMenuFragment gimbalMenuFragment0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void ol(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void om(int v) {
        int v1 = 8;
        if(v == -1) {
            this.mYawSmoothSeek.setVisibility(8);
            return;
        }
        this.mYawSmoothSeek.setProgress(v);
        SeekBarCell seekBarCell0 = this.mYawSmoothSeek;
        if(this.dWt != PayloadDeviceType.DJI_SKYPORT_1) {
            v1 = 0;
        }
        seekBarCell0.setVisibility(v1);
        this.mYawSmoothSeek.setOnSeekBarChangeListener(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void on(int v) {
        int v1 = 8;
        if(v == -1) {
            this.mPitchMaxSpeedSeek.setVisibility(8);
            return;
        }
        this.mPitchMaxSpeedSeek.setProgress(v);
        SeekBarCell seekBarCell0 = this.mPitchMaxSpeedSeek;
        if(this.dWt != PayloadDeviceType.DJI_SKYPORT_1) {
            v1 = 0;
        }
        seekBarCell0.setVisibility(v1);
        this.mPitchMaxSpeedSeek.setOnSeekBarChangeListener(this);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
    }

    @OnClick({0x7F0A0CEB, 0x7F0A0CE9, 0x7F0A0CEC, 0x7F0A0CDF, 0x7F0A0CEF, 0x7F0A0CDD, 0x7F0A0CDB, 0x7F0A0CE0})  // id:setting_menu_gimbal_reset_param
    public void onClick(android.view.View view0) {
        switch(view0.getId()) {
            case 0x7F0A0CDB: {  // id:setting_menu_gimbal_axial_check
                this.dVM.aen().subscribe(new -..Lambda.GimbalMenuFragment.i_aD1nxZHzxcO2OD-rur_zPHNLs(this));
                return;
            }
            case 0x7F0A0CDD: {  // id:setting_menu_gimbal_balance
                this.dVM.aen().subscribe(new -..Lambda.GimbalMenuFragment.iltVY2Dd4-VQDGh6TQU0p4FPeSM(this));
                return;
            }
            case 0x7F0A0CDF: {  // id:setting_menu_gimbal_calibration
                this.dVM.aen().subscribe(new -..Lambda.GimbalMenuFragment.WmP2BjgTP-47ClwDQjw9pLZlOkA(this));
                return;
            }
            case 0x7F0A0CE0: {  // id:setting_menu_gimbal_fine_tune
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_setting_menu_close", Boolean.valueOf(true));
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_open_gimbal_fine_tune_view", Boolean.valueOf(true));
                return;
            }
            case 0x7F0A0CE9: {  // id:setting_menu_gimbal_reset_control_param
                this.dVM.aEt().subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.GimbalMenuFragment.GYKhEzrAcnEDHsKKNz7ce8Bxtss(this));
                return;
            }
            case 0x7F0A0CEB: {  // id:setting_menu_gimbal_reset_param
                this.dVM.aEs().subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.GimbalMenuFragment.om5QJ6TPhdTO2AhCEAt_0PVdOD4(this));
                return;
            }
            case 0x7F0A0CEC: {  // id:setting_menu_gimbal_reset_yaw
                this.dVM.aEu().subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.GimbalMenuFragment.gb6_Qm4Xlg0Pn4egXsfmVvhZEek(this));
                return;
            }
            case 0x7F0A0CEF: {  // id:setting_menu_gimbal_self_tuning
                this.dVM.aen().subscribe(new -..Lambda.GimbalMenuFragment.zhIzGHA4CZeyjHxSwXFLmYG4Nj0(this));
                return;
            }
            default: {
                return;
            }
        }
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

    public void onEventProfessionalButton(Event professionalRC$Event0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void oo(int v) {
        int v1 = 8;
        if(v == -1) {
            this.mYawMaxSpeedSeek.setVisibility(8);
            return;
        }
        this.mYawMaxSpeedSeek.setProgress(v);
        SeekBarCell seekBarCell0 = this.mYawMaxSpeedSeek;
        if(this.dWt != PayloadDeviceType.DJI_SKYPORT_1) {
            v1 = 0;
        }
        seekBarCell0.setVisibility(v1);
        this.mYawMaxSpeedSeek.setOnSeekBarChangeListener(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void op(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void oq(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void or(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void os(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void ot(int v) {
        int v1 = v == GimbalMenuFragment.dVL[0].value() ? 0 : 1;
        if(v1 != this.mGimbalModeSelectCell.getCurrentTab()) {
            this.mGimbalModeSelectCell.setCurrentTab(v1);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuContract$View
    public void ou(int v) {
        this.mPitchLimitCell.setVisibility(v);
        this.mPitchLimitCell.setOnCheckedChangedListener((v == 0 ? this : null));
    }

    private void ov(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dWk)) {
            this.dWu = (Model)object0;
            this.aEX();
            this.or(this.mGimbalModeSelectCell.getVisibility());
            return;
        }
        if(!dJIKey0.equals(this.dWl) && !dJIKey0.equals(this.dWm)) {
            if(dJIKey0.equals(this.dWn)) {
                this.dWr = ((Double)object0).floatValue();
                this.aEW();
                return;
            }
            if(dJIKey0.equals(this.dWo)) {
                if(this.dWg != ((Boolean)object0).booleanValue()) {
                    if(this.dWg) {
                        this.dWg = false;
                        --this.dWf;
                    }
                    else {
                        this.dWg = true;
                        ++this.dWf;
                    }
                }
                this.ov(CameraIndex.CAMERA_1.gimbalIndex());
                if(!this.dWg && this.dVM.aEw() == CameraIndex.CAMERA_1.gimbalIndex()) {
                    this.aEV();
                    return;
                }
            }
            else if(dJIKey0.equals(this.dWp)) {
                if(this.dWh != ((Boolean)object0).booleanValue()) {
                    if(this.dWh) {
                        this.dWh = false;
                        --this.dWf;
                    }
                    else {
                        this.dWh = true;
                        ++this.dWf;
                    }
                }
                this.ov(CameraIndex.CAMERA_2.gimbalIndex());
                if(!this.dWh && this.dVM.aEw() == CameraIndex.CAMERA_2.gimbalIndex()) {
                    this.aEV();
                    return;
                }
            }
            else if(dJIKey0.equals(this.dWq)) {
                if(this.dWi != ((Boolean)object0).booleanValue()) {
                    if(this.dWi) {
                        this.dWi = false;
                        --this.dWf;
                    }
                    else {
                        this.dWi = true;
                        ++this.dWf;
                    }
                }
                this.ov(CameraIndex.CAMERA_3.gimbalIndex());
                if(!this.dWi && this.dVM.aEw() == CameraIndex.CAMERA_3.gimbalIndex()) {
                    this.aEV();
                    return;
                }
            }
        }
        else {
            this.aEz();
        }
    }

    class com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment.3 {
        static final int[] dWG;
        static final int[] dfs;

        static {
        }
    }

}

