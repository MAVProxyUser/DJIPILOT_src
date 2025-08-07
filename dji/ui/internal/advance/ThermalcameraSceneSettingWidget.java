package dji.ui.internal.advance;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.adapter.RecyclerAdapter.OnSeekBarChangeListener;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.DULSeekBar;
import dji.ui.internal.Events.ThermalCameraSceneSettingWidgetEvent;
import dji.ui.model.ListItem.ItemProperty;

public class ThermalcameraSceneSettingWidget extends ListViewWidget implements OnSeekBarChangeListener {
    private static final ItemProperty[] mBJ;
    private static final int mCF;
    private static final int mCG;
    private static final int mCH;
    protected DJIKey mEL;
    protected DJIKey mEM;
    protected DJIKey mEN;
    protected DJIKey mEO;
    protected DJIKey mEP;
    protected Integer mEQ;
    protected Integer mER;
    protected Integer mES;
    protected Integer mET;
    protected Integer mEU;
    protected DJIKey mEv;
    protected ThermalScene mEw;
    protected CompositeSubscription subscription;

    static {
    }

    public ThermalcameraSceneSettingWidget(Context context0) {
        super(context0, null, 0);
        this.subscription = new CompositeSubscription();
    }

    public ThermalcameraSceneSettingWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalcameraSceneSettingWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.subscription = new CompositeSubscription();
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, int v) {

        class dji.ui.internal.advance.ThermalcameraSceneSettingWidget.4 implements SetCallback {
            final DJIKey cNT;
            final ThermalcameraSceneSettingWidget mEV;

            dji.ui.internal.advance.ThermalcameraSceneSettingWidget.4(ThermalcameraSceneSettingWidget thermalcameraSceneSettingWidget0, DJIKey dJIKey0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.e("DULFrameLayout", "setIsothermValueToCamera failed " + dJIError0.getDescription(), new Object[0]);
                this.mEV.Wwwwwwwwwwwwwwwwwwwwwwwww(this.cNT);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, int v1) {
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, int v1) {
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, int v1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dULSeekBar0, v, v1);
        this.mtv.setInterceptTouchEvent(false);
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, boolean z, int v1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dULSeekBar0, v, v1);
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    protected void bBJ() {
    }

    protected void dZM() {

        class dji.ui.internal.advance.ThermalcameraSceneSettingWidget.2 implements Animator.AnimatorListener {
            final ThermalcameraSceneSettingWidget mEV;

            dji.ui.internal.advance.ThermalcameraSceneSettingWidget.2() {
                ThermalcameraSceneSettingWidget.this = thermalcameraSceneSettingWidget0;
                super();
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    protected void dZN() {

        class dji.ui.internal.advance.ThermalcameraSceneSettingWidget.3 implements Animator.AnimatorListener {
            final ThermalcameraSceneSettingWidget mEV;

            dji.ui.internal.advance.ThermalcameraSceneSettingWidget.3() {
                ThermalcameraSceneSettingWidget.this = thermalcameraSceneSettingWidget0;
                super();
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    private void dw(int v, int v1) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onAttachedToWindow() {

        class dji.ui.internal.advance.ThermalcameraSceneSettingWidget.1 implements Action1 {
            final ThermalcameraSceneSettingWidget mEV;

            dji.ui.internal.advance.ThermalcameraSceneSettingWidget.1(ThermalcameraSceneSettingWidget thermalcameraSceneSettingWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingWidgetEvent events$ThermalCameraSceneSettingWidgetEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void onDetachedFromWindow() {
        if(this.subscription != null && !this.subscription.isUnsubscribed()) {
            this.subscription.unsubscribe();
        }
        super.onDetachedFromWindow();
    }
}

