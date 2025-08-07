package dji.ui.widget.controls;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.PhotoAEBCount;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.camera.SettingsDefinitions.SuperResolutionStatus;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SuperResolutionState;
import dji.common.error.DJIError;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.remotecontroller.HardwareState.Button;
import dji.internal.camera.PanoramaCaptureResult;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.SetCallback;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.schedulers.Schedulers;
import dji.ui.R.drawable;
import dji.ui.R.string;
import dji.ui.base.DULButtonWidget;
import dji.ui.internal.Events.CameraModeChangingEvent;
import dji.ui.internal.Events.DualCameraSyncCaptureEvent;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import dji.ui.internal.advance.CameraResource;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.utils.DULCameraActionSound;
import dji.ui.utils.ViewUtils;

public class CameraCaptureWidget extends DULButtonWidget {
    public interface OnCaptureClickListener {
        void edw();
    }

    public interface PanoramaCaptureListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaCaptureResult arg1);

        void aZw();

        void aZx();

        void q(int arg1, int arg2);

        void qt(int arg1);
    }

    private static final String TAG;
    private int currentPanoramaPhotoCount;
    private PanoramaCaptureListener eRW;
    private FlatCameraMode flatCameraMode;
    private boolean isRecording;
    private boolean isShootingIntervalPhoto;
    private boolean isShootingPanoramaPhoto;
    private CameraMode jFg;
    private boolean jFk;
    private boolean jFl;
    private PhotoBurstCount jFn;
    private PhotoTimeIntervalSettings jFo;
    private DJIKey mAU;
    private DJIKey mFE;
    private DJIKey mQs;
    private static final int mYH;
    private static final int mYI;
    private static final int mYJ;
    private static final int mYK;
    private boolean mYL;
    private SuperResolutionState mYM;
    private boolean mYN;
    private boolean mYO;
    private boolean mYP;
    private ControlGimbalBehavior mYQ;
    private VideoFileFormat mYR;
    private boolean mYS;
    private boolean mYT;
    private boolean mYU;
    private boolean mYV;
    private boolean mYW;
    private boolean mYX;
    private int mYY;
    private int mYZ;
    private DJIKey mZA;
    private DJIKey mZB;
    private DJIKey mZC;
    private DJIKey mZD;
    private DJIKey mZE;
    private DJIKey mZF;
    private DJIKey mZG;
    private DJIKey mZH;
    private DJIKey mZI;
    private DJIKey mZJ;
    private DJIKey mZK;
    private DJIKey mZL;
    private DJIKey mZM;
    private DJIKey mZN;
    private DJIKey mZO;
    private DJIKey mZP;
    private DJIKey mZQ;
    private DJIKey mZR;
    private DJIKey mZS;
    private boolean mZT;
    private Runnable mZU;
    private boolean mZV;
    private boolean mZW;
    private boolean mZX;
    private boolean mZY;
    private OnCaptureClickListener mZZ;
    private PanoramaCaptureResult mZa;
    private Integer mZb;
    private Integer mZc;
    private Integer mZd;
    private String mZe;
    private Integer mZf;
    private boolean mZg;
    private Animation mZh;
    private DULCameraActionSound mZi;
    private boolean mZj;
    private TextView mZk;
    protected ImageView mZl;
    private DJIKey mZm;
    private DJIKey mZn;
    private DJIKey mZo;
    private DJIKey mZp;
    private DJIKey mZq;
    private DJIKey mZr;
    private DJIKey mZs;
    private DJIKey mZt;
    private DJIKey mZu;
    private DJIKey mZv;
    private DJIKey mZw;
    private DJIKey mZx;
    private DJIKey mZy;
    private DJIKey mZz;
    private BaseWidgetAppearances msQ;
    private DJIKey myG;
    private DJIKey myH;
    private DJIKey myP;
    private PhotoAEBCount myS;
    private DJIKey mzT;
    private boolean naa;
    private Observable nab;
    private SlidingDialog nac;
    private PhotoPanoramaMode panoramaMode;
    private Button recordButton;
    private ShootPhotoMode shootPhotoMode;
    private Button shutterButton;
    private ShutterSpeed shutterSpeed;
    private StorageLocation storageLocation;

    public CameraCaptureWidget(Context context0) {
    }

    public CameraCaptureWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraCaptureWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Ce(String s) {
    }

    private void VB(int v) {
    }

    private void VC(int v) {
    }

    private void VD(int v) {

        class dji.ui.widget.controls.CameraCaptureWidget.11 implements ActionCallback {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.11() {
                CameraCaptureWidget.this = cameraCaptureWidget0;
                super();
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    static boolean Wwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
        return cameraCaptureWidget0.edv();
    }

    static DJIKey Wwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static DJIKey Wwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static ShutterSpeed Wwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static PhotoTimeIntervalSettings Wwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static DJIKey Wwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static VideoFileFormat Wwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
        return cameraCaptureWidget0.edm();
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
        this.edh();
        this.edc();
    }

    static void Wwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
        return cameraCaptureWidget0.shootPhotoMode;
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static DULCameraActionSound Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static CameraMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0, boolean z) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0, boolean z) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
        return cameraCaptureWidget0.keyIndex;
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0, DJIKey dJIKey0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0, boolean z) {
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0, DJIKey dJIKey0) {
    }

    static SlidingDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0, SlidingDialog slidingDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0, int v) {
        cameraCaptureWidget0.wL(v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0, boolean z) {
        cameraCaptureWidget0.wQ(z);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget cameraCaptureWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0, boolean z) {

        class dji.ui.widget.controls.CameraCaptureWidget.10 implements Action1 {
            final CameraCaptureWidget nad;
            final CameraMode nae;

            dji.ui.widget.controls.CameraCaptureWidget.10(CameraMode settingsDefinitions$CameraMode0) {
                CameraCaptureWidget.this = cameraCaptureWidget0;
                this.nae = settingsDefinitions$CameraMode0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Throwable)object0));
            }

            public void call(Throwable throwable0) {
                Log.e("CameraCaptureWidget", CameraCaptureWidget.this.mAU.toString() + " " + this.nae.name() + " " + throwable0.getMessage());
            }
        }


        class dji.ui.widget.controls.CameraCaptureWidget.9 implements Action1 {
            final CameraCaptureWidget nad;
            final CameraMode nae;
            final boolean nai;

            dji.ui.widget.controls.CameraCaptureWidget.9(CameraCaptureWidget cameraCaptureWidget0, CameraMode settingsDefinitions$CameraMode0, boolean z) {
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private boolean atf() {
    }

    private boolean dVR() {
        return (this.edd()) && (this.keyIndex == 1 && (this.isNeedSyncCameraMode()) && !CommonUtil.isPM420Platform() || (this.edu()));
    }

    private void edc() {
        this.setEnabled(this.edd());
    }

    private boolean edd() {
    }

    private boolean ede() {
    }

    private void edf() {
    }

    private void edg() {
        if(this.mYM != null && this.mYM.getProgress() > 0 && this.mYM.getStatus() == SuperResolutionStatus.IN_PROGRESS) {
            this.mZk.setEnabled(true);
        }
    }

    private void edh() {
    }

    public boolean edi() {
        return !this.isRecording && !this.jFl && !this.isShootingIntervalPhoto && !this.mYN && !this.isShootingPanoramaPhoto && (this.jFk);
    }

    private void edj() {
    }

    private void edk() {
        ShootPhotoMode settingsDefinitions$ShootPhotoMode0 = this.shootPhotoMode;
        Integer integer0 = (int)0;
        if(this.jFg == CameraMode.RECORD_VIDEO) {
            this.mZc = integer0;
            return;
        }
        if(settingsDefinitions$ShootPhotoMode0 == null) {
            return;
        }
        this.mZc = (int)drawable.selector_camera_control_shoot_photo;
        this.mZd = integer0;
        switch(dji.ui.widget.controls.CameraCaptureWidget.15.fTq[settingsDefinitions$ShootPhotoMode0.ordinal()]) {
            case 1: {
                return;
            }
            case 2: 
            case 3: {
                this.mZc = (int)drawable.selector_camera_control_shoot_hdr_photo;
                return;
            }
            case 4: {
                if(this.isShootingIntervalPhoto) {
                    this.mZc = (int)drawable.selector_camera_control_stopintervalphoto;
                    this.mZd = integer0;
                    return;
                }
                this.mZb = (int)drawable.cam_capture_border_shape;
                if(this.jFo != null) {
                    this.mZd = CameraResource.dt(ShootPhotoMode.INTERVAL.value(), this.jFo.getTimeIntervalInSeconds());
                    return;
                }
                return;
            }
            case 5: {
                PhotoBurstCount settingsDefinitions$PhotoBurstCount0 = this.jFn;
                if(settingsDefinitions$PhotoBurstCount0 != null) {
                    this.mZd = CameraResource.dt(ShootPhotoMode.BURST.value(), settingsDefinitions$PhotoBurstCount0.value());
                    return;
                }
                return;
            }
            case 6: {
                PhotoAEBCount settingsDefinitions$PhotoAEBCount0 = this.myS;
                if(settingsDefinitions$PhotoAEBCount0 != null) {
                    this.mZd = CameraResource.dt(ShootPhotoMode.AEB.value(), settingsDefinitions$PhotoAEBCount0.value());
                    return;
                }
                return;
            }
            case 7: {
                this.mZd = (int)drawable.selector_camera_control_shoot_hyper_light_photo;
                return;
            }
            case 8: {
                if(this.isShootingPanoramaPhoto) {
                    this.mZc = (int)drawable.selector_camera_control_stopintervalphoto;
                    return;
                }
                if(this.panoramaMode != null) {
                    this.mZd = CameraResource.dt(ShootPhotoMode.PANORAMA.value(), this.panoramaMode.value());
                    return;
                }
                return;
            }
            default: {
                this.mZd = integer0;
                return;
            }
        }
    }

    private void edl() {
    }

    private boolean edm() {

        class dji.ui.widget.controls.CameraCaptureWidget.6 implements OnEventListener {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.6(CameraCaptureWidget cameraCaptureWidget0) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
                dialogInterface0.dismiss();
                CameraCaptureWidget.Wwwwwwwwwwwwwwwwwwwwww(this.nad);
                CameraCaptureWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nad, null);
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    private void edn() {

        class dji.ui.widget.controls.CameraCaptureWidget.8 implements Action1 {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.8(CameraCaptureWidget cameraCaptureWidget0) {
            }

            public void call(Boolean boolean0) {

                class dji.ui.widget.controls.CameraCaptureWidget.8.1 implements Action1 {
                    final DJIKey cNT;
                    final dji.ui.widget.controls.CameraCaptureWidget.8 nak;

                    dji.ui.widget.controls.CameraCaptureWidget.8.1(dji.ui.widget.controls.CameraCaptureWidget.8 cameraCaptureWidget$80, DJIKey dJIKey0) {
                    }

                    public void call(Boolean boolean0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action1
                    public void call(Object object0) {
                    }
                }


                class dji.ui.widget.controls.CameraCaptureWidget.8.2 implements Action1 {
                    final DJIKey cNT;
                    final dji.ui.widget.controls.CameraCaptureWidget.8 nak;

                    dji.ui.widget.controls.CameraCaptureWidget.8.2(dji.ui.widget.controls.CameraCaptureWidget.8 cameraCaptureWidget$80, DJIKey dJIKey0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action1
                    public void call(Object object0) {
                    }

                    public void call(Throwable throwable0) {
                        Log.e("CameraCaptureWidget", this.cNT.toString() + " " + throwable0.getMessage());
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private boolean edo() {
    }

    private void edp() {
    }

    private void edq() {
    }

    private void edr() {

        class dji.ui.widget.controls.CameraCaptureWidget.12 implements SetCallback {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.12(CameraCaptureWidget cameraCaptureWidget0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {

                class dji.ui.widget.controls.CameraCaptureWidget.12.2 implements Runnable {
                    final dji.ui.widget.controls.CameraCaptureWidget.12 naf;

                    dji.ui.widget.controls.CameraCaptureWidget.12.2(dji.ui.widget.controls.CameraCaptureWidget.12 cameraCaptureWidget$120) {
                    }

                    @Override
                    public void run() {
                        Context context0 = this.naf.nad.getContext();
                        String s = this.naf.nad.getResources().getString(string.dlg_switch_storage_fail);
                        ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, string.dlg_notice_switch_title, s);
                    }
                }

            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {

                class dji.ui.widget.controls.CameraCaptureWidget.12.1 implements Runnable {
                    final dji.ui.widget.controls.CameraCaptureWidget.12 naf;

                    dji.ui.widget.controls.CameraCaptureWidget.12.1(dji.ui.widget.controls.CameraCaptureWidget.12 cameraCaptureWidget$120) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    private void eds() {

        class dji.ui.widget.controls.CameraCaptureWidget.13 implements Func1 {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.13() {
                CameraCaptureWidget.this = cameraCaptureWidget0;
                super();
            }

            public Boolean ai(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    private void edt() {

        class dji.ui.widget.controls.CameraCaptureWidget.14 implements Func1 {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.14(CameraCaptureWidget cameraCaptureWidget0) {
            }

            public Boolean ai(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    private boolean edu() {
    }

    private boolean edv() {
    }

    private String getDefaultProgressMsg() {
    }

    private int getPictureNumber() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {

        class dji.ui.widget.controls.CameraCaptureWidget.1 implements Animation.AnimationListener {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.1(CameraCaptureWidget cameraCaptureWidget0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationRepeat(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationStart(Animation animation0) {
            }
        }


        class dji.ui.widget.controls.CameraCaptureWidget.4 implements Runnable {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.4(CameraCaptureWidget cameraCaptureWidget0) {
            }

            @Override
            public void run() {
            }
        }


        class dji.ui.widget.controls.CameraCaptureWidget.2 implements Action1 {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.2(CameraCaptureWidget cameraCaptureWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DualCameraSyncCaptureEvent events$DualCameraSyncCaptureEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DualCameraSyncCaptureEvent)object0));
            }
        }


        class dji.ui.widget.controls.CameraCaptureWidget.3 implements Action1 {
            final CameraCaptureWidget nad;

            dji.ui.widget.controls.CameraCaptureWidget.3() {
                CameraCaptureWidget.this = cameraCaptureWidget0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraModeChangingEvent events$CameraModeChangingEvent0) {
                if(events$CameraModeChangingEvent0.getKeyIndex() == CameraCaptureWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget.this)) {
                    boolean z = events$CameraModeChangingEvent0.dYw();
                    CameraCaptureWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget.this, z);
                    CameraCaptureWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraCaptureWidget.this);
                }
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private boolean isNeedSyncCameraMode() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setCameraCaptureInjectObservable(Observable observable0) {
        this.nab = observable0;
    }

    private void setCaptureBackground(CameraMode settingsDefinitions$CameraMode0) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setForceDisable(boolean z) {
    }

    public void setOnCaptureClickListener(OnCaptureClickListener cameraCaptureWidget$OnCaptureClickListener0) {
    }

    public void setPanoramaCaptureListener(PanoramaCaptureListener cameraCaptureWidget$PanoramaCaptureListener0) {
    }

    public void setRecordViewClickable(boolean z) {
    }

    private String w(Integer integer0) {
    }

    private void wL(int v) {
        dji.ui.widget.controls.CameraCaptureWidget.5 cameraCaptureWidget$50 = new Action1(v) {
            final CameraCaptureWidget nad;
            final int nah;

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        };
        Observable.just(Boolean.valueOf(true)).subscribeOn(Schedulers.computation()).subscribe(cameraCaptureWidget$50);
    }

    private void wO(boolean z) {
    }

    private void wP(boolean z) {
        this.edh();
    }

    private void wQ(boolean z) {

        class dji.ui.widget.controls.CameraCaptureWidget.7 implements Action1 {
            final CameraCaptureWidget nad;
            final boolean nai;

            dji.ui.widget.controls.CameraCaptureWidget.7(boolean z) {
                CameraCaptureWidget.this = cameraCaptureWidget0;
                this.nai = z;
                super();
            }

            public void call(Boolean boolean0) {

                class dji.ui.widget.controls.CameraCaptureWidget.7.1 implements Action1 {
                    final dji.ui.widget.controls.CameraCaptureWidget.7 naj;

                    dji.ui.widget.controls.CameraCaptureWidget.7.1(dji.ui.widget.controls.CameraCaptureWidget.7 cameraCaptureWidget$70) {
                    }

                    public void call(Boolean boolean0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action1
                    public void call(Object object0) {
                    }
                }


                class dji.ui.widget.controls.CameraCaptureWidget.7.2 implements Action1 {
                    final DJIKey cNT;
                    final dji.ui.widget.controls.CameraCaptureWidget.7 naj;

                    dji.ui.widget.controls.CameraCaptureWidget.7.2(dji.ui.widget.controls.CameraCaptureWidget.7 cameraCaptureWidget$70, DJIKey dJIKey0) {
                    }

                    @Override  // dji.thirdparty.rx.functions.Action1
                    public void call(Object object0) {
                        this.call(((Throwable)object0));
                    }

                    public void call(Throwable throwable0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    class dji.ui.widget.controls.CameraCaptureWidget.15 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode;
        static final int[] fTq;
        static final int[] nag;

        static {
        }
    }

}

