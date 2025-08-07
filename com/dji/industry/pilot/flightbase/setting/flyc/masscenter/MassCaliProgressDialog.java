package com.dji.industry.pilot.flightbase.setting.flyc.masscenter;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import java.util.Timer;
import java.util.TimerTask;

public class MassCaliProgressDialog extends BaseDialog implements KeyView {
    public interface OnCaliProgressListener {
        void aDZ();

        void hy(String arg1);

        void onCancel();
    }

    private View bOP;
    private final DJIKey dVd;
    private OnCaliProgressListener dVe;
    private Timer dVf;
    private int dVg;
    public static final int dVh;
    public static final int dVi;
    private static final int dVj;
    private static final int dVk;
    private static final int dVl;
    private static final int dVm;
    private static final int dVn;
    private KeyPresenter drg;
    TextView mMassCalibratingProgress;
    ProgressBar mMassCalibratingProgressBar;

    public MassCaliProgressDialog(Context context0) {
        this(context0, 0x7F120100);  // style:NoTitleDialog
    }

    public MassCaliProgressDialog(Context context0, int v) {
    }

    public MassCaliProgressDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        super(context0, z, dialogInterface$OnCancelListener0);
        this.dVd = FlightControllerKey.create("gravity_center_state");
        this.dVg = 0;
        this.initialize(context0);
    }

    private void Va() {

        class com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCaliProgressDialog.1 extends TimerTask {
            final MassCaliProgressDialog dVo;

            com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCaliProgressDialog.1(MassCaliProgressDialog massCaliProgressDialog0) {
            }

            private void PS() {
            }

            public static void lambda$hrMbxo0FgjZTa2qYzTLnA93eZpw(com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCaliProgressDialog.1 massCaliProgressDialog$10) {
                massCaliProgressDialog$10.PS();
            }

            @Override
            public void run() {
            }
        }

    }

    private String Wwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCaliProgressDialog massCaliProgressDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCaliProgressDialog massCaliProgressDialog0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCaliProgressListener massCaliProgressDialog$OnCaliProgressListener0) {
    }

    private void aDY() {
    }

    public void asD() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void dismiss() {
    }

    private void initialize(Context context0) {
    }

    private void jr(int v) {
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
    }

    public void onClick() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }

    private void stopTimer() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

