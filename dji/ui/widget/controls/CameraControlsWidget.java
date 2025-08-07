package dji.ui.widget.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.bus.UXSDKEventBus;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import dji.ui.internal.Events.CameraSettingMenuControlEvent;
import dji.ui.internal.Events.CloseCameraSettingPanelEvent;
import dji.ui.internal.Events.MenuButtonEnableEvent;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.utils.ViewUtils;

public class CameraControlsWidget extends DULFrameLayoutWidget implements OnCaptureClickListener {
    private FlatCameraMode flatCameraMode;
    private boolean isRecording;
    private boolean isShootingBurstPhoto;
    private boolean isShootingIntervalPhoto;
    private CameraType jgb;
    private DJIKey mFE;
    private DJIKey mQs;
    private boolean mYN;
    private BaseWidgetAppearances msQ;
    private DJIKey mxX;
    private DJIKey myG;
    private Runnable naA;
    private ImageView nal;
    private TextView nam;
    private ImageView nan;
    private PictureVideoSwitch nao;
    private CameraCaptureWidget nap;
    private PlaybackWidget naq;
    private CameraPIVWidget nar;
    ExposureSettingsMenu nas;
    private DJIKey nat;
    private DJIKey nau;
    private DJIKey nav;
    private DJIKey naw;
    private boolean nax;
    private boolean nay;
    private boolean naz;

    public CameraControlsWidget(Context context0) {
    }

    public CameraControlsWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraControlsWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void EC() {

        class dji.ui.widget.controls.CameraControlsWidget.3 implements View.OnClickListener {
            final CameraControlsWidget naB;

            dji.ui.widget.controls.CameraControlsWidget.3(CameraControlsWidget cameraControlsWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class dji.ui.widget.controls.CameraControlsWidget.4 implements View.OnClickListener {
            final CameraControlsWidget naB;

            dji.ui.widget.controls.CameraControlsWidget.4(CameraControlsWidget cameraControlsWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class dji.ui.widget.controls.CameraControlsWidget.5 implements Runnable {
            final CameraControlsWidget naB;

            dji.ui.widget.controls.CameraControlsWidget.5() {
                CameraControlsWidget.this = cameraControlsWidget0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Kkkkkkk(int v, boolean z) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(!dJIKey0.equals(this.mFE) && !dJIKey0.equals(this.nat) && !dJIKey0.equals(this.myG) && !dJIKey0.equals(this.nau) && !dJIKey0.equals(this.nav) && !dJIKey0.equals(this.naw)) {
            if(dJIKey0.equals(this.mxX)) {
                this.EC();
                return;
            }
            if(dJIKey0.equals(this.mQs)) {
                if(this.flatCameraMode == FlatCameraMode.INTERNAL_AI_SPOT_CHECKING) {
                    this.bhR();
                    return;
                }
                this.bhS();
                return;
            }
        }
        else {
            boolean z = true;
            int v = (this.isRecording) || (this.nax) || (this.isShootingIntervalPhoto) || (this.isShootingBurstPhoto) || (this.mYN) || !this.nay ? 0 : 1;
            this.naz = v ^ 1;
            this.nal.setEnabled(((boolean)v));
            float f = 1.0f;
            this.nal.setAlpha((v == 0 ? 0.5f : 1.0f));
            this.nal.setClickable(((boolean)v));
            this.nam.setAlpha((v == 0 ? 0.5f : 1.0f));
            if(this.nal.isSelected()) {
                UXSDKEventBus.getInstance().post(new CameraSettingAdvancedPanelControlEvent(false, this.getKeyIndex()));
                UXSDKEventBus.getInstance().post(new MenuButtonEnableEvent(false));
                ViewUtils.cs(this.nal);
            }
            if((this.nax) || (this.isShootingIntervalPhoto) || (this.isShootingBurstPhoto) || (this.mYN) || !this.nay) {
                z = false;
            }
            this.nan.setEnabled(z);
            this.nan.setAlpha((z ? 1.0f : 0.5f));
            this.nan.setClickable(z);
            ExposureSettingsMenu exposureSettingsMenu0 = this.nas;
            if(!z) {
                f = 0.5f;
            }
            exposureSettingsMenu0.setAlpha(f);
            if((z) && (this.nan.isSelected())) {
                UXSDKEventBus.getInstance().post(new CameraSettingExposurePanelControlEvent(false, this.getKeyIndex()));
                ViewUtils.cs(this.nan);
            }
        }
    }

    static PictureVideoSwitch Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraControlsWidget cameraControlsWidget0) {
        return cameraControlsWidget0.nao;
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraControlsWidget cameraControlsWidget0) {
    }

    static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraControlsWidget cameraControlsWidget0) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraControlsWidget cameraControlsWidget0) {
        return cameraControlsWidget0.nan;
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraControlsWidget cameraControlsWidget0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(object0 == null) {
            return;
        }
        if(dJIKey0.equals(this.mFE)) {
            this.isRecording = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.nat)) {
            this.nax = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.myG)) {
            this.isShootingIntervalPhoto = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.nau)) {
            this.isShootingBurstPhoto = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.nav)) {
            this.mYN = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.naw)) {
            this.nay = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.mxX)) {
            this.jgb = (CameraType)object0;
            return;
        }
        if(dJIKey0.equals(this.mQs)) {
            this.flatCameraMode = (FlatCameraMode)object0;
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private boolean atf() {
    }

    public void bcY() {
    }

    public void bcZ() {
    }

    private boolean bdF() {
    }

    public void bda() {
        this.nao.setForceDisable(false);
        this.nap.setForceDisable(false);
    }

    private void bhR() {
        this.nal.setEnabled(false);
        this.nal.setAlpha(0.5f);
        this.nam.setAlpha(0.5f);
        this.nan.setEnabled(false);
        this.nan.setAlpha(0.5f);
        this.nas.setAlpha(0.5f);
        this.bcZ();
        this.naq.setEnabled(false);
        this.naq.setAlpha(0.5f);
    }

    private void bhS() {
    }

    @Override  // dji.ui.widget.controls.CameraCaptureWidget$OnCaptureClickListener
    public void edw() {

        class dji.ui.widget.controls.CameraControlsWidget.6 implements Action1 {
            final CameraControlsWidget naB;

            dji.ui.widget.controls.CameraControlsWidget.6(CameraControlsWidget cameraControlsWidget0) {
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private boolean edx() {
    }

    private boolean edy() {
    }

    public int getKeyIndex() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean isThermalCamera() {
        if(this.isInEditMode()) {
            return false;
        }
        CameraKey cameraKey0 = CameraKey.createLensKey("isThermalLens", this.getKeyIndex(), CommonUtil.getCurrentLensIndex(this.getKeyIndex()));
        if(KeyManager.getInstance() != null) {
            Object object0 = KeyManager.getInstance().getValue(cameraKey0);
            return object0 != null && (((Boolean)object0).booleanValue());
        }
        return false;
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onAttachedToWindow() {

        class dji.ui.widget.controls.CameraControlsWidget.1 implements Action1 {
            final CameraControlsWidget naB;

            dji.ui.widget.controls.CameraControlsWidget.1(CameraControlsWidget cameraControlsWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CloseCameraSettingPanelEvent events$CloseCameraSettingPanelEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((CloseCameraSettingPanelEvent)object0));
            }
        }


        class dji.ui.widget.controls.CameraControlsWidget.2 implements Action1 {
            final CameraControlsWidget naB;

            dji.ui.widget.controls.CameraControlsWidget.2(CameraControlsWidget cameraControlsWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingMenuControlEvent events$CameraSettingMenuControlEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public void setCameraCaptureInjectObservable(Observable observable0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void setKeyIndex(int v) {
    }

    public void setPanoramaCaptureListener(PanoramaCaptureListener cameraCaptureWidget$PanoramaCaptureListener0) {
    }
}

