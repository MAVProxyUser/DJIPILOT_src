package com.dji.industry.pilot.flightbase.checklist.compass;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.CompassCalibrationState;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.ProductKey;
import io.reactivex.disposables.CompositeDisposable;

public class CompassCalibrationDialog extends BaseDialog implements KeyView {
    private Model dqS;
    private View dtP;
    private KeyPresenter dtQ;
    private DJIKey dtR;
    private DJIKey dtS;
    private DJIKey dtT;
    private DJIKey dtU;
    private DJIKey dtV;
    private DJIKey dtW;
    private CompassCalibrationState dtX;
    private boolean isCalibrating;
    View mBottomDivider;
    private CompositeDisposable mCompositeDisposable;
    ImageView mIllustationIv;
    TextView mLeftBtn;
    TextView mRightBtn;
    TextView mStepTv;
    TextView mTitleTv;

    public CompassCalibrationDialog(Context context0) {
    }

    public CompassCalibrationDialog(Context context0, int v) {
    }

    protected CompassCalibrationDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    private static void Kkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QE() {
    }

    private static Boolean Wwwww(Throwable throwable0) throws Exception {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassCalibrationState compassCalibrationState0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassCalibrationState compassCalibrationState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassCalibrationState compassCalibrationState0) {
    }

    private void initialize(Context context0) {
        this.dtP = LayoutInflater.from(context0).inflate(0x7F0D00D0, null);  // layout:dialog_compass_calibration
        ButterKnife.bind(this, this.dtP);
        this.mCompositeDisposable = new CompositeDisposable();
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dtR = ProductKey.create("ModelName");
        this.dtS = FlightControllerKey.create("CompassStartCalibration");
        this.dtT = FlightControllerKey.create("CompassStopCalibration");
        this.dtU = FlightControllerKey.create("CompassCalibrationStatus");
        this.dtV = FlightControllerKey.create("CompassIsCalibrating");
        this.dtW = ProductKey.create("Connection");
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtR);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtU);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtV);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtW);
        this.dqS = (Model)this.dtQ.getValue(this.dtR);
        this.mV(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassCalibrationState.HORIZONTAL));
    }

    public static void lambda$PoYE0bIo3PUyS5yDq1uaJ0np2mg(Boolean boolean0) {
    }

    public static Boolean lambda$YZ0ForvhnTHLr7ro1vi1e-DUSq4(Throwable throwable0) {
        return CompassCalibrationDialog.Wwwww(throwable0);
    }

    private void mV(int v) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)this.mIllustationIv.getLayoutParams();
        viewGroup$MarginLayoutParams0.topMargin = 0;
        viewGroup$MarginLayoutParams0.bottomMargin = 0;
        switch(v) {
            case 0x7F080880:   // drawable:setting_ui_fail
            case 0x7F080928: {  // drawable:setting_ui_success
                viewGroup$MarginLayoutParams0.topMargin = this.getContext().getResources().getDimensionPixelSize(0x7F070379);  // dimen:dialog_content_margin_top
                viewGroup$MarginLayoutParams0.bottomMargin = this.getContext().getResources().getDimensionPixelSize(0x7F070379);  // dimen:dialog_content_margin_top
                this.mIllustationIv.setImageResource(v);
                return;
            }
            default: {
                this.mIllustationIv.setImageResource(v);
                return;
            }
        }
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

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(this.dtU == dJIKey0) {
            if(((CompassCalibrationState)object0) != CompassCalibrationState.UNKNOWN && ((CompassCalibrationState)object0) != CompassCalibrationState.NOT_CALIBRATING) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((CompassCalibrationState)object0));
            }
            else if(((CompassCalibrationState)object0) == CompassCalibrationState.NOT_CALIBRATING && this.dtX != CompassCalibrationState.SUCCESSFUL && this.dtX != CompassCalibrationState.FAILED) {
                this.dismiss();
            }
            this.dtX = (CompassCalibrationState)object0;
            return;
        }
        if((this.dtW.equals(dJIKey0)) && !((Boolean)object0).booleanValue()) {
            this.dismiss();
        }
    }
}

