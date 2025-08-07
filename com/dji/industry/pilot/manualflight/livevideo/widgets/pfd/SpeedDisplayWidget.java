package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.FlightWindWarning;
import dji.common.flightcontroller.WindDirection;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;

public class SpeedDisplayWidget extends AttributeDisplayWidget implements KeyView {
    private final DJIKey dUS;
    private final DJIKey dyR;
    private FlightWindWarning eTs;
    private final DJIKey foU;
    private final DJIKey foV;
    private float foW;
    private float foX;
    private WindDirection foY;
    private boolean foZ;
    private final Animation mAnimation;
    SpeedDashBoard mSpeedDashBoard;
    TextView mTvWsValue;

    public SpeedDisplayWidget(Context context0) {
    }

    public SpeedDisplayWidget(Context context0, AttributeSet attributeSet0) {
    }

    public SpeedDisplayWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.foU = FlightControllerKey.create("WindSpeed");
        this.foV = FlightControllerKey.create("WindDirection");
        this.dUS = FlightControllerKey.create("FlightWindWarning");
        this.dyR = FlightControllerKey.create("AttitudeYaw");
        this.mAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.mAnimation.setRepeatMode(2);
        this.mAnimation.setRepeatCount(-1);
        AccelerateInterpolator accelerateInterpolator0 = new AccelerateInterpolator();
        this.mAnimation.setInterpolator(accelerateInterpolator0);
        this.mAnimation.setDuration(1000L);
        com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.SpeedDisplayWidget.1 speedDisplayWidget$10 = new Animation.AnimationListener() {
            final SpeedDisplayWidget fpa;

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationRepeat(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationStart(Animation animation0) {
            }
        };
        this.mAnimation.setAnimationListener(speedDisplayWidget$10);
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WindDirection windDirection0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeedDisplayWidget speedDisplayWidget0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget
    protected void bji() {
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.foV);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.foU);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dUS);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dyR);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget
    protected void bjj() {
    }

    private void bjo() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget
    protected ScrollableAttributeDashBoard getDashBoard() {
    }

    private int getWindDegree() {
        switch(com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.SpeedDisplayWidget.2.fpb[this.foY.ordinal()]) {
            case 1: {
                return 90;
            }
            case 2: {
                return 270;
            }
            case 4: {
                return 180;
            }
            case 5: {
                return 45;
            }
            case 6: {
                return 315;
            }
            case 7: {
                return 0x87;
            }
            case 8: {
                return 0xE1;
            }
            default: {
                return 0;
            }
        }
    }

    private String getWindDirectionText() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget, com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget, com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.SpeedDisplayWidget.2 {
        static final int[] fpb;

        static {
        }
    }

}

