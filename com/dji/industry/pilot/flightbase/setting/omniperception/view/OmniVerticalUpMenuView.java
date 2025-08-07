package com.dji.industry.pilot.flightbase.setting.omniperception.view;

import android.content.Context;
import android.content.DialogInterface;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract.Presenter;
import com.dji.industry.pilot.flightbase.setting.omniperception.OnClickSpanListener;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableUnitSeekbarCell;
import com.dji.industry.pilot.utils.RxBusUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

public class OmniVerticalUpMenuView extends FrameLayout implements OnCheckedChangedListener {
    private CompositeDisposable cCd;
    private Presenter edK;
    private volatile boolean edX;
    public static final float edZ;
    private SimpleDialog eeh;
    private OnClickSpanListener eej;
    private float eeu;
    private float eev;
    private float eew;
    private float eex;
    private float eey;
    private float eez;
    SwitcherCell mAvoidanceEnableCell;
    SwitcherCell mRadarEnableCell;
    ImageView mStatusIV;
    TextView mTitleIV;
    AdjustableUnitSeekbarCell mUpAvoidDistanceSeekBar;
    AdjustableUnitSeekbarCell mUpRadarDistanceSeekBar;

    public OmniVerticalUpMenuView(Context context0, AttributeSet attributeSet0, int v, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    public OmniVerticalUpMenuView(Context context0, AttributeSet attributeSet0, Presenter omniPerceptionMenuContract$Presenter0) {
        this(context0, attributeSet0, 0, omniPerceptionMenuContract$Presenter0);
    }

    public OmniVerticalUpMenuView(Context context0, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    private Observable Ccccccccccc(float f) {
        if((f <= this.eev)) {
            return Observable.just(Boolean.valueOf(false));
        }
        return f > this.eew ? Observable.just(Boolean.valueOf(true)) : this.Xxxxxxxx(f - 0.1f).subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).map(new -..Lambda.OmniVerticalUpMenuView.NK_u-2BKxeNOrppikSPj8RpFdnA(this, f - 0.1f));
    }

    private void EC() {

        class com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniVerticalUpMenuView.1 extends ClickableSpan {
            final OmniVerticalUpMenuView eeA;

            com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniVerticalUpMenuView.1() {
                OmniVerticalUpMenuView.this = omniVerticalUpMenuView0;
                super();
            }

            @Override  // android.text.style.ClickableSpan
            public void onClick(View view0) {
            }
        }

    }

    private static Boolean Uuu(Boolean boolean0) throws Exception {
    }

    private static Boolean Uuuu(Boolean boolean0) throws Exception {
    }

    private void Uuuuuuu(Boolean boolean0) throws Exception {
    }

    private ObservableSource Uuuuuuuu(Boolean boolean0) throws Exception {
    }

    private void Uuuuuuuuu(Boolean boolean0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRadarEnableCell, boolean0.booleanValue());
    }

    private ObservableSource Www(Float float0) throws Exception {
    }

    private ObservableSource Wwww(Float float0) throws Exception {
        this.eez = (float)float0;
        this.mUpRadarDistanceSeekBar.setValue(float0.floatValue());
        return Observable.just(float0);
    }

    private void Wwwww(Float float0) throws Exception {
    }

    private void Wwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
        return boolean0.booleanValue() ? this.Xxxxxxxx(f) : Observable.just(Boolean.valueOf(false));
    }

    private void Wwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.eew = f;
            return;
        }
        this.mUpAvoidDistanceSeekBar.setValue(this.eew);
    }

    private Boolean Wwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
        this.eeh = null;
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(switcherCell0, z);
        int v = 0;
        int v1 = (this.mAvoidanceEnableCell.isChecked()) || (this.mRadarEnableCell.isChecked()) ? 1 : 0;
        this.mUpAvoidDistanceSeekBar.setVisibility((v1 == 0 ? 8 : 0));
        AdjustableUnitSeekbarCell adjustableUnitSeekbarCell0 = this.mUpRadarDistanceSeekBar;
        if(v1 == 0) {
            v = 8;
        }
        adjustableUnitSeekbarCell0.setVisibility(v);
    }

    private static Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0, Float float1) throws Exception {
        return ((float)float0) >= ((float)float1) ? ((float)(((float)float0) + 0.1f)) : ((float)0.0f);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    static OnClickSpanListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OmniVerticalUpMenuView omniVerticalUpMenuView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter omniPerceptionMenuContract$Presenter0) {
    }

    private void X(View view0) throws Exception {
    }

    Observable Xxxxx(float f) {
    }

    Observable Xxxxxxxx(float f) {
    }

    private void Zz(float f) {
    }

    private Observable Zzz(float f) {
    }

    private void Zzzz(float f) {
        if(f <= this.eeu && f >= this.eev) {
            CompositeDisposable compositeDisposable0 = this.cCd;
            if(compositeDisposable0 == null) {
                return;
            }
            compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(this.Zzz(f).flatMap(new -..Lambda.OmniVerticalUpMenuView.1BZK08JP3shErL4KY08XqB0XbrQ(this, f)).subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.OmniVerticalUpMenuView.dpNfq2-CS-rIeaK7wpVw0rdbYZA(this, f)));
            return;
        }
        this.mUpAvoidDistanceSeekBar.setValue(this.eew);
    }

    private void aHH() {
        int v = (this.mAvoidanceEnableCell.isChecked()) || (this.mRadarEnableCell.isChecked()) ? 0x7F0806EB : 0x7F0806E9;  // drawable:pfd_vertical_perception_upward
        this.mStatusIV.setImageResource(v);
    }

    private void aqe() {
    }

    public static void lambda$852WJ6ifszGre2AIEipeFBvd27w(OmniVerticalUpMenuView omniVerticalUpMenuView0, SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static ObservableSource lambda$8JFIdNg2SE0wbgAC1pbfXpc6Vi8(OmniVerticalUpMenuView omniVerticalUpMenuView0, Float float0) {
    }

    public static ObservableSource lambda$AkYSF0g2RG75OFxfTCeZJql8b30(OmniVerticalUpMenuView omniVerticalUpMenuView0, float f, Boolean boolean0) {
    }

    public static void lambda$AlTSfrdLr2k71htU6agVGSPf0Tg(OmniVerticalUpMenuView omniVerticalUpMenuView0, float f) {
    }

    public static Float lambda$CNb9-dPtMO6mi5eiM28fp9Gar0M(Float float0, Float float1) {
        return OmniVerticalUpMenuView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float0, float1);
    }

    public static void lambda$Ei60zkuRJjq99sJnauXKCkBzO54(OmniVerticalUpMenuView omniVerticalUpMenuView0, Float float0) {
        omniVerticalUpMenuView0.Wwwww(float0);
    }

    public static void lambda$KQsLsD6PVNbuPwKdIhC5j-AcjCA(OmniVerticalUpMenuView omniVerticalUpMenuView0, boolean z, Boolean boolean0) {
    }

    public static void lambda$MvkqqxfZM2dpiREVO14WV2Pirwk(OmniVerticalUpMenuView omniVerticalUpMenuView0, DialogInterface dialogInterface0) {
    }

    public static Boolean lambda$NK_u-2BKxeNOrppikSPj8RpFdnA(OmniVerticalUpMenuView omniVerticalUpMenuView0, float f, Boolean boolean0) {
    }

    public static void lambda$TU28-EH7ArO7l96GP6IzI7OQcDU(OmniVerticalUpMenuView omniVerticalUpMenuView0, SingleEmitter singleEmitter0) {
        omniVerticalUpMenuView0.Wwwwwwwwwwww(singleEmitter0);
    }

    public static void lambda$_TlErwYA5jLvDANsNBTXMTYPMbY(OmniVerticalUpMenuView omniVerticalUpMenuView0, boolean z, Boolean boolean0) {
    }

    public static ObservableSource lambda$abQ5wbi3huxTTHHWXt2SiGES8fA(OmniVerticalUpMenuView omniVerticalUpMenuView0, Float float0) {
    }

    public static void lambda$azcGKK9Kwovq0wVyK6shhuSyGYI(OmniVerticalUpMenuView omniVerticalUpMenuView0, SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$dpNfq2-CS-rIeaK7wpVw0rdbYZA(OmniVerticalUpMenuView omniVerticalUpMenuView0, float f, Boolean boolean0) {
    }

    public static Boolean lambda$kCscS7-ULIrAtz-7muFfCEw2_1Y(Boolean boolean0) {
    }

    public static void lambda$kwCaUEUyA6k9D2SZT5ezdT92O48(OmniVerticalUpMenuView omniVerticalUpMenuView0, View view0) {
    }

    public static void lambda$pb9aVk0E6hOgLWDbsG0egHl5IjQ(OmniVerticalUpMenuView omniVerticalUpMenuView0, Boolean boolean0) {
    }

    public static void lambda$qbMj8kJs1aU9Ym5_NqqTlbsmh0k(OmniVerticalUpMenuView omniVerticalUpMenuView0, Boolean boolean0) {
    }

    public static void lambda$rYh8CMieSyUI9kaL0vc7A0wBPHo(OmniVerticalUpMenuView omniVerticalUpMenuView0, float f, Boolean boolean0) {
    }

    public static Boolean lambda$rpOXRSFSPrrzvvExJw2obTvurdA(Boolean boolean0) {
    }

    public static ObservableSource lambda$rsucf65Tjhj0TUR0mykPtH8Btx8(OmniVerticalUpMenuView omniVerticalUpMenuView0, Boolean boolean0) {
    }

    public static void lambda$sNAAa28tou7GdG_HJoQqljGMet4(OmniVerticalUpMenuView omniVerticalUpMenuView0, float f) {
    }

    public static Boolean lambda$x6-Ar2xM_EF3D4ysSU74ZdKU8Kg(OmniVerticalUpMenuView omniVerticalUpMenuView0, float f, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        if(this.cCd != null && !this.cCd.isDisposed()) {
            this.cCd.dispose();
            this.cCd = null;
        }
        RxBusUtil.unregister(this);
        super.onDetachedFromWindow();
    }

    public void setSpanListener(OnClickSpanListener onClickSpanListener0) {
    }

    private void setUpwardRadarObstacleAvoidanceEnabled(boolean z) {
        CompositeDisposable compositeDisposable0 = this.cCd;
        if(compositeDisposable0 == null) {
            return;
        }
        compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(this.edK.eS(z).subscribe(new -..Lambda.OmniVerticalUpMenuView.KQsLsD6PVNbuPwKdIhC5j-AcjCA(this, z)));
    }

    private void setUpwardVisionObstacleAvoidanceEnabled(boolean z) {
    }
}

