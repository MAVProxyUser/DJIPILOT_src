package com.dji.industry.pilot.manualflight.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.R.id;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager.PilotVoiceNotifyType;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager;
import com.hwangjr.rxbus.RxBus;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

public final class CameraUserGuideView extends ConstraintLayout {
    public interface OnUserGuideListener {
        void bcD();

        void onDismiss();

        void onFinish();

        boolean qG(int arg1);
    }

    private HashMap dwb;
    private OnUserGuideListener eXm;
    private int eXn;
    private long lastTime;

    public CameraUserGuideView(Context context0) {
        this(context0, null);
    }

    public CameraUserGuideView(Context context0, AttributeSet attributeSet0) {
    }

    public CameraUserGuideView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUserGuideView cameraUserGuideView0) {
        cameraUserGuideView0.bcF();
    }

    public static final OnUserGuideListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUserGuideView cameraUserGuideView0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraUserGuideView cameraUserGuideView0, OnUserGuideListener cameraUserGuideView$OnUserGuideListener0) {
    }

    public void asT() {
        HashMap hashMap0 = this.dwb;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    private final void bcF() {
    }

    private final void bcG() {
    }

    private final void bcH() {
    }

    private final void bcI() {
        if(this.eXn != 3) {
            return;
        }
        TextView textView0 = (TextView)this.nc(id.tvSingleClick);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(textView0, "tvSingleClick");
        textView0.setVisibility(0);
        TextView textView1 = (TextView)this.nc(id.tvZoomSwitch);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(textView1, "tvZoomSwitch");
        textView1.setVisibility(8);
        View view0 = this.nc(id.viewSectorCenter);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(view0, "viewSectorCenter");
        view0.setClickable(false);
        this.eXn = 4;
        PilotVoiceNotifyManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType.CAMERA_USER_GUIDE_SINGLE_CLICK);
    }

    private final void bcJ() {
    }

    private final void initView() {
    }

    public View nc(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
        this.eXm = (OnUserGuideListener)0;
        this.eXn = 0;
    }

    public final void onDoubleClickCameraFocusEvent(SimpleEvent simpleEvent0) {
    }

    public final void onEventUpdateLiveVideoPanel(SimpleEvent simpleEvent0) {
    }

    public final void onSetZoomMultiEvent(SimpleEvent simpleEvent0) {
    }

    public final void onSingleClickEvent(SimpleEvent simpleEvent0) {
    }

    public final void setOnUserGuideListener(OnUserGuideListener cameraUserGuideView$OnUserGuideListener0) {
    }
}

