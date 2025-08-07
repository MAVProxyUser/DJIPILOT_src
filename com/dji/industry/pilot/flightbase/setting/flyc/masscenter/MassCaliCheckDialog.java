package com.dji.industry.pilot.flightbase.setting.flyc.masscenter;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class MassCaliCheckDialog extends BaseDialog implements KeyView {
    public interface OnClickListener {
        void onConfirm();
    }

    protected View bOP;
    private CompositeDisposable cCd;
    FlightControllerInteractor csP;
    private OnClickListener dUR;
    private final DJIKey dUS;
    private final DJIKey dUT;
    private boolean dUU;
    private boolean dUV;
    private boolean dUW;
    private String dUX;
    private boolean drV;
    private KeyPresenter drg;
    private final DJIKey duE;
    private final DJIKey dyQ;
    Button mConfirmBtn;
    TextView mHoverValue;
    TextView mPositionModeValue;
    TextView mWindlessValue;

    public MassCaliCheckDialog(Context context0) {
    }

    public MassCaliCheckDialog(Context context0, int v) {
    }

    public MassCaliCheckDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    private void Ooooooooooo(Boolean boolean0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0, Float float1) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnClickListener massCaliCheckDialog$OnClickListener0) {
        this.dUR = massCaliCheckDialog$OnClickListener0;
    }

    private void aDT() {
    }

    private void aDU() {
    }

    private void aDV() {
    }

    private void aDW() {
    }

    private void aDX() {
    }

    public void asD() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.aDT();
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dUS);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dUT);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dyQ);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duE);
    }

    private void atQ() {
    }

    private void auj() {
        boolean z = (this.dUV) && (this.drV) && (this.dUW) && (this.dUU);
        this.mConfirmBtn.setEnabled(z);
        this.mConfirmBtn.setTextColor(AndUtil.jb((z ? 0x7F0600B5 : 0x7F0600B6)));  // color:dialog_btn_blue
    }

    private void initialize(Context context0) {
        this.bOP = LayoutInflater.from(context0).inflate(0x7F0D01BD, null);  // layout:mass_cali_check_dialog
        ButterKnife.bind(this, this.bOP);
        this.atQ();
        this.cCd = new CompositeDisposable();
    }

    public static Boolean lambda$-LedwAJ7szBLVSwj5JfxCcci-cc(Float float0, Float float1) {
    }

    public static void lambda$vyxyPVu57mPdO0DoHZhJbMix9uE(MassCaliCheckDialog massCaliCheckDialog0, Boolean boolean0) {
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
    }

    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    private void registerListener() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

