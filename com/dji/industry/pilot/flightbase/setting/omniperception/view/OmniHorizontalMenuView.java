package com.dji.industry.pilot.flightbase.setting.omniperception.view;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.GravityEnum;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuContract.Presenter;
import com.dji.industry.pilot.flightbase.setting.omniperception.OnClickSpanListener;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableUnitSeekbarCell;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

public class OmniHorizontalMenuView extends FrameLayout implements OnCheckedChangedListener {
    private static final String TAG;
    private CompositeDisposable cCd;
    private Presenter edK;
    private volatile boolean edX;
    public static final float edZ;
    public static final float eea;
    private float eeb;
    private float eec;
    private float eed;
    private float eee;
    private float eef;
    private float eeg;
    private SimpleDialog eeh;
    private SimpleDialog eei;
    private OnClickSpanListener eej;
    AdjustableUnitSeekbarCell mAvoidanceDistanceSeekBar;
    SwitcherCell mAvoidanceEnableCell;
    AdjustableUnitSeekbarCell mRadarDistanceSeekBar;
    SwitcherCell mRadarEnableCell;
    ImageView mStatusIV;
    TextView mTitleIV;

    public OmniHorizontalMenuView(Context context0, AttributeSet attributeSet0, int v, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    public OmniHorizontalMenuView(Context context0, AttributeSet attributeSet0, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    public OmniHorizontalMenuView(Context context0, Presenter omniPerceptionMenuContract$Presenter0) {
    }

    private void EC() {
        com.dji.industry.pilot.flightbase.setting.omniperception.view.OmniHorizontalMenuView.1 omniHorizontalMenuView$10 = new ClickableSpan() {
            final OmniHorizontalMenuView eek;

            @Override  // android.text.style.ClickableSpan
            public void onClick(View view0) {
            }
        };
        SpannableString spannableString0 = new SpannableString(this.mTitleIV.getText() + " ");
        spannableString0.setSpan(omniHorizontalMenuView$10, spannableString0.length() - 1, spannableString0.length(), 17);
        Drawable drawable0 = ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 0x7F080867);  // drawable:setting_omni_more_information
        drawable0.setBounds(0, 10, drawable0.getIntrinsicWidth(), drawable0.getIntrinsicHeight() + 10);
        spannableString0.setSpan(new ImageSpan(drawable0, 1), spannableString0.length() - 1, spannableString0.length(), 17);
        this.mTitleIV.setText(spannableString0);
        this.mTitleIV.setHighlightColor(0);
        this.mTitleIV.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void Uuuuuuu(Boolean boolean0) throws Exception {
    }

    private ObservableSource Uuuuuuuu(Boolean boolean0) throws Exception {
        this.mRadarEnableCell.setVisibility((boolean0.booleanValue() ? 0 : 8));
        return boolean0.booleanValue() ? this.edK.aHm().subscribeOn(Schedulers.ekL()) : Observable.just(Boolean.valueOf(false));
    }

    private void Uuuuuuuuu(Boolean boolean0) throws Exception {
    }

    private static Boolean Uuuuuuuuuu(Boolean boolean0) throws Exception {
    }

    private static Boolean Uuuuuuuuuuu(Boolean boolean0) throws Exception {
        return boolean0;
    }

    private ObservableSource Www(Float float0) throws Exception {
    }

    private ObservableSource Wwww(Float float0) throws Exception {
    }

    private void Wwwww(Float float0) throws Exception {
    }

    private void Wwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
        this.eeh = null;
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
        return boolean0.booleanValue() ? this.Xxxxxx(f) : Observable.just(Boolean.valueOf(false));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
        return boolean0.booleanValue() ? this.Xxx(f) : Observable.just(Boolean.valueOf(false));
    }

    private static Float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0, Float float1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.eeg = f;
            return;
        }
        this.mRadarDistanceSeekBar.setValue(this.eeg);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    static OnClickSpanListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OmniHorizontalMenuView omniHorizontalMenuView0) {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.eed = f;
            this.mAvoidanceDistanceSeekBar.setValue(this.eed);
        }
        return boolean0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter omniPerceptionMenuContract$Presenter0) {
    }

    private void X(View view0) throws Exception {
    }

    private void Xx(float f) {
    }

    Observable Xxx(float f) {
    }

    Observable Xxxxxx(float f) {
        return this.edK.Xxxxxx(f).map(-..Lambda.OmniHorizontalMenuView.TpIICCc21ngmMtWUmDG5mQJRtxc.INSTANCE);
    }

    private Observable Zzzzzzzzz(float f) {
    }

    private void Zzzzzzzzzz(float f) {
    }

    private Observable Zzzzzzzzzzz(float f) {
    }

    private void aHH() {
    }

    private void aHI() {
    }

    private void aqe() {
    }

    public static ObservableSource lambda$376drLjBeuKXzFKe3TIeV_X38Qo(OmniHorizontalMenuView omniHorizontalMenuView0, Float float0) {
    }

    public static ObservableSource lambda$7UTM46bcrYqQtq9JlXcQIfO-Gaw(OmniHorizontalMenuView omniHorizontalMenuView0, Float float0) {
    }

    public static void lambda$9S42Q51GwI6fdfn9py-iacr701k(OmniHorizontalMenuView omniHorizontalMenuView0, float f, Boolean boolean0) {
        omniHorizontalMenuView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, boolean0);
    }

    public static void lambda$9u0LFP8-JY9eup8M7x_h2adWsUk(OmniHorizontalMenuView omniHorizontalMenuView0, boolean z, Boolean boolean0) {
    }

    public static ObservableSource lambda$AMEPqoW7sK3OSL6F0XHf2rABzZ8(OmniHorizontalMenuView omniHorizontalMenuView0, Boolean boolean0) {
        return omniHorizontalMenuView0.Uuuuuuuu(boolean0);
    }

    public static ObservableSource lambda$BzXqBNkejugaD2AnM7s4qnbWKrg(OmniHorizontalMenuView omniHorizontalMenuView0, float f, Boolean boolean0) {
    }

    public static void lambda$GNp88qIdYUnfudCGeuBu8hmzIzo(OmniHorizontalMenuView omniHorizontalMenuView0, SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static Boolean lambda$I3e0eNYA3mWjVejnzReVc_5_7dk(Boolean boolean0) {
    }

    public static void lambda$IN0Uyg95lc6E05q9OyU8pk_ir10(OmniHorizontalMenuView omniHorizontalMenuView0, float f) {
    }

    public static void lambda$LIECtI7BgcXlYtefkCG_WBpyd0s(OmniHorizontalMenuView omniHorizontalMenuView0, Float float0) {
    }

    public static void lambda$OFWeOh70cJHQSrKX7OH3sxCeFes(OmniHorizontalMenuView omniHorizontalMenuView0, float f, Boolean boolean0) {
    }

    public static void lambda$QvMRBtZJOruFSGZke7twyAyagIg(OmniHorizontalMenuView omniHorizontalMenuView0, boolean z, Boolean boolean0) {
        omniHorizontalMenuView0.Wwwwwwwwwwwwww(z, boolean0);
    }

    public static Boolean lambda$TpIICCc21ngmMtWUmDG5mQJRtxc(Boolean boolean0) {
        return OmniHorizontalMenuView.Uuuuuuuuuu(boolean0);
    }

    public static void lambda$UDT1DiQRtpK10kHQ7VIqLFcfcBk(OmniHorizontalMenuView omniHorizontalMenuView0, Boolean boolean0) {
    }

    public static void lambda$UfftEvGIyAONuX8hPYr9HP0Iz14(OmniHorizontalMenuView omniHorizontalMenuView0, SingleEmitter singleEmitter0) {
    }

    public static Float lambda$Vh0U6QRpQytCckiTCv9DusYuTFA(Float float0, Float float1) {
    }

    public static void lambda$_S1RbSjlsSqEfV6onUrRnmRHuS8(OmniHorizontalMenuView omniHorizontalMenuView0, SwitcherCell switcherCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        omniHorizontalMenuView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(switcherCell0, materialDialog0, dialogAction0);
    }

    public static void lambda$cVDujnBRQyNtl3rkfPO7-Uh1YD0(OmniHorizontalMenuView omniHorizontalMenuView0, float f) {
    }

    public static Boolean lambda$hSPRFLDFqumT57pR5V3KfEmVMBU(OmniHorizontalMenuView omniHorizontalMenuView0, float f, Boolean boolean0) {
    }

    public static ObservableSource lambda$o7ajcKbPerSKtDVKcM_BcMCyM1o(OmniHorizontalMenuView omniHorizontalMenuView0, float f, Boolean boolean0) {
        return omniHorizontalMenuView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, boolean0);
    }

    public static void lambda$qciOGGmCxojNziuKpjXXIfTsDqs(OmniHorizontalMenuView omniHorizontalMenuView0, Boolean boolean0) {
    }

    public static void lambda$tvee7cmkTsXmAZd-yC5SZGEl4FI(OmniHorizontalMenuView omniHorizontalMenuView0, DialogInterface dialogInterface0) {
    }

    public static Boolean lambda$waqtCMNWkYKCayZ4tchX869CS0k(OmniHorizontalMenuView omniHorizontalMenuView0, float f, Boolean boolean0) {
    }

    public static void lambda$wyAAwnxnb5qqq4OU2QxCIA0RAEw(OmniHorizontalMenuView omniHorizontalMenuView0, View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        if(!z && (!this.mAvoidanceEnableCell.isChecked() && !this.mRadarEnableCell.isChecked())) {
            if(this.eeh != null && (this.eeh.isShowing())) {
                this.eeh.dismiss();
            }
            this.eeh = new Builder(this.getContext()).gj(0x7F111A98).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum.START).gA(0x7F1100E0).gs(0x7F1100E4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.OmniHorizontalMenuView.GNp88qIdYUnfudCGeuBu8hmzIzo(this, switcherCell0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.OmniHorizontalMenuView._S1RbSjlsSqEfV6onUrRnmRHuS8(this, switcherCell0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.OmniHorizontalMenuView.tvee7cmkTsXmAZd-yC5SZGEl4FI(this)).ae(false).QY();  // string:setting_ui_dlg_brake_notice_horizontal "When disabled, the aircraft will 
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     // be unable to detect obstacles in a horizontal direction. The aircraft is also unable 
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     // to display warnings or automatically brake when obstacles are too close. Disable?"
            this.eeh.show();
            return;
        }
        if(switcherCell0.getId() == 0x7F0A0981) {  // id:omni_perception_avoidance_horizontal_switch_cell
            this.setHorizontalVisionObstacleAvoidanceEnabled(z);
            return;
        }
        this.setHorizontalRadarObstacleAvoidanceEnabled(z);
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setHorizontalRadarObstacleAvoidanceEnabled(boolean z) {
    }

    private void setHorizontalVisionObstacleAvoidanceEnabled(boolean z) {
    }

    public void setSpanListener(OnClickSpanListener onClickSpanListener0) {
    }
}

