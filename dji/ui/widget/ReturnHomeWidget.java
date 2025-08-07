package dji.ui.widget;

import android.content.Context;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.ActionCallback;
import dji.ui.base.DULButtonWidget;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ButtonWidgetAppearances;

public class ReturnHomeWidget extends DULButtonWidget {
    private static final String TAG;
    private boolean areMotorsOn;
    private SlidingDialog fQf;
    private boolean isFlying;
    private boolean isGoingHome;
    private boolean jFG;
    private int mWY;
    private int mWZ;
    private int mXa;
    private int mXb;
    private ButtonWidgetAppearances mXc;
    private DJIKey mXd;
    private DJIKey mXe;
    private DJIKey mXf;
    private DJIKey mXg;
    private static final int mXh;
    private static final int mXi;
    private int mXj;

    public ReturnHomeWidget(Context context0) {
    }

    public ReturnHomeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ReturnHomeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Vy(int v) {

        class dji.ui.widget.ReturnHomeWidget.4 implements DialogInterface.OnDismissListener {
            final ReturnHomeWidget mXk;

            dji.ui.widget.ReturnHomeWidget.4(ReturnHomeWidget returnHomeWidget0) {
            }

            @Override  // android.content.DialogInterface$OnDismissListener
            public void onDismiss(DialogInterface dialogInterface0) {
                ReturnHomeWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mXk, 0);
            }
        }


        class dji.ui.widget.ReturnHomeWidget.3 implements OnEventListener {
            final ReturnHomeWidget mXk;

            dji.ui.widget.ReturnHomeWidget.3(ReturnHomeWidget returnHomeWidget0) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReturnHomeWidget returnHomeWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReturnHomeWidget returnHomeWidget0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReturnHomeWidget returnHomeWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReturnHomeWidget returnHomeWidget0, boolean z) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void ecM() {
        if(this.fQf != null && (this.fQf.isShowing())) {
            this.fQf.dismiss();
        }
    }

    private void ecN() {
    }

    private void ecO() {
    }

    private void ecP() {
    }

    private void ecQ() {
    }

    private void ecR() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void onCancelReturnHomeActionResult(DJIError dJIError0) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void onMeasure(int v, int v1) {
    }

    public void onReturnHomeActionResult(DJIError dJIError0) {
    }

    public void performCancelReturnHomeAction() {

        class dji.ui.widget.ReturnHomeWidget.2 implements ActionCallback {
            final ReturnHomeWidget mXk;

            dji.ui.widget.ReturnHomeWidget.2(ReturnHomeWidget returnHomeWidget0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    public void performReturnHomeAction() {

        class dji.ui.widget.ReturnHomeWidget.1 implements ActionCallback {
            final ReturnHomeWidget mXk;

            dji.ui.widget.ReturnHomeWidget.1(ReturnHomeWidget returnHomeWidget0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    public void wI(boolean z) {
    }

    public void wJ(boolean z) {
    }

    private void wK(boolean z) {
    }

    private void wL(boolean z) {
    }
}

