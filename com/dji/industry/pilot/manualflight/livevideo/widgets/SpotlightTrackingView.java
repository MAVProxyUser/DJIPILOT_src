package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.hwangjr.rxbus.RxBus;
import dji.common.mission.activetrack.ActiveTrackMissionEvent;
import dji.common.mission.activetrack.ActiveTrackTrackingState;

public class SpotlightTrackingView extends RelativeLayout {
    private Presenter eWD;
    private static final ActiveTrackTrackingState fge;
    private long fgf;
    private ActiveTrackTrackingState fgg;
    private RectF fgh;
    private Drawable fgi;
    private Drawable fgj;
    private Drawable fgk;
    private Rect fgl;
    private boolean isEnable;

    static {
    }

    public SpotlightTrackingView(Context context0) {
    }

    public SpotlightTrackingView(Context context0, AttributeSet attributeSet0) {
    }

    public SpotlightTrackingView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public static boolean Kkkkkkkkkkkkkkk(float f, float f1) {
    }

    public void Wwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public Rect Wwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMissionEvent activeTrackMissionEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void dispatchDraw(Canvas canvas0) {
    }

    public void ij(boolean z) {
    }

    private void initView() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        try {
            RxBus.aWN().register(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventTrackConfirmResult(Boolean boolean0) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }
}

