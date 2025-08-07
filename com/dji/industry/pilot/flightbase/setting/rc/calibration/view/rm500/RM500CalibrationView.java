package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.dji.industry.pandora.uikit.dialog.AlertDialog.DialogAction;
import com.dji.industry.pandora.uikit.dialog.AlertDialog;
import dji.common.remotecontroller.CalibrationState;
import dji.internal.logics.calibration.CalibrationCallback;
import dji.internal.logics.calibration.RemoteControllerCalibrationInfo;
import dji.log.DJILog;
import java.util.ArrayList;

public class RM500CalibrationView extends LinearLayout implements View.OnClickListener, OnCalibrationListener, CalibrationCallback {
    private final String TAG;
    private View.OnClickListener elB;
    protected Button emK;
    protected ArrayList emL;
    protected StickCalibrationView emM;
    protected WheelCalibrationView emN;
    private CalibrationState emO;
    protected Button mInteractionBtn;
    protected CalibrationRadioButton mRgStick;
    protected CalibrationRadioButton mRgWheel;
    protected CalibrationViewPager mViewPager;

    public RM500CalibrationView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.TAG = this.getClass().getSimpleName();
        this.emO = CalibrationState.OTHER;
        this.elB = new View.OnClickListener() {
            final RM500CalibrationView emP;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        };
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    static CalibrationState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RM500CalibrationView rM500CalibrationView0) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerCalibrationInfo remoteControllerCalibrationInfo0) {
    }

    private void aKC() {
    }

    private void init() {

        class com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.RM500CalibrationView.1 extends PagerAdapter {
            final RM500CalibrationView emP;

            com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.RM500CalibrationView.1(RM500CalibrationView rM500CalibrationView0) {
            }

            @Override  // androidx.viewpager.widget.PagerAdapter
            public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
                viewGroup0.addView(((View)this.emP.emL.get(v)));
                return this.emP.emL.get(v);
            }

            @Override  // androidx.viewpager.widget.PagerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
                viewGroup0.removeView(((View)this.emP.emL.get(v)));
            }

            @Override  // androidx.viewpager.widget.PagerAdapter
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
                return view0 == object0;
            }

            @Override  // androidx.viewpager.widget.PagerAdapter
            public int getCount() {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.RM500CalibrationView.2 implements OnPageChangeListener {
            final RM500CalibrationView emP;

            com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.RM500CalibrationView.2(RM500CalibrationView rM500CalibrationView0) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrollStateChanged(int v) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrolled(int v, float f, int v1) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageSelected(int v) {
            }
        }

    }

    public static void lambda$Q1mRWjR3T_PbseKht-vY4QX7n1k(RM500CalibrationView rM500CalibrationView0, AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.OnCalibrationListener
    public void pl(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.OnCalibrationListener
    public void pm(int v) {
        DJILog.e("Calibration", "partType = " + v + " Canceled", new Object[0]);
        if(v == 1) {
            this.mRgStick.setCalirationComplete(false);
            return;
        }
        if(v == 2) {
            this.mRgWheel.setCalirationComplete(false);
        }
    }

    private void reset() {
    }

    public void setOuterInteractionBtn(Button button0) {
    }
}

