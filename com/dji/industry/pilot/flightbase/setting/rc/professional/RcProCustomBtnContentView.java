package com.dji.industry.pilot.flightbase.setting.rc.professional;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.SpinnerWidget;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.repository.RemoteControllerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.flightbase.setting.rc.RCMenuContract.Presenter;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import com.hwangjr.rxbus.RxBus;
import com.mikepenz.iconics.view.IconicsImageView;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.internal.RcC3SdrUsersConfigHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataRcSetCustomFuction.ProCustomButton;
import dji.midware.interfaces.DJIDataCallBack;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class RcProCustomBtnContentView extends LinearLayout {
    TextView aperBtn;
    IconicsImageView backBtn;
    View backView;
    RemoteControllerRepository cNd;
    ImageButton config_settings_btn;
    Presenter eiz;
    public static final String eoA;
    private ButtonConfiguration eoB;
    private CommonLoadingDialog eoC;
    private int eow;
    private RcC3SdrUsersConfigHelper eox;
    private ProCustomButton[] eoy;
    private int[] eoz;
    TextView evBtn;
    View frontView;
    TextView isoBtn;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;
    ImageView nextView;
    ImageView proBgView;
    RadioGroup radioBottom;
    RadioGroup radioGroup;
    TextView resetView;
    TextView shutBtn;
    private String userName;
    SpinnerWidget userSpinner;
    ImageButton user_settings_btn;

    public RcProCustomBtnContentView(Context context0) {
    }

    public RcProCustomBtnContentView(Context context0, AttributeSet attributeSet0) {
    }

    public RcProCustomBtnContentView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Cccccccc(Boolean boolean0) throws Exception {
    }

    private void Ccccccccc(Boolean boolean0) throws Exception {
    }

    private void IIllllllll(Throwable throwable0) throws Exception {
        ToastBox.iT(0x7F111C25);  // string:setting_ui_rcpro_get_fails "Failed to get Settings from Cendence."
        this.aLb();
    }

    private static void O000(Throwable throwable0) throws Exception {
        ToastBox.iT(0x7F111C25);  // string:setting_ui_rcpro_get_fails "Failed to get Settings from Cendence."
    }

    private Boolean Ooooooooo(String s, String s1) throws Exception {
    }

    private void SY() {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnContentView rcProCustomBtnContentView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0) throws Exception {
        this.eoB = professionalRC$ButtonConfiguration0;
        RxBus.aWN().post(professionalRC$ButtonConfiguration0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnContentView rcProCustomBtnContentView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0) throws Exception {
    }

    static RcC3SdrUsersConfigHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnContentView rcProCustomBtnContentView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioGroup radioGroup0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioGroup radioGroup0, int v) {
    }

    private void aIx() {
    }

    private RemoteControllerDataRepository aKX() {
    }

    private void aKY() {
    }

    private void aKZ() {
    }

    private void aLa() {
    }

    private void aLb() {
        if(this.eoC != null && (this.eoC.isShowing())) {
            this.eoC.dismiss();
        }
    }

    private static ButtonConfiguration aY(Object object0) throws Exception {
    }

    private static ButtonConfiguration aZ(Object object0) throws Exception {
    }

    private void fF(boolean z) {
    }

    private int getConfigIndexByRcMode() {
    }

    private boolean ia(String s) {
    }

    private void ib(String s) throws Exception {
    }

    protected void init() {

        class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnContentView.1 implements AdapterView.OnItemSelectedListener {
            final RcProCustomBtnContentView eoD;

            com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnContentView.1(RcProCustomBtnContentView rcProCustomBtnContentView0) {
            }

            @Override  // android.widget.AdapterView$OnItemSelectedListener
            public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
                if(RcProCustomBtnContentView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eoD).cVE() != null) {
                    RcProCustomBtnContentView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eoD).vw(RcProCustomBtnContentView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eoD).cVE()[v]);
                }
                this.eoD.pt(v);
                RcProCustomBtnContentView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eoD).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIDataCallBack() {
                    final com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnContentView.1 eoE;

                    {
                        com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnContentView.1.this = rcProCustomBtnContentView$10;
                        super();
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                });
            }

            @Override  // android.widget.AdapterView$OnItemSelectedListener
            public void onNothingSelected(AdapterView adapterView0) {
            }
        }

    }

    public static void lambda$2B1Hmhucu34iElmaF5B2FChp9CQ(Throwable throwable0) {
    }

    public static void lambda$E7vjGOadRF6Zz4i2qnXEsC7tT6Y(RcProCustomBtnContentView rcProCustomBtnContentView0, Boolean boolean0) {
    }

    public static void lambda$GD4p2kPEhaK0bBWJBDw3D-P1btA(RcProCustomBtnContentView rcProCustomBtnContentView0, ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    public static void lambda$R6zZ_tY8ivUVr89TmLr_6xOJ9V4(RcProCustomBtnContentView rcProCustomBtnContentView0, Throwable throwable0) {
    }

    public static ButtonConfiguration lambda$SiIErq5ksg01JpqS7-WmYJSwfKY(Object object0) {
    }

    public static void lambda$_diSqvj3IioGtS1NLDXi9QLMNXE(RcProCustomBtnContentView rcProCustomBtnContentView0) {
    }

    public static void lambda$cdj-ak0HV0_OS6W2mVEfZymA9uU(RcProCustomBtnContentView rcProCustomBtnContentView0, ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    public static void lambda$hiTP8yyX1EiwQWT3zsFF9zogWis(RcProCustomBtnContentView rcProCustomBtnContentView0, RadioGroup radioGroup0, int v) {
    }

    public static void lambda$iO72ZcUJx5fZMH9UTRiP6FPBATY(RcProCustomBtnContentView rcProCustomBtnContentView0, RadioGroup radioGroup0, int v) {
        rcProCustomBtnContentView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(radioGroup0, v);
    }

    public static ButtonConfiguration lambda$tYDnwIC6nAick8E2BZrm9kX5rdE(Object object0) {
        return (ButtonConfiguration)object0;
    }

    public static void lambda$vie6gSrB74zBObFjox56EEJ3u5M(RcProCustomBtnContentView rcProCustomBtnContentView0, String s) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            RxBusUtil.register(this);
            this.SY();
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.aKX().agR().observeOn(AndroidSchedulers.eiu()).map(-..Lambda.RcProCustomBtnContentView.SiIErq5ksg01JpqS7-WmYJSwfKY.INSTANCE).doOnComplete(new -..Lambda.RcProCustomBtnContentView._diSqvj3IioGtS1NLDXi9QLMNXE(this)).subscribe(new -..Lambda.RcProCustomBtnContentView.GD4p2kPEhaK0bBWJBDw3D-P1btA(this), -..Lambda.RcProCustomBtnContentView.2B1Hmhucu34iElmaF5B2FChp9CQ.INSTANCE));
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEvent(Event rcProEditUserDialog$Event0) {
    }

    public void onViewClicked(View view0) {

        class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnContentView.2 implements OnClickListener {
            final RcProCustomBtnContentView eoD;

            com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnContentView.2(RcProCustomBtnContentView rcProCustomBtnContentView0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
                RcProCustomBtnContentView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eoD);
            }
        }

    }

    private void ps(int v) {
    }

    private void pt(int v) {
    }

    private void setConfig(int v) {
    }
}

