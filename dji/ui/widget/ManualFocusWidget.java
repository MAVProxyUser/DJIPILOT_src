package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import dji.common.error.DJIError;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.internal.VerticalSlider;

public class ManualFocusWidget extends VerticalSlider {
    private static int mVP;
    private CameraKey mVQ;
    private CameraKey mVR;
    private int mVS;
    private CompositeSubscription subscription;

    static {
    }

    public ManualFocusWidget(Context context0, AttributeSet attributeSet0) {

        class dji.ui.widget.ManualFocusWidget.1 implements Action1 {
            final ManualFocusWidget mVT;

            dji.ui.widget.ManualFocusWidget.1(ManualFocusWidget manualFocusWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlMode focusExposureSwitchWidget$ControlMode0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.internal.VerticalSlider
    public void dy(float f) {

        class dji.ui.widget.ManualFocusWidget.2 implements SetCallback {
            final ManualFocusWidget mVT;

            dji.ui.widget.ManualFocusWidget.2(ManualFocusWidget manualFocusWidget0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onDetachedFromWindow() {
        if(this.subscription != null && !this.subscription.isUnsubscribed()) {
            this.subscription.unsubscribe();
        }
        super.onDetachedFromWindow();
    }
}

