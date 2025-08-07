package com.dji.industry.pilot.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton.OnCheckedChangeListener;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class GD610StreamSwitcherView extends RelativeLayout implements OnCheckedChangeListener, KeyView {
    private int ddP;
    private KeyPresenter dtQ;
    private DJIKey dvq;
    private CameraType dwG;
    private int eUa;
    private DJIKey eXJ;
    private DJIKey eXU;
    private FlatCameraMode eYu;
    private DJIKey faO;
    private CameraVideoStreamSource faX;
    private DJIKey fdh;
    private DJIKey fdi;
    private float fuy;
    private static final int gHF;
    private DJIKey gHG;
    private static final float[] gHH;
    private boolean gHI;
    private boolean gHJ;
    private float gHK;
    private float gHL;
    private String gHM;
    private int gHN;
    private int gHO;
    private CameraVideoStreamSource gHP;
    private CompositeDisposable mCompositeDisposable;
    CheckableImageButton mIrVisibleSwitcher;
    TextView mMultiView;
    CheckableImageButton mZoomWideSwitcher;

    static {
    }

    public GD610StreamSwitcherView(Context context0) {
    }

    public GD610StreamSwitcherView(Context context0, AttributeSet attributeSet0) {
    }

    public GD610StreamSwitcherView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckableImageButton checkableImageButton0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckableImageButton checkableImageButton0, CameraVideoStreamSource cameraVideoStreamSource0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckableImageButton checkableImageButton0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckableImageButton checkableImageButton0, Throwable throwable0) throws Exception {
        checkableImageButton0.setOnCheckedChangeListener(null);
        checkableImageButton0.setChecked(((boolean)(checkableImageButton0.isChecked() ^ 1)));
        checkableImageButton0.setOnCheckedChangeListener(new -..Lambda.EBckcUJEwTakm74Cjixida3UTjY(this));
        this.gHJ = false;
        this.mIrVisibleSwitcher.setEnabled(true);
        this.mZoomWideSwitcher.setEnabled(true);
    }

    private void aEz() {
        if(CommonUtil.isGD610DualCamera(this.dwG)) {
            this.setVisibility(0);
            this.mIrVisibleSwitcher.setVisibility(8);
            return;
        }
        if(CommonUtil.isGD610TripleCamera(this.dwG)) {
            this.setVisibility(0);
            this.mIrVisibleSwitcher.setVisibility(0);
            return;
        }
        this.setVisibility(8);
    }

    private void aLl() {
    }

    private void asD() {
    }

    private void bK(View view0) {
    }

    private void bPs() {
        int v;
        if(this.faX == CameraVideoStreamSource.ZOOM) {
            v = this.gHN;
        }
        else if(this.faX == CameraVideoStreamSource.WIDE) {
            v = this.gHO;
        }
        else {
            v = this.faX == CameraVideoStreamSource.INFRARED_THERMAL ? this.eUa : -1;
        }
        new SimpleEvent("tag_update_live_video_panel", ((int)GD610StreamSwitcherView.gHF), v).send();
    }

    private void bPt() {
    }

    public int getComponentIndex() {
        return this.ddP;
    }

    public static int getViewCode() {
    }

    private void init() {
    }

    private void initListener() {
    }

    public static void lambda$GV3RUMG-XG0_1qPTF7AK39_yos8(GD610StreamSwitcherView gD610StreamSwitcherView0, View view0) {
    }

    public static void lambda$HHO1qn4gSJGESSFTWyl6uAGyar8(GD610StreamSwitcherView gD610StreamSwitcherView0, CheckableImageButton checkableImageButton0, Throwable throwable0) {
        gD610StreamSwitcherView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(checkableImageButton0, throwable0);
    }

    public static void lambda$IdNxE3dxpSe6ZLBSYJQmcLloLzY(GD610StreamSwitcherView gD610StreamSwitcherView0, CheckableImageButton checkableImageButton0, Boolean boolean0) {
    }

    public static void lambda$dAzzp5HPwagd5KHHTL2h604Hf_Q(GD610StreamSwitcherView gD610StreamSwitcherView0, CheckableImageButton checkableImageButton0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CheckableImageButton$OnCheckedChangeListener
    public void onCheckedChanged(CheckableImageButton checkableImageButton0, boolean z, boolean z1) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        KeyPresenter keyPresenter0 = this.dtQ;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(tags = {@Tag}, thread = EventThread.MAIN_THREAD)
    public void onEventProfessionalButton(Event professionalRC$Event0) {
        switch(com.dji.industry.pilot.view.GD610StreamSwitcherView.1.ctD[professionalRC$Event0.getFunctionID().ordinal()]) {
            case 1: {
                this.mZoomWideSwitcher.performClick();
                return;
            }
            case 2: {
                this.mIrVisibleSwitcher.performClick();
                return;
            }
            default: {
                return;
            }
        }
    }

    @Subscribe(tags = {@Tag("tag_set_zoom_multi")}, thread = EventThread.MAIN_THREAD)
    public void onSetZoomMultiEvent(SimpleEvent simpleEvent0) {
        this.fuy = (float)(((Float)simpleEvent0.getValue()));
        if(this.faX == CameraVideoStreamSource.ZOOM) {
            this.aLl();
        }
    }

    public void setComponentIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateView() {
        this.mIrVisibleSwitcher.setOnCheckedChangeListener(null);
        this.mZoomWideSwitcher.setOnCheckedChangeListener(null);
        this.aLl();
        this.mIrVisibleSwitcher.setOnCheckedChangeListener(new -..Lambda.EBckcUJEwTakm74Cjixida3UTjY(this));
        this.mZoomWideSwitcher.setOnCheckedChangeListener(new -..Lambda.EBckcUJEwTakm74Cjixida3UTjY(this));
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.view.GD610StreamSwitcherView.1 {
        static final int[] ctD;

        static {
        }
    }

}

