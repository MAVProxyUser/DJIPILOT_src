package com.dji.industry.pilot.flightbase.setting.omniperception.view;

import android.content.Context;
import android.content.DialogInterface;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.GravityEnum;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.flightbase.setting.center.MenuSettingManager;
import com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract.Presenter;
import com.dji.industry.pilot.flightbase.setting.omniperception.OnClickSpanListener;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableUnitSeekbarCell;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

public class OmniVerticalDownMenuView extends FrameLayout implements OnCheckedChangedListener {
    private CompositeDisposable cCd;
    private Presenter edK;
    private volatile boolean edX;
    public static final float edZ;
    private SimpleDialog eeh;
    private OnClickSpanListener eej;
    private float eem;
    private float een;
    private float eeo;
    private float eep;
    private float eeq;
    private float eer;
    SwitcherCell mAvoidanceEnableCell;
    AdjustableUnitSeekbarCell mDownAvoidDistanceSeekBar;
    AdjustableUnitSeekbarCell mDownRadarDistanceSeekBar;
    ImageView mStatusIV;
    TextView mTitleIV;

    public OmniVerticalDownMenuView(Context context0, AttributeSet attributeSet0, int v, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    public OmniVerticalDownMenuView(Context context0, AttributeSet attributeSet0, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    public OmniVerticalDownMenuView(Context context0, Presenter omniPerceptionMenuContract$Presenter0) {
        this(context0, null, omniPerceptionMenuContract$Presenter0);
    }

    private void EC() {

        class com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniVerticalDownMenuView.1 extends ClickableSpan {
            final OmniVerticalDownMenuView ees;

            com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniVerticalDownMenuView.1(OmniVerticalDownMenuView omniVerticalDownMenuView0) {
            }

            @Override  // android.text.style.ClickableSpan
            public void onClick(View view0) {
            }
        }

    }

    private ObservableSource Kkkkkkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private ObservableSource Kkkkkkkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private static Boolean Uuuuu(Boolean boolean0) throws Exception {
        return boolean0;
    }

    private static Boolean Uuuuuu(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
        if(!this.edX) {
            this.edX = true;
            singleEmitter0.onSuccess(OmniVerticalDownMenuView.inflate(this.getContext(), 0x7F0D0299, null));  // layout:setting_menu_omni_vertical_bottom_layout
            return;
        }
        singleEmitter0.onSuccess(this);
    }

    private void Wwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private static Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0, Float float1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    static OnClickSpanListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OmniVerticalDownMenuView omniVerticalDownMenuView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter omniPerceptionMenuContract$Presenter0) {
        this.cCd = new CompositeDisposable();
        Disposable disposable0 = Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.OmniVerticalDownMenuView.7hUwLvqoQZy-9eTo7FOwQI9lMXo(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL()).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.OmniVerticalDownMenuView.llfDI4KuTsaU2ZbrtyPdw83JJLs(this));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void X(View view0) throws Exception {
        if(!(view0 instanceof OmniVerticalDownMenuView)) {
            this.addView(view0);
            ButterKnife.bind(this);
            MenuSettingManager.getInstance().ae(view0);
            this.EC();
        }
        this.aqe();
    }

    Observable Xxxx(float f) {
        return this.edK.Xxxx(f).map(-..Lambda.OmniVerticalDownMenuView.4XXP9lFLAyxETGZjLMTvutxglvA.INSTANCE);
    }

    Observable Xxxxxxx(float f) {
    }

    private Observable Zzzzz(float f) {
    }

    private void Zzzzzz(float f) {
        if(f <= this.eep && f >= this.eeq) {
            CompositeDisposable compositeDisposable0 = this.cCd;
            if(compositeDisposable0 == null) {
                return;
            }
            compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(this.Zzzzz(f).flatMap(new -..Lambda.OmniVerticalDownMenuView.TbVZV13LRrCt9p5zJualhAmap1w(this, f)).subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.OmniVerticalDownMenuView.kSFGtcCPoKil_XvT9YTAoW-HqlI(this, f)));
            return;
        }
        this.mDownRadarDistanceSeekBar.setValue(this.eer);
    }

    private Observable Zzzzzzz(float f) {
    }

    private void Zzzzzzzz(float f) {
    }

    private void aHH() {
    }

    private void aqe() {
    }

    private void fb(boolean z) {
    }

    public static Boolean lambda$1Nm2Ba6kf9dK--Lt4oW28joCwMw(OmniVerticalDownMenuView omniVerticalDownMenuView0, float f, Boolean boolean0) {
    }

    public static Boolean lambda$4XXP9lFLAyxETGZjLMTvutxglvA(Boolean boolean0) {
    }

    public static void lambda$7hUwLvqoQZy-9eTo7FOwQI9lMXo(OmniVerticalDownMenuView omniVerticalDownMenuView0, SingleEmitter singleEmitter0) {
        omniVerticalDownMenuView0.Wwwwwwwwwwww(singleEmitter0);
    }

    public static Boolean lambda$8_IMsotRR-IpRye_yQ2_AwkGygg(Boolean boolean0) {
    }

    public static void lambda$AfCQ91bdnPuemXuc09255R1lfbA(OmniVerticalDownMenuView omniVerticalDownMenuView0, float f) {
        omniVerticalDownMenuView0.Zzzzzz(f);
    }

    public static Float lambda$EMZz1FDm3sp8LXu7w5_OEJvfSjU(Float float0, Float float1) {
    }

    public static void lambda$FHyagKQ2bLNsx4jHWV5zHqyKyRQ(OmniVerticalDownMenuView omniVerticalDownMenuView0, boolean z, Boolean boolean0) {
    }

    public static ObservableSource lambda$LjLxCbobViOYh97bsIGVMe3G-fg(OmniVerticalDownMenuView omniVerticalDownMenuView0, Float float0) {
    }

    public static void lambda$PxGfEiZyYFoNBGEahu9hqSzXvSc(OmniVerticalDownMenuView omniVerticalDownMenuView0, Float float0) {
        omniVerticalDownMenuView0.Kkkkkkkkkkkkkkkkkkkkkkkkkk(float0);
    }

    public static void lambda$Q2EFLP06dtfj1SGuVOc3UKnSlgc(OmniVerticalDownMenuView omniVerticalDownMenuView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static ObservableSource lambda$TbVZV13LRrCt9p5zJualhAmap1w(OmniVerticalDownMenuView omniVerticalDownMenuView0, float f, Boolean boolean0) {
        return omniVerticalDownMenuView0.Wwwwwwwwwwwwwwwwwwwwwwwwww(f, boolean0);
    }

    public static ObservableSource lambda$XAE-b87Rb7YbUsRKoS88eKBtn3A(OmniVerticalDownMenuView omniVerticalDownMenuView0, float f, Boolean boolean0) {
    }

    public static void lambda$_u1ikx6y_blCW1pDSlFUMr8rhqc(OmniVerticalDownMenuView omniVerticalDownMenuView0, DialogInterface dialogInterface0) {
        omniVerticalDownMenuView0.Wwwwwwwwwwwwwwwwww(dialogInterface0);
    }

    public static Boolean lambda$a1EE8wMGd3EancNsqmxcaMJea-s(OmniVerticalDownMenuView omniVerticalDownMenuView0, float f, Boolean boolean0) {
    }

    public static void lambda$bBscXq0LOFaDI6a_uL3a_0BZ_k0(OmniVerticalDownMenuView omniVerticalDownMenuView0, float f) {
    }

    public static void lambda$kSFGtcCPoKil_XvT9YTAoW-HqlI(OmniVerticalDownMenuView omniVerticalDownMenuView0, float f, Boolean boolean0) {
    }

    public static void lambda$llfDI4KuTsaU2ZbrtyPdw83JJLs(OmniVerticalDownMenuView omniVerticalDownMenuView0, View view0) {
    }

    public static ObservableSource lambda$q6CQwhFnWSmzN9pMRJv3tdZVu6E(OmniVerticalDownMenuView omniVerticalDownMenuView0, Float float0) {
    }

    public static void lambda$sCt3h9pEDqmx_Jy-kT-rlo7PcIQ(OmniVerticalDownMenuView omniVerticalDownMenuView0, SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        omniVerticalDownMenuView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(switcherCell0, materialDialog0, dialogAction0);
    }

    public static void lambda$ukyY0rGmPVRUBy8qDHVSwspnO8Y(OmniVerticalDownMenuView omniVerticalDownMenuView0, float f, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        if(switcherCell0.getId() == 0x7F0A0982) {  // id:omni_perception_avoidance_vertical_switch_cell
            if(z) {
                this.setVerticalAvoidEnabled(true);
            }
            else {
                if(this.eeh == null) {
                    this.eeh = new Builder(this.getContext()).gj(0x7F111A97).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum.START).gA(0x7F1100E0).gs(0x7F1100E4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.OmniVerticalDownMenuView.Q2EFLP06dtfj1SGuVOc3UKnSlgc(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.OmniVerticalDownMenuView.sCt3h9pEDqmx_Jy-kT-rlo7PcIQ(this, switcherCell0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.OmniVerticalDownMenuView._u1ikx6y_blCW1pDSlFUMr8rhqc(this)).ae(false).QY();  // string:setting_ui_dlg_brake_notice_down "When disabled, the aircraft will not be 
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    // able to detect obstacles below it. The aircraft cannot give out warnings or automatically 
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    // brake when obstacles are too close. Disable?"
                }
                if(!this.eeh.isShowing()) {
                    this.eeh.show();
                    return;
                }
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setSpanListener(OnClickSpanListener onClickSpanListener0) {
    }

    private void setVerticalAvoidEnabled(boolean z) {
    }
}

