package dji.ui.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.CrossHair;
import dji.ui.internal.DULGridLine;
import dji.ui.internal.GimbalControlPoint;
import dji.ui.model.base.BaseWidgetAppearances;

public class FPVOverlayWidget extends DULFrameLayoutWidget implements View.OnTouchListener {
    private final Handler handler;
    private CrossHair mUL;
    private GimbalControlPoint mUM;
    private static final DJIKey mUN;
    private static final DJIKey mUO;
    private static final DJIKey mUP;
    private MeteringMode mUQ;
    private ControlMode mUR;
    private static final Integer[] mUS;
    private static final Integer[] mUT;
    private float mUU;
    private float mUV;
    private DULGridLine mUW;
    private static final int mUX;
    private Runnable mUY;

    static {
        FPVOverlayWidget.mUN = CameraKey.create("MeteringMode");
        FPVOverlayWidget.mUO = CameraKey.create("FocusTarget");
        FPVOverlayWidget.mUP = CameraKey.create("SpotMeteringTarget");
        Integer[] arr_integer = new Integer[8];
        Integer integer0 = (int)0;
        arr_integer[0] = integer0;
        Integer integer1 = (int)1;
        arr_integer[1] = integer1;
        Integer integer2 = (int)2;
        arr_integer[2] = integer2;
        Integer integer3 = (int)3;
        arr_integer[3] = integer3;
        Integer integer4 = (int)4;
        arr_integer[4] = integer4;
        Integer integer5 = (int)5;
        arr_integer[5] = integer5;
        Integer integer6 = (int)6;
        arr_integer[6] = integer6;
        arr_integer[7] = (int)7;
        FPVOverlayWidget.mUS = arr_integer;
        FPVOverlayWidget.mUT = new Integer[]{integer0, integer1, integer2, integer3, integer4, integer5, integer6, ((int)7), ((int)8), ((int)9), ((int)10), ((int)11)};
    }

    public FPVOverlayWidget(Context context0) {
    }

    public FPVOverlayWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public FPVOverlayWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void OO0000000(float f, float f1) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static CrossHair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FPVOverlayWidget fPVOverlayWidget0) {
    }

    static GimbalControlPoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FPVOverlayWidget fPVOverlayWidget0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FPVOverlayWidget fPVOverlayWidget0) {
        return fPVOverlayWidget0.mUV;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FPVOverlayWidget fPVOverlayWidget0) {
    }

    static ControlMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FPVOverlayWidget fPVOverlayWidget0, ControlMode focusExposureSwitchWidget$ControlMode0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onAttachedToWindow() {

        class dji.ui.widget.FPVOverlayWidget.2 implements Action1 {
            final FPVOverlayWidget mUZ;

            dji.ui.widget.FPVOverlayWidget.2() {
                FPVOverlayWidget.this = fPVOverlayWidget0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlMode focusExposureSwitchWidget$ControlMode0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ControlMode)object0));
            }
        }

    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    class dji.ui.widget.FPVOverlayWidget.1 implements Runnable {
        final FPVOverlayWidget mUZ;

        dji.ui.widget.FPVOverlayWidget.1(FPVOverlayWidget fPVOverlayWidget0) {
        }

        @Override
        public void run() {
        }
    }

}

