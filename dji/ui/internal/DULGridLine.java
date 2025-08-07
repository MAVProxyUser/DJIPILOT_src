package dji.ui.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.base.OldFrameLayoutWidget;
import dji.ui.utils.UILibSharedPreferences;

public class DULGridLine extends OldFrameLayoutWidget implements Action1 {
    private DisplayMode ftU;
    private CameraMode jFg;
    private static final int muF;
    private static final int muG;
    private boolean muH;
    private CameraKey muI;
    private CameraKey muJ;
    private CameraKey muK;
    private PIPPosition muL;
    private Paint paint;
    private CompositeSubscription subscription;
    private int type;

    public DULGridLine(Context context0) {
    }

    public DULGridLine(Context context0, AttributeSet attributeSet0) {
    }

    public DULGridLine(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GridLineEvent events$GridLineEvent0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((GridLineEvent)object0));
    }

    public void dYr() {
        this.setType(0);
        UILibSharedPreferences.Illlll(this.getContext(), 0);
    }

    @Override  // dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {

        class dji.ui.internal.DULGridLine.1 implements Action1 {
            final DULGridLine muM;

            dji.ui.internal.DULGridLine.1(DULGridLine dULGridLine0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraResetEvent events$CameraResetEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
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

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    public void setShown(boolean z) {
    }

    public void setType(int v) {
    }
}

