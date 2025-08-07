package dji.ui.widget.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.base.DULButtonWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.PIVWidgetAppearances;
import dji.ui.utils.DULCameraActionSound;

public class CameraPIVWidget extends DULButtonWidget {
    private boolean isRecording;
    private DJIKey mFE;
    private DULCameraActionSound mZi;
    private DJIKey mZz;
    private PIVWidgetAppearances naC;
    private DJIKey nat;
    private boolean nax;

    public CameraPIVWidget(Context context0) {
    }

    public CameraPIVWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public CameraPIVWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static DULCameraActionSound Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPIVWidget cameraPIVWidget0) {
        return cameraPIVWidget0.mZi;
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        DJILog.d(("transformValue " + dJIKey0.toString() + " " + object0), new Object[0]);
        if(dJIKey0.equals(this.mFE)) {
            this.isRecording = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.nat)) {
            this.nax = ((Boolean)object0).booleanValue();
            if((this.nax) && this.getVisibility() == 0) {
                this.edz();
            }
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void edz() {

        class dji.ui.widget.controls.CameraPIVWidget.1 implements Action1 {
            final CameraPIVWidget naD;

            dji.ui.widget.controls.CameraPIVWidget.1() {
                CameraPIVWidget.this = cameraPIVWidget0;
                super();
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Boolean)object0));
            }
        }

    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {

        class dji.ui.widget.controls.CameraPIVWidget.2 implements Action1 {
            final CameraPIVWidget naD;

            dji.ui.widget.controls.CameraPIVWidget.2() {
                CameraPIVWidget.this = cameraPIVWidget0;
                super();
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.widget.controls.CameraPIVWidget.3 implements Action1 {
            final CameraPIVWidget naD;

            dji.ui.widget.controls.CameraPIVWidget.3(CameraPIVWidget cameraPIVWidget0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void call(Throwable throwable0) {
            }
        }

    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.msE.setEnabled(z);
        this.msE.setAlpha((z ? 1.0f : 0.5f));
    }
}

