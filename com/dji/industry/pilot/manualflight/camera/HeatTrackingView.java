package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.dji.industry.pilot.utils.UnitUtils;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import java.text.DecimalFormat;
import java.util.Locale;

public class HeatTrackingView extends FrameLayout {
    public static int Ar;
    private static DecimalFormat dzj;
    private String dzk;
    private float eXH;
    public static int hq;
    TextView mTempTv;

    static {
    }

    public HeatTrackingView(Context context0) {
    }

    public HeatTrackingView(Context context0, AttributeSet attributeSet0) {
    }

    public HeatTrackingView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
        this.setVisibility(0);
        int v = (int)Math.abs(f - f2);
        if((f > f2)) {
            f = f2;
        }
        int v1 = (int)Math.abs(f1 - f3);
        if((f1 > f3)) {
            f1 = f3;
        }
        this.setLeft(0);
        this.setTop(0);
        this.setX(f);
        this.setY(f1);
        int v2 = v < HeatTrackingView.hq ? HeatTrackingView.hq : v;
        int v3 = v1 < HeatTrackingView.Ar ? HeatTrackingView.Ar : v1;
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)this.getLayoutParams();
        if(frameLayout$LayoutParams0.width != v2 || frameLayout$LayoutParams0.height != v3) {
            frameLayout$LayoutParams0.width = v2;
            frameLayout$LayoutParams0.height = v3;
            frameLayout$LayoutParams0.gravity = 0x800033;
            this.setLayoutParams(frameLayout$LayoutParams0);
        }
    }

    private void atN() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("tag_on_temperature_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventTemperatureUnitChanged(Integer integer0) {
        this.atN();
        this.setTemp(this.eXH);
    }

    public void setTemp(float f) {
        this.eXH = f;
        Object[] arr_object = {HeatTrackingView.dzj.format(((double)UnitUtils.al(f))), this.dzk};
        this.mTempTv.setText(String.format(Locale.US, "%s%s", arr_object));
    }
}

