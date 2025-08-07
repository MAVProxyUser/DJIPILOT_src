package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import dji.common.bus.UXSDKEventBus;
import dji.common.error.DJIError;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.R.drawable;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.Events.FocusModeSetEvent;
import dji.ui.model.base.BaseWidgetAppearances;

public class FocusExposureSwitchWidget extends DULFrameLayoutWidget implements View.OnClickListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlMode extends Enum {
        public static final enum ControlMode AUTO_FOCUS;
        public static final enum ControlMode CENTER_METER;
        public static final enum ControlMode MANUAL_FOCUS;
        public static final enum ControlMode SPOT_METER;
        private static final ControlMode[] mVr;

        static {
        }

        private ControlMode(String s, int v) {
        }

        public static ControlMode valueOf(String s) {
        }

        public static ControlMode[] values() {
        }
    }

    private static final String TAG;
    private ControlMode mUR;
    private ImageView mVm;
    private boolean mVn;
    private int mVo;
    private DJIKey mVp;
    private BaseWidgetAppearances msQ;

    public FocusExposureSwitchWidget(Context context0) {
        super(context0, null, 0);
    }

    public FocusExposureSwitchWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FocusExposureSwitchWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlMode focusExposureSwitchWidget$ControlMode0) {
        switch(dji.ui.widget.FocusExposureSwitchWidget.3.muD[focusExposureSwitchWidget$ControlMode0.ordinal()]) {
            case 1: {
                this.mVo = drawable.rectangle_1112_metering_icon;
                this.mUR = ControlMode.SPOT_METER;
                UXSDKEventBus.getInstance().post(this.mUR);
                this.Wwwwwwwwwwwwwwwwwwwwwwwww(null);
                return;
            }
            case 2: 
            case 3: {
                if(this.mVn) {
                    this.mVo = drawable.mf_area;
                    this.mUR = ControlMode.MANUAL_FOCUS;
                }
                else {
                    this.mVo = drawable.rectangle_314_copy_2;
                    this.mUR = ControlMode.AUTO_FOCUS;
                }
                UXSDKEventBus.getInstance().post(this.mUR);
                this.Wwwwwwwwwwwwwwwwwwwwwwwww(null);
                return;
            }
            default: {
                UXSDKEventBus.getInstance().post(this.mUR);
                this.Wwwwwwwwwwwwwwwwwwwwwwwww(null);
                return;
            }
        }
    }

    static ControlMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusExposureSwitchWidget focusExposureSwitchWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusExposureSwitchWidget focusExposureSwitchWidget0, ControlMode focusExposureSwitchWidget$ControlMode0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusExposureSwitchWidget focusExposureSwitchWidget0, boolean z) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mVp = CameraKey.createLensKey("MeteringMode", this.keyIndex, this.lensIndex);
        this.Wwwwwwwwwwwwwwwwwww(CameraKey.create("LensIsFocusAssistantWorking"));
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {

        class dji.ui.widget.FocusExposureSwitchWidget.1 implements Action1 {
            final FocusExposureSwitchWidget mVq;

            dji.ui.widget.FocusExposureSwitchWidget.1() {
                FocusExposureSwitchWidget.this = focusExposureSwitchWidget0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusModeSetEvent events$FocusModeSetEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {

        class dji.ui.widget.FocusExposureSwitchWidget.2 implements SetCallback {
            final FocusExposureSwitchWidget mVq;

            dji.ui.widget.FocusExposureSwitchWidget.2(FocusExposureSwitchWidget focusExposureSwitchWidget0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    class dji.ui.widget.FocusExposureSwitchWidget.3 {
        static final int[] muD;

        static {
        }
    }

}

