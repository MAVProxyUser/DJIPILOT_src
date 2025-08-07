package dji.ui.widget.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import dji.common.bus.UXSDKEventBus;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.R.id;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.DULSwitchButton.OnCheckedChangeListener;
import dji.ui.internal.DULSwitchButton;
import dji.ui.internal.Events.CameraShootOrRecordStopEvent;
import dji.ui.internal.Events.DualCameraSyncModeEvent;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.PictureVideoSwitchAppearances;

public class PictureVideoSwitch extends DULFrameLayoutWidget implements View.OnClickListener, OnCheckedChangeListener {
    private static final String TAG;
    private boolean isRecording;
    private boolean isShootingBurstPhoto;
    private boolean isShootingIntervalPhoto;
    private DJIKey mAU;
    private DJIKey mFE;
    private boolean mYL;
    private boolean mYN;
    private ControlGimbalBehavior mYQ;
    private DJIKey mZA;
    private DJIKey mZN;
    private boolean mZV;
    private boolean mZW;
    private DJIKey mZm;
    private DJIKey myG;
    private DJIKey myH;
    private CameraMode naG;
    private DULSwitchButton naH;
    private ImageView naI;
    private ImageView naJ;
    private boolean naK;
    private Subscription naL;
    private PictureVideoSwitchAppearances naM;
    private DJIKey nat;
    private DJIKey nau;
    private DJIKey nav;
    private DJIKey naw;
    private boolean nax;
    private boolean nay;
    private ShootPhotoMode shootPhotoMode;

    public PictureVideoSwitch(Context context0) {
    }

    public PictureVideoSwitch(Context context0, AttributeSet attributeSet0) {
    }

    public PictureVideoSwitch(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static DULSwitchButton Wwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
        return pictureVideoSwitch0.naH;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
        pictureVideoSwitch0.edE();
    }

    static ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
    }

    static CameraMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
        pictureVideoSwitch0.edA();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureVideoSwitch pictureVideoSwitch0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void bhf() {

        class dji.ui.widget.controls.PictureVideoSwitch.3 implements Func1 {
            final PictureVideoSwitch naN;

            dji.ui.widget.controls.PictureVideoSwitch.3() {
                PictureVideoSwitch.this = pictureVideoSwitch0;
                super();
            }

            public Boolean ai(Throwable throwable0) {
                return Boolean.valueOf(false);
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    private void edA() {
        if(this.naG == CameraMode.SHOOT_PHOTO) {
            this.edB();
            return;
        }
        if(this.naG == CameraMode.RECORD_VIDEO) {
            this.bhf();
        }
    }

    private void edB() {

        class dji.ui.widget.controls.PictureVideoSwitch.4 implements Func1 {
            final PictureVideoSwitch naN;

            dji.ui.widget.controls.PictureVideoSwitch.4() {
                PictureVideoSwitch.this = pictureVideoSwitch0;
                super();
            }

            public Boolean ai(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    private void edC() {
    }

    public boolean edD() {
    }

    private void edE() {

        class dji.ui.widget.controls.PictureVideoSwitch.5 implements Func1 {
            final PictureVideoSwitch naN;

            dji.ui.widget.controls.PictureVideoSwitch.5(PictureVideoSwitch pictureVideoSwitch0) {
            }

            public Boolean ai(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    private void edF() {
        CameraMode settingsDefinitions$CameraMode0 = (CameraMode)KeyManager.getInstance().getValue(this.mAU);
        this.naH.setChecked(settingsDefinitions$CameraMode0 != CameraMode.SHOOT_PHOTO);
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.naH = (DULSwitchButton)this.findViewById(id.switch_button);
        this.naJ = (ImageView)this.findViewById(id.imageview_picture_icon);
        this.naI = (ImageView)this.findViewById(id.imageview_video_icon);
        this.naI.setAlpha(0.5f);
        this.naJ.setAlpha(0.5f);
        this.naH.setOnCheckedListener(this);
        this.setOnClickListener(this);
        if(this.isInEditMode()) {
            return;
        }
        CompositeSubscription compositeSubscription0 = this.subscription;
        Scheduler scheduler0 = AndroidSchedulers.mainThread();
        dji.ui.widget.controls.PictureVideoSwitch.1 pictureVideoSwitch$10 = new Action1() {
            final PictureVideoSwitch naN;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DualCameraSyncModeEvent events$DualCameraSyncModeEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        };
        compositeSubscription0.add(UXSDKEventBus.getInstance().register(DualCameraSyncModeEvent.class).observeOn(scheduler0).subscribe(pictureVideoSwitch$10));
        this.edC();
    }

    private boolean isNeedSyncCameraMode() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    public void setForceDisable(boolean z) {
        this.mZW = z;
        this.edC();
    }

    private void wR(boolean z) {

        class dji.ui.widget.controls.PictureVideoSwitch.2 implements Action1 {
            final PictureVideoSwitch naN;
            final boolean naO;

            dji.ui.widget.controls.PictureVideoSwitch.2(PictureVideoSwitch pictureVideoSwitch0, boolean z) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraShootOrRecordStopEvent events$CameraShootOrRecordStopEvent0) {
                if(events$CameraShootOrRecordStopEvent0.getIndex() == this.naN.keyIndex && (this.naN.edD())) {
                    this.naN.wU(this.naO);
                }
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((CameraShootOrRecordStopEvent)object0));
            }
        }

    }

    private void wS(boolean z) {
        this.naH.setEnabled(true);
        if(z) {
            if(this.naH.isChecked()) {
                this.naH.setChecked(false);
            }
            this.naI.setAlpha(0.5f);
            this.naJ.setAlpha(1.0f);
            return;
        }
        if(!this.naH.isChecked()) {
            this.naH.setChecked(true);
        }
        this.naI.setAlpha(1.0f);
        this.naJ.setAlpha(0.5f);
    }

    public void wT(boolean z) {
    }

    public void wU(boolean z) {

        class dji.ui.widget.controls.PictureVideoSwitch.6 implements Action1 {
            final PictureVideoSwitch naN;

            dji.ui.widget.controls.PictureVideoSwitch.6(PictureVideoSwitch pictureVideoSwitch0) {
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Boolean)object0));
            }
        }


        class dji.ui.widget.controls.PictureVideoSwitch.7 implements Action1 {
            final boolean dRl;
            final PictureVideoSwitch naN;
            final CameraMode nae;

            dji.ui.widget.controls.PictureVideoSwitch.7(PictureVideoSwitch pictureVideoSwitch0, CameraMode settingsDefinitions$CameraMode0, boolean z) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void call(Throwable throwable0) {
            }
        }

    }

    @Override  // dji.ui.internal.DULSwitchButton$OnCheckedChangeListener
    public void wh(boolean z) {
    }
}

