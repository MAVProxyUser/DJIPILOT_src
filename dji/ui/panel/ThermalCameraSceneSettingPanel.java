package dji.ui.panel;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.DULSeekBar.OnSeekBarChangeListener;
import dji.ui.internal.DULSeekBar;
import dji.ui.internal.Events.ThermalCameraSceneSettingPanelEvent;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ThermalCameraSceneSettingAppearances;

public class ThermalCameraSceneSettingPanel extends DULFrameLayoutWidget {
    class OnSeekbarListener implements OnSeekBarChangeListener {
        final ThermalCameraSceneSettingPanel mRW;
        private DULSeekBar mRY;

        public OnSeekbarListener(DULSeekBar dULSeekBar0) {
            this.mRY = dULSeekBar0;
        }

        @Override  // dji.ui.internal.DULSeekBar$OnSeekBarChangeListener
        public void Kkkkkkkk(int v, boolean z) {
        }

        @Override  // dji.ui.internal.DULSeekBar$OnSeekBarChangeListener
        public void Ua(int v) {
        }

        @Override  // dji.ui.internal.DULSeekBar$OnSeekBarChangeListener
        public void Ub(int v) {
            if(this.mRY == ThermalCameraSceneSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel.this)) {
                ThermalCameraSceneSettingPanel.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRY, ThermalCameraSceneSettingPanel.this.mEL, v - 20);
                return;
            }
            if(this.mRY == ThermalCameraSceneSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel.this)) {
                ThermalCameraSceneSettingPanel.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRY, ThermalCameraSceneSettingPanel.this.mEM, v - 8);
                return;
            }
            if(this.mRY == ThermalCameraSceneSettingPanel.this.mRQ) {
                ThermalCameraSceneSettingPanel.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRY, ThermalCameraSceneSettingPanel.this.mEN, v);
                return;
            }
            if(this.mRY == ThermalCameraSceneSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel.this)) {
                ThermalCameraSceneSettingPanel.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRY, ThermalCameraSceneSettingPanel.this.mEO, v);
                return;
            }
            if(this.mRY == ThermalCameraSceneSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel.this)) {
                ThermalCameraSceneSettingPanel.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRY, ThermalCameraSceneSettingPanel.this.mEP, v);
            }
        }
    }

    private static final String TAG;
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
    private DULSeekBar mRM;
    private TextView mRN;
    private DULSeekBar mRO;
    private TextView mRP;
    private DULSeekBar mRQ;
    private TextView mRR;
    private DULSeekBar mRS;
    private TextView mRT;
    private DULSeekBar mRU;
    private TextView mRV;
    private BaseWidgetAppearances msQ;

    static {
    }

    public ThermalCameraSceneSettingPanel(Context context0) {
    }

    public ThermalCameraSceneSettingPanel(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalCameraSceneSettingPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static DULSeekBar Wwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
    }

    static DULSeekBar Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
        return thermalCameraSceneSettingPanel0.mRR;
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
    }

    static DULSeekBar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
    }

    static DULSeekBar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, DJIKey dJIKey0, int v) {

        class dji.ui.panel.ThermalCameraSceneSettingPanel.2 implements SetCallback {
            final DJIKey cNT;
            final ThermalCameraSceneSettingPanel mRW;
            final DULSeekBar mRX;
            final int val$value;

            dji.ui.panel.ThermalCameraSceneSettingPanel.2(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0, DJIKey dJIKey0, int v, DULSeekBar dULSeekBar0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                DJILog.d(ThermalCameraSceneSettingPanel.ecf(), "set " + this.cNT.toString() + " value " + this.val$value + " successful", new Object[0]);
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    protected void dZM() {

        class dji.ui.panel.ThermalCameraSceneSettingPanel.3 implements Animator.AnimatorListener {
            final ThermalCameraSceneSettingPanel mRW;

            dji.ui.panel.ThermalCameraSceneSettingPanel.3(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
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
        this.animate().translationX(((float)(this.getWidth() / 2))).alpha(0.0f).setDuration(300L).setInterpolator(new FastOutSlowInInterpolator()).setListener(new Animator.AnimatorListener() {
            final ThermalCameraSceneSettingPanel mRW;

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
                this.mRW.setVisibility(4);
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
            }
        }).start();
    }

    static String ecf() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.msQ == null) {
            this.msQ = new ThermalCameraSceneSettingAppearances();
        }
        return this.msQ;
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onAttachedToWindow() {

        class dji.ui.panel.ThermalCameraSceneSettingPanel.1 implements Action1 {
            final ThermalCameraSceneSettingPanel mRW;

            dji.ui.panel.ThermalCameraSceneSettingPanel.1(ThermalCameraSceneSettingPanel thermalCameraSceneSettingPanel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCameraSceneSettingPanelEvent events$ThermalCameraSceneSettingPanelEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }
}

