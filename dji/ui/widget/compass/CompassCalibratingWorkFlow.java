package dji.ui.widget.compass;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.AttributeSet;
import dji.common.flightcontroller.CompassCalibrationState;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.callback.ActionCallback;
import dji.ui.base.OldFrameLayoutWidget;
import dji.ui.internal.ImageDialog;

public class CompassCalibratingWorkFlow extends OldFrameLayoutWidget {
    private CompassCalibrationState calibrationState;
    private static final String mYg;
    private static final String mYh;
    private static final String mYi;
    private static final String mYj;
    private static final String mYk;
    private static final String mYl;
    private static final String mYm;
    private static final String mYn;
    private static final String mYo;
    private static final String mYp;
    private static final String mYq;
    private static final String mYr;
    private ImageDialog mYs;
    private FlightControllerKey mYt;

    public CompassCalibratingWorkFlow(Context context0) {
    }

    public CompassCalibratingWorkFlow(Context context0, AttributeSet attributeSet0) {
    }

    public CompassCalibratingWorkFlow(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static String Ill(Model model0) {
    }

    private void VA(int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionCallback actionCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassCalibratingWorkFlow compassCalibratingWorkFlow0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionCallback actionCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassCalibratingWorkFlow compassCalibratingWorkFlow0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mYt)) {
            this.calibrationState = (CompassCalibrationState)object0;
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public boolean dXU() {
    }

    private void ecW() {
    }

    public void ecX() {

        class dji.ui.widget.compass.CompassCalibratingWorkFlow.1 implements DialogInterface.OnClickListener {
            final CompassCalibratingWorkFlow mYu;

            dji.ui.widget.compass.CompassCalibratingWorkFlow.1() {
                CompassCalibratingWorkFlow.this = compassCalibratingWorkFlow0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class dji.ui.widget.compass.CompassCalibratingWorkFlow.2 implements DialogInterface.OnClickListener {
            final CompassCalibratingWorkFlow mYu;

            dji.ui.widget.compass.CompassCalibratingWorkFlow.2(CompassCalibratingWorkFlow compassCalibratingWorkFlow0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
                CompassCalibratingWorkFlow.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mYu);
            }
        }

    }

    private void ecY() {
        if(this.mYs != null && (this.mYs.isShowing())) {
            this.mYs.dismiss();
            this.mYs = null;
        }
    }

    private void ecZ() {
        this.ecY();
        CompassCalibratingWorkFlow.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        new Handler().postDelayed(new Runnable() {
            final CompassCalibratingWorkFlow mYu;

            @Override
            public void run() {
            }
        }, 50L);
    }

    private void eda() {
    }

    private boolean edb() {
    }

    public int getCompassHResId() {
    }

    public int getCompassVResId() {
    }

    private String getProductModelResName() {
    }

    @Override  // dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

