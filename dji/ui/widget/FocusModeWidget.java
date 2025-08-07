package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import dji.common.bus.UXSDKEventBus;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.Events.FocusModeSetEvent;
import dji.ui.model.base.BaseWidgetAppearances;

public class FocusModeWidget extends DULFrameLayoutWidget implements View.OnClickListener {
    private static final String TAG;
    private FocusMode focusMode;
    private ImageButton mVs;
    private TextView mVt;
    private TextView mVu;
    private TextView mVv;
    private DJIKey mVw;
    private BaseWidgetAppearances msQ;

    public FocusModeWidget(Context context0) {
        this(context0, null, 0);
    }

    public FocusModeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FocusModeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mVw)) {
            this.focusMode = (FocusMode)object0;
            UXSDKEventBus.getInstance().post(new FocusModeSetEvent(this.focusMode));
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void ecI() {
    }

    private void ecJ() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        this.focusMode = this.focusMode != FocusMode.AUTO && this.focusMode != FocusMode.AFC ? FocusMode.AUTO : FocusMode.MANUAL;
        this.performFocusModeAction(this.focusMode);
    }

    public void onFocusModeActionResult(DJIError dJIError0) {
    }

    public void onFocusModeChange(FocusMode settingsDefinitions$FocusMode0) {
    }

    public void performFocusModeAction(FocusMode settingsDefinitions$FocusMode0) {

        class dji.ui.widget.FocusModeWidget.1 implements SetCallback {
            final FocusModeWidget mVx;

            dji.ui.widget.FocusModeWidget.1(FocusModeWidget focusModeWidget0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }
}

