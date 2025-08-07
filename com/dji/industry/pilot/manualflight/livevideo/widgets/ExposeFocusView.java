package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.view.OffsetVSeekBar;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.keysdk.DJIKey;
import dji.publics.widget.DJIVSeekBar.OnVSBChangeListener;
import dji.publics.widget.DJIVSeekBar;
import io.reactivex.disposables.CompositeDisposable;

public class ExposeFocusView extends DividerRelativeLayout implements KeyView {
    class UIHandler extends Handler {
        final ExposeFocusView fdD;

        private UIHandler(ExposeFocusView exposeFocusView0) {
        }

        UIHandler(ExposeFocusView exposeFocusView0, com.dji.industry.pilot.manualflight.livevideo.widgets.ExposeFocusView.1 exposeFocusView$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private int LC;
    private KeyPresenter dtQ;
    private CameraIndex duJ;
    private float ead;
    private DJIKey faI;
    private DJIKey faL;
    private ExposureMode faY;
    private ExposureCompensation faZ;
    private DJIKey fcF;
    private DJIKey fdA;
    private float fdB;
    private float fdC;
    private static final int fdv;
    private static final int fdw;
    private UIHandler fdx;
    private ExposureCompensation[] fdy;
    private boolean fdz;
    private CompositeDisposable mCompositeDisposable;
    ImageView mExposeFocusIv;
    OffsetVSeekBar mExposeVSeekBar;
    private Unbinder mUnbinder;
    private View mView;

    public ExposeFocusView(Context context0) {
    }

    public ExposeFocusView(Context context0, AttributeSet attributeSet0) {
    }

    public ExposeFocusView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.duJ = CameraIndex.CAMERA_1;
        this.LC = 9;
        this.init();
    }

    public ExposeFocusView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
        if(this.getVisibility() == 0) {
            switch(motionEvent0.getAction()) {
                case 0: {
                    this.ead = motionEvent0.getX();
                    this.fdB = motionEvent0.getY();
                    this.fdC = (float)(this.mExposeVSeekBar.getHeight() * (18 - this.LC) / 18);
                    motionEvent0.setLocation(((float)(this.mExposeVSeekBar.getWidth() / 2)), this.fdC);
                    this.mExposeVSeekBar.onTouchEvent(motionEvent0);
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    return;
                }
            }
            if((motionEvent0.getX() < ((float)this.mExposeVSeekBar.getWidth()))) {
                return;
            }
            float f = motionEvent0.getY() - this.fdB + this.fdC;
            motionEvent0.setLocation(((float)(this.mExposeVSeekBar.getWidth() / 2)), f);
            this.mExposeVSeekBar.onTouchEvent(motionEvent0);
            this.bgP();
            return;
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposeFocusView exposeFocusView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposeFocusView exposeFocusView0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation settingsDefinitions$ExposureCompensation0) {
        if(this.fdy != null && settingsDefinitions$ExposureCompensation0 != null) {
            for(int v = 0; true; ++v) {
                ExposureCompensation[] arr_settingsDefinitions$ExposureCompensation = this.fdy;
                if(v >= arr_settingsDefinitions$ExposureCompensation.length) {
                    return 0;
                }
                if(settingsDefinitions$ExposureCompensation0.value() == arr_settingsDefinitions$ExposureCompensation[v].value()) {
                    return v;
                }
            }
        }
        return 0;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposeFocusView exposeFocusView0, int v) {
    }

    static UIHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposeFocusView exposeFocusView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, LensIndex lensIndex0) {
    }

    private void bgN() {
    }

    private void bgO() {
        ExposureCompensation[] arr_settingsDefinitions$ExposureCompensation = this.fdy;
        if(arr_settingsDefinitions$ExposureCompensation != null && arr_settingsDefinitions$ExposureCompensation.length > 0) {
            this.mExposeVSeekBar.setMax(arr_settingsDefinitions$ExposureCompensation.length - 1);
        }
    }

    private void bgP() {
        this.mExposeVSeekBar.setProgressDrawable(this.getResources().getDrawable(0x7F08024D));  // drawable:expose_seekbar_active_bg
        this.invalidate();
    }

    private void bgQ() {
        this.mExposeVSeekBar.setProgressDrawable(this.getResources().getDrawable(0x7F060354));  // color:transparent
        this.invalidate();
    }

    private void init() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.ExposeFocusView.1 implements OnVSBChangeListener {
            final ExposeFocusView fdD;

            com.dji.industry.pilot.manualflight.livevideo.widgets.ExposeFocusView.1(ExposeFocusView exposeFocusView0) {
            }

            @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
            }

            @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
            }

            @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0, int v, boolean z) {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void qQ(int v) {
    }

    public void setExposeFocusRes(Drawable drawable0) {
    }

    public void setSeekBarVisible(boolean z) {
    }

    public void setViewVisible(boolean z) {
        int v = 0;
        if(z) {
            this.fdx.removeMessages(0);
            this.fdx.sendEmptyMessageDelayed(0, 3000L);
        }
        if(!z) {
            v = 8;
        }
        this.setVisibility(v);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

