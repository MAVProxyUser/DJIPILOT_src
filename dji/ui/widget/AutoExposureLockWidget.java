package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.AELockWidgetAppearances;

public class AutoExposureLockWidget extends DULFrameLayoutWidget implements View.OnClickListener {
    private static final String TAG;
    private boolean gmA;
    private ImageView mTM;
    private AELockWidgetAppearances mTN;
    private DJIKey mTO;

    public AutoExposureLockWidget(Context context0) {
    }

    public AutoExposureLockWidget(Context context0, AttributeSet attributeSet0) {
    }

    public AutoExposureLockWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mTO)) {
            this.gmA = ((Boolean)object0).booleanValue();
        }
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

    public void onAELockActionResult(DJIError dJIError0) {
    }

    public void onAELockChange(boolean z) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    public void performAELockAction(boolean z) {
        if(KeyManager.getInstance() == null) {
            return;
        }
        KeyManager.getInstance().setValue(this.mTO, Boolean.valueOf(z), new SetCallback() {
            final AutoExposureLockWidget mTP;

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        });
    }
}

