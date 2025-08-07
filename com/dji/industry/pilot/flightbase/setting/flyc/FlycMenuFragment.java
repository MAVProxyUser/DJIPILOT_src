package com.dji.industry.pilot.flightbase.setting.flyc;

import android.content.DialogInterface;
import android.location.Location;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell.OnValueChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell.OnSeekBarChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.model.FeatureState;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.flightbase.map.location.LocationClient;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCenterCell;
import com.dji.industry.pilot.flightbase.setting.onboard.fragments.OnBoardConfigFragment;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class FlycMenuFragment extends MenuFragment implements OnValueChangedListener, OnSeekBarChangeListener, OnItemSelectedListener, OnCheckedChangedListener, KeyView, View {
    private static final String TAG;
    private static final int dTj;
    private static final int dTk;
    private static final int dTl;
    private static final int dTm;
    Presenter dTn;
    private int dTo;
    private int dTp;
    private int dTq;
    private boolean dTr;
    private boolean dTs;
    private DJIKey dTt;
    private DJIKey dTu;
    private DJIKey dTv;
    private FlightControllerKey dTw;
    private SimpleDialog dTx;
    private KeyPresenter drg;
    private boolean dtA;
    private Disposable dtD;
    FlyZoneRepository dtk;
    private int dtz;
    SpinnerCell mFailSafeSpinnerCell;
    FpaView mFlightModeView;
    EditorCell mGoHomeEditCell;
    android.view.View mHomeSetLayout;
    SeekBarCell mLowSeekCell;
    MassCenterCell mMassCenterCell;
    EditorCell mMaxHeightEditCell;
    SwitcherCell mMaxRadiusCell;
    EditorCell mMaxRadiusEditorCell;
    TextCell mOnBoardSDKCell;
    ScrollView mScrollView;
    SwitcherCell mSmartBackCell;
    DividerRelativeLayout mStopMotorCaptionLayout;
    TextView mStopMotorCaptionTv;
    ImageView mStopMotorDescIv;
    SeekBarCell mSuperLowSeekCell;
    SpinnerCell mUrgentStopMotorModeSpinnerCell;
    ImageView rcAHomePointIv;
    ImageView rcBHomePointIv;

    static {
        FlycMenuFragment.TAG = FlycMenuFragment.class.getSimpleName();
    }

    private void Ccccc(int v, int v1) {

        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment.2 implements OnClickListener {
            final int dTA;
            final FlycMenuFragment dTz;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment.2(FlycMenuFragment flycMenuFragment0, int v) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
                FlycMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTz, this.dTA);
            }
        }


        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment.3 implements OnClickListener {
            final FlycMenuFragment dTz;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment.3(FlycMenuFragment flycMenuFragment0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void Cccccc(int v, int v1) {

        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment.1 implements OnClickListener {
            final int dTy;
            final FlycMenuFragment dTz;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment.1(int v) {
                FlycMenuFragment.this = flycMenuFragment0;
                this.dTy = v;
                super();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
                FlycMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment.this, this.dTy);
            }
        }

    }

    private void Illllll(Integer integer0) throws Exception {
    }

    private void Illlllll(Integer integer0) throws Exception {
    }

    private void Illllllllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private void Illlllllllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private void Illllllllllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private void Ssssssss(Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dTn.aDn().subscribe(new -..Lambda.FlycMenuFragment.gaoFxpPBtZMGGgsAXkr03cMpmlM(this)));
        }
    }

    private void Sssssssss(Boolean boolean0) throws Exception {
    }

    private void Ssssssssss(Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            CommonAlertDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Failed to set Home Point.", this.getContext(), null);
            return;
        }
        ToastBox.iT(0x7F1118B7);  // string:setting_menu_flyc_homepoint_success "Home Point set successfully."
    }

    private void Sssssssssss(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
        ToastBox.iT((boolean0.booleanValue() ? 0x7F1100DD : 0x7F1100DC));  // string:app_action_update_success "Updated successfully."
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mMaxRadiusEditorCell, (boolean0.booleanValue() ? v : this.dTp));
        if(!boolean0.booleanValue()) {
            v = this.dTp;
        }
        this.dTp = v;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mGoHomeEditCell, (boolean0.booleanValue() ? v : this.dTq));
        if(!boolean0.booleanValue()) {
            v = this.dTq;
        }
        this.dTq = v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0) {
        flycMenuFragment0.aDx();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Boolean boolean0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mUrgentStopMotorModeSpinnerCell, (boolean0.booleanValue() ? v : v1));
        if(!boolean0.booleanValue()) {
            v = v1;
        }
        this.ob(v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureState featureState0) {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, Location2D location2D0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, Integer integer0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0, Location location0) {
        flycMenuFragment0.Wwwwwwwwwwwwwwwwwwwwwww(location0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0, EditorCell editorCell0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMenuFragment flycMenuFragment0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Integer integer0, Location location0) {
        CommonAlertDialog commonAlertDialog0 = new CommonAlertDialog(this.getContext());
        commonAlertDialog0.Wwwwwwwwwwww(false, null);
        if(z) {
            commonAlertDialog0.setContent(this.getContext().getString(0x7F1118B4, new Object[]{((float)(((float)(((int)integer0))) * 1.0f)), ((float)(((float)(((int)integer0))) * 3.2808f))}));  // string:setting_menu_flyc_homepoint_other_desc "Setting the current RC location as 
                                                                                                                                                                                                  // the new home point. New home point is %1$.1f m (%2$.1f ft) from the previous one. 
                                                                                                                                                                                                  // Confirm change?"
            commonAlertDialog0.setTitle(this.getString(0x7F1118B1));  // string:setting_menu_flyc_homepoint_mobile "Set RC Location as Home Point"
        }
        else {
            float f = (float)this.mU(this.mGoHomeEditCell.getValue());
            commonAlertDialog0.setContent(this.getContext().getString(0x7F1118B3, new Object[]{f, ((float)(f * 3.2808f))}));  // string:setting_menu_flyc_homepoint_now_desc "Home Point will be set to the aircraft’s 
                                                                                                                              // current position. It will return to this point at a minimum altitude of %1$.1fm(%2$.1fft) 
                                                                                                                              // according to your Failsafe settings. Please follow the aircraft\'s position closely 
                                                                                                                              // on the map."
            commonAlertDialog0.setTitle(this.getString(0x7F1118B2));  // string:setting_menu_flyc_homepoint_now "Set current aircraft position as Home Point."
        }
        commonAlertDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnClickListener(z, location0) {
            final boolean dTB;
            final Location dTC;
            final FlycMenuFragment dTz;

            {
                FlycMenuFragment.this = flycMenuFragment0;
                this.dTB = z;
                this.dTC = location0;
                super();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        });
        commonAlertDialog0.show();
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.EditorCell$OnValueChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0, int v, int v1) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureState featureState0) {
    }

    private void Xxxxxxxxx(List list0) throws Exception {
    }

    private void aDA() {
    }

    private void aDB() {
    }

    private void aDC() {
    }

    private void aDD() {
    }

    private void aDv() {
        this.mGoHomeEditCell.setOnValueChangedListener(null);
        this.mMaxHeightEditCell.setOnValueChangedListener(null);
        this.mMaxRadiusEditorCell.setOnValueChangedListener(null);
        this.mFailSafeSpinnerCell.setOnItemSelectedListener(null);
        this.mLowSeekCell.setOnSeekBarChangeListener(null);
        this.mSuperLowSeekCell.setOnSeekBarChangeListener(null);
    }

    private void aDw() {
        Location location0 = LocationClient.getInstance().Illlllllllllllllllllll();
        if(location0 == null) {
            this.aDz();
            return;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(location0.getLatitude(), location0.getLongitude(), ((double)location0.getAccuracy())).subscribe(new -..Lambda.FlycMenuFragment.AoNnR6NIDoOJ8PzjBedv1K_gE08(this, location0), new -..Lambda.FlycMenuFragment.YuQh_zaBnucxEP-_-Rcz17yh57k(this)));
    }

    private void aDx() {
    }

    private void aDy() {
        CommonAlertDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Failed to set Home Point.", this.getContext(), null);
    }

    private void aDz() {
    }

    private void asz() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void azN() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dTt = FlightControllerKey.create("NoviceModeEnabled");
        this.dTu = FlightControllerKey.create("MaxFlightRadiusEnabled");
        this.dTv = FlightControllerKey.create("MaxFlightHeightLimitReason");
        this.dTw = FlightControllerKey.create("NeedLimitFlightHeight");
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void azO() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void en(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void eo(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void ep(boolean z) {
        this.mUrgentStopMotorModeSpinnerCell.setVisibility((z ? 0 : 8));
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private int getMaxHeightLimitValue() {
    }

    public static void lambda$3vFoqYajRpnK3LzDZJ1Rg9l96kg(FlycMenuFragment flycMenuFragment0, Integer integer0) {
    }

    public static void lambda$4AeUnWUcMIkQB2Cxkptf3kwETUc(FlycMenuFragment flycMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$4NcHkfsV8Pef3VfTmKflxUuQ_Uc(FlycMenuFragment flycMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$AoNnR6NIDoOJ8PzjBedv1K_gE08(FlycMenuFragment flycMenuFragment0, Location location0, Integer integer0) {
    }

    public static void lambda$D7DpQZL9nI6q9NlasZdy96Dj3vk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$H3skv4VTf6lf7C2jC9TCtFirlKM(FlycMenuFragment flycMenuFragment0, List list0) {
    }

    public static void lambda$I9vw1nVkpfTlnfByGUaDtxif6Vk(FlycMenuFragment flycMenuFragment0, Throwable throwable0) {
    }

    public static void lambda$LGeKAKIJt2IXvEMKq2S_TXJibFI(FlycMenuFragment flycMenuFragment0, Boolean boolean0) {
    }

    public static Integer lambda$P5kUEea98lEoNku7BjTGiDtNaVo(double f, double f1, Location2D location2D0) {
    }

    public static void lambda$R1Y1xxpgnw9xww8voDfUFBSIGqU(FlycMenuFragment flycMenuFragment0, int v, int v1, Boolean boolean0) {
    }

    public static void lambda$SaFL3GYOFs9evlTCQT_nuMkMb0I(FlycMenuFragment flycMenuFragment0, boolean z, Boolean boolean0) {
        flycMenuFragment0.Wwwwwwwwwwwwwwwwwwwwwwww(z, boolean0);
    }

    public static void lambda$T3LeY6rMNqso34pCrFqxSjfdvD4(FlycMenuFragment flycMenuFragment0, int v, Boolean boolean0) {
    }

    public static void lambda$YU8HVMQ70XVD--dWyV1B76MD8OU(FlycMenuFragment flycMenuFragment0, int v, Boolean boolean0) {
    }

    public static void lambda$YuQh_zaBnucxEP-_-Rcz17yh57k(FlycMenuFragment flycMenuFragment0, Throwable throwable0) {
    }

    public static void lambda$d0szlfYNFjWOB9c_XCo04Moyuyw(FlycMenuFragment flycMenuFragment0, Throwable throwable0) {
    }

    public static void lambda$gaoFxpPBtZMGGgsAXkr03cMpmlM(FlycMenuFragment flycMenuFragment0, Integer integer0) {
    }

    public static void lambda$io8TGASbu6qS_Cyv4L6CmAI1zbU(FlycMenuFragment flycMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$irRgNUTtECnfWnFVJA2xTZeFDjs(FlycMenuFragment flycMenuFragment0, boolean z, Boolean boolean0) {
    }

    public static void lambda$lEyFonqTvPDHDdxahRNU1QuddLg(FlycMenuFragment flycMenuFragment0, int v, int v1, Boolean boolean0) {
    }

    public static void lambda$n-nKuTvIR-T3CrD69-i1pcj5EUA(FlycMenuFragment flycMenuFragment0, int v, Boolean boolean0) {
        flycMenuFragment0.Wwwwwwwwwwwwwwwwwwwwwww(v, boolean0);
    }

    public static void lambda$sMrKUG0f4wkT0NwvQ1KIEJ2dqkM(FlycMenuFragment flycMenuFragment0, DialogInterface dialogInterface0) {
    }

    public static void lambda$uF5HFrP_V4jPv8LDqkX6ca_a7x8(FlycMenuFragment flycMenuFragment0, int v, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void mP(int v) {
    }

    private void mS(int v) {
    }

    private int mT(int v) {
    }

    private int mU(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void nS(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void nT(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void nU(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void nV(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void nW(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void nX(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuContract$View
    public void nY(int v) {
    }

    private void nZ(int v) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dTn.kJ(v).subscribe(new -..Lambda.FlycMenuFragment.YU8HVMQ70XVD--dWyV1B76MD8OU(this, v)));
    }

    public void oa(int v) {
    }

    private void ob(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        if(switcherCell0 == this.mMaxRadiusCell) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dTn.bb(z).subscribe(new -..Lambda.FlycMenuFragment.SaFL3GYOFs9evlTCQT_nuMkMb0I(this, z)));
            return;
        }
        if(switcherCell0 == this.mSmartBackCell) {
            this.setSmartReturnToHomeEnabled(z);
        }
    }

    @OnClick({0x7F0A0CD1, 0x7F0A0CD2, 0x7F0A0CD0, 0x7F0A0C65, 0x7F0A0C6D})  // id:setting_menu_flyc_homepoint_rc_a
    public void onClick(android.view.View view0) {
        if(0x7F0A0CD1 == view0.getId()) {  // id:setting_menu_flyc_homepoint_rc_a
            this.oa(1);
            return;
        }
        if(0x7F0A0CD2 == view0.getId()) {  // id:setting_menu_flyc_homepoint_rc_b
            this.oa(2);
            return;
        }
        if(0x7F0A0CD0 == view0.getId()) {  // id:setting_menu_flyc_homepoint_now
            this.oa(0);
            return;
        }
        if(0x7F0A0C6D == view0.getId()) {  // id:setting_menu_aircraft_onboardsdk
            OnBoardConfigFragment onBoardConfigFragment0 = new OnBoardConfigFragment();
            FlycMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getFragmentManager(), onBoardConfigFragment0, true);
            return;
        }
        if(0x7F0A0C65 == view0.getId()) {  // id:setting_flyc_sensors_state
            SensorsMenuFragment sensorsMenuFragment0 = new SensorsMenuFragment();
            FlycMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getFragmentManager(), sensorsMenuFragment0, true);
        }
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    public void onEventUnitChanged(Integer integer0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view0, Bundle bundle0) {
    }

    private void setSmartReturnToHomeEnabled(boolean z) {

        class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment.5 implements OnClickListener {
            final FlycMenuFragment dTz;
            final boolean val$enabled;

            com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment.5(FlycMenuFragment flycMenuFragment0, boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void setSmartReturnToHomeEnabledImpl(boolean z) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dTn.bc(z).subscribe(new -..Lambda.FlycMenuFragment.irRgNUTtECnfWnFVJA2xTZeFDjs(this, z)));
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment.6 {
        static final int[] dtH;

        static {
        }
    }

}

