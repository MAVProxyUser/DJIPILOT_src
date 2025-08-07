package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.TextView;
import dji.common.camera.PhotoTimeLapseSettings;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.PhotoAEBCount;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJIError;
import dji.common.flightcontroller.FlightAction;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.android.schedulers.AndroidSchedulers;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.R.string;
import dji.ui.base.ExpandableListViewWidget;
import dji.ui.model.ExpandableGroupListItem;
import dji.ui.utils.DJISDKModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class CameraPhotoModeListWidget extends ExpandableListViewWidget {
    private static final String TAG;
    private CompositeSubscription compositeSubscription;
    private boolean isShootingIntervalPhoto;
    private Disposable jKK;
    private CameraType jgb;
    private DJIKey mxX;
    private static final String myA;
    private FlatCameraMode myB;
    private int[] myC;
    private int[][] myD;
    private DJIKey myE;
    private DJIKey myF;
    private DJIKey myG;
    private DJIKey myH;
    private DJIKey myI;
    private DJIKey myJ;
    private DJIKey myK;
    private DJIKey myL;
    private DJIKey myM;
    private DJIKey myN;
    private DJIKey myO;
    private DJIKey myP;
    private PhotoTimeIntervalSettings myQ;
    private DJIKey myR;
    private PhotoAEBCount myS;
    private PhotoBurstCount myT;
    private PhotoTimeLapseSettings myU;
    private PhotoBurstCount myV;
    private boolean myW;
    private boolean myX;
    private int myY;
    private int myZ;
    private DJIKey mza;
    private FlightAction mzb;
    private PhotoPanoramaMode panoramaMode;
    private ShootPhotoMode shootPhotoMode;

    public CameraPhotoModeListWidget(Context context0) {
    }

    public CameraPhotoModeListWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.jgb = CameraType.OTHER;
        this.myX = true;
    }

    public CameraPhotoModeListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.HeaderTitleClient
    public void Wwwwwwwwww(TextView textView0) {
        if(textView0 != null) {
            textView0.setText(string.camera_photo_name);
        }
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {

        class dji.ui.internal.advance.CameraPhotoModeListWidget.5 implements Func1 {
            final DJIKey cNT;
            final CameraPhotoModeListWidget mzc;

            dji.ui.internal.advance.CameraPhotoModeListWidget.5(CameraPhotoModeListWidget cameraPhotoModeListWidget0, DJIKey dJIKey0) {
            }

            public Boolean ai(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }


        class dji.ui.internal.advance.CameraPhotoModeListWidget.6 implements OnSubscribe {
            final DJIKey cNT;
            final CameraPhotoModeListWidget mzc;
            final Object val$value;

            dji.ui.internal.advance.CameraPhotoModeListWidget.6(CameraPhotoModeListWidget cameraPhotoModeListWidget0, DJIKey dJIKey0, Object object0) {
            }

            public void call(Subscriber subscriber0) {
                KeyManager keyManager0 = KeyManager.getInstance();
                dji.ui.internal.advance.CameraPhotoModeListWidget.6.1 cameraPhotoModeListWidget$6$10 = new SetCallback(subscriber0) {
                    final dji.ui.internal.advance.CameraPhotoModeListWidget.6 mzf;
                    final Subscriber val$subscriber;

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                        DJILog.e("CameraPhotoModeListWidget", this.mzf.cNT.toString() + " failed " + dJIError0, new Object[0]);
                        Throwable throwable0 = new Throwable(dJIError0.getDescription());
                        this.val$subscriber.onError(throwable0);
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {
                    }
                };
                keyManager0.setValue(this.cNT, this.val$value, cameraPhotoModeListWidget$6$10);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {

        class dji.ui.internal.advance.CameraPhotoModeListWidget.4 implements Action1 {
            final CameraPhotoModeListWidget mzc;

            dji.ui.internal.advance.CameraPhotoModeListWidget.4(CameraPhotoModeListWidget cameraPhotoModeListWidget0) {
            }

            public void call(Boolean boolean0) {
                if(!boolean0.booleanValue()) {
                    this.mzc.Illlll(this.mzc.myY, this.mzc.mtn, this.mzc.mto);
                    this.mzc.myY = 0x7FFFFFFF;
                    this.mzc.myZ = 0x7FFFFFFF;
                    return;
                }
                this.mzc.Illlll(this.mzc.mtn, this.mzc.myY, this.mzc.myZ);
                this.mzc.mtn = this.mzc.myY;
                this.mzc.mto = this.mzc.myZ;
                this.mzc.startTimer();
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0) {
        cameraPhotoModeListWidget0.dYS();
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraMode settingsDefinitions$FlatCameraMode0, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, int v) {
        if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.BURST) {
            PhotoBurstCount settingsDefinitions$PhotoBurstCount0 = this.myT;
            if(settingsDefinitions$PhotoBurstCount0 != null) {
                return settingsDefinitions$PhotoBurstCount0 == PhotoBurstCount.UNKNOWN ? v : this.myT.value();
            }
        }
        if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.AEB) {
            PhotoAEBCount settingsDefinitions$PhotoAEBCount0 = this.myS;
            if(settingsDefinitions$PhotoAEBCount0 != null) {
                return settingsDefinitions$PhotoAEBCount0.value();
            }
        }
        if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.INTERVAL) {
            PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0 = this.myQ;
            if(settingsDefinitions$PhotoTimeIntervalSettings0 != null) {
                return settingsDefinitions$PhotoTimeIntervalSettings0.getTimeIntervalInSeconds() < v ? v : this.myQ.getTimeIntervalInSeconds();
            }
        }
        if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.TIME_LAPSE) {
            PhotoTimeLapseSettings photoTimeLapseSettings0 = this.myU;
            if(photoTimeLapseSettings0 != null) {
                return photoTimeLapseSettings0.getInterval();
            }
        }
        if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.RAW_BURST) {
            PhotoBurstCount settingsDefinitions$PhotoBurstCount1 = this.myV;
            if(settingsDefinitions$PhotoBurstCount1 != null) {
                return settingsDefinitions$PhotoBurstCount1.value();
            }
        }
        return settingsDefinitions$ShootPhotoMode0 != ShootPhotoMode.PANORAMA || (this.panoramaMode == null || this.panoramaMode == PhotoPanoramaMode.UNKNOWN) ? v : this.panoramaMode.value();
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[][] arr2_v) {
    }

    static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0) {
        return cameraPhotoModeListWidget0.jgb;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraMode settingsDefinitions$FlatCameraMode0, int v) {

        class dji.ui.internal.advance.CameraPhotoModeListWidget.3 implements Action1 {
            final CameraPhotoModeListWidget mzc;
            final FlatCameraMode mze;

            dji.ui.internal.advance.CameraPhotoModeListWidget.3(CameraPhotoModeListWidget cameraPhotoModeListWidget0, FlatCameraMode settingsDefinitions$FlatCameraMode0) {
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, int v) {

        class dji.ui.internal.advance.CameraPhotoModeListWidget.2 implements Action1 {
            final CameraPhotoModeListWidget mzc;
            final ShootPhotoMode mzd;

            dji.ui.internal.advance.CameraPhotoModeListWidget.2(CameraPhotoModeListWidget cameraPhotoModeListWidget0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0, int v, int v1, int v2) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0, FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
        cameraPhotoModeListWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0, int[] arr_v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPhotoModeListWidget cameraPhotoModeListWidget0, boolean z) {
    }

    protected List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[][] arr2_v) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(this.myH)) {
            this.shootPhotoMode = (ShootPhotoMode)object0;
            if(this.shootPhotoMode == ShootPhotoMode.BURST) {
                this.getBurstCount();
                return;
            }
            if(this.shootPhotoMode == ShootPhotoMode.TIME_LAPSE) {
                this.getTimeLapseParam();
                return;
            }
        }
        else if(dJIKey0.equals(this.myI)) {
            this.myB = (FlatCameraMode)object0;
            if(this.myB == FlatCameraMode.PHOTO_BURST) {
                this.getBurstCount();
                return;
            }
            if(this.myB == FlatCameraMode.PHOTO_TIME_LAPSE) {
                this.getTimeLapseParam();
                return;
            }
        }
        else {
            int v = 0;
            if(dJIKey0.equals(this.myE)) {
                if(!(object0 instanceof ShootPhotoMode[])) {
                    return;
                }
                if(this.myW) {
                    return;
                }
                ArrayList arrayList0 = new ArrayList();
                for(int v1 = 0; v1 < ((ShootPhotoMode[])object0).length; ++v1) {
                    ShootPhotoMode settingsDefinitions$ShootPhotoMode0 = ((ShootPhotoMode[])object0)[v1];
                    if(settingsDefinitions$ShootPhotoMode0 != ShootPhotoMode.PANORAMA || (this.dYQ())) {
                        arrayList0.add(Integer.valueOf(settingsDefinitions$ShootPhotoMode0.value()));
                    }
                }
                this.myC = new int[arrayList0.size()];
                while(v < arrayList0.size()) {
                    int[] arr_v = this.myC;
                    arr_v[v] = (int)(((Integer)arrayList0.get(v)));
                    ++v;
                }
            }
            else if(dJIKey0.equals(this.myF)) {
                if(!(object0 instanceof FlatCameraMode[])) {
                    return;
                }
                if(!this.myW) {
                    return;
                }
                ArrayList arrayList1 = new ArrayList();
                for(int v2 = 0; v2 < ((FlatCameraMode[])object0).length; ++v2) {
                    FlatCameraMode settingsDefinitions$FlatCameraMode0 = ((FlatCameraMode[])object0)[v2];
                    if(settingsDefinitions$FlatCameraMode0 != FlatCameraMode.PHOTO_PANORAMA) {
                        arrayList1.add(Integer.valueOf(settingsDefinitions$FlatCameraMode0.value()));
                    }
                }
                this.myC = new int[arrayList1.size()];
                while(v < arrayList1.size()) {
                    int[] arr_v1 = this.myC;
                    arr_v1[v] = (int)(((Integer)arrayList1.get(v)));
                    ++v;
                }
            }
            else {
                if(dJIKey0.equals(this.myG)) {
                    this.isShootingIntervalPhoto = ((Boolean)object0).booleanValue();
                    return;
                }
                if(dJIKey0.equals(this.myJ)) {
                    if(this.myW) {
                        return;
                    }
                    this.myD = (int[][])object0;
                    return;
                }
                if(dJIKey0.equals(this.myK)) {
                    if(!this.myW) {
                        return;
                    }
                    this.myD = (int[][])object0;
                    return;
                }
                if(dJIKey0.equals(this.myL)) {
                    this.myQ = (PhotoTimeIntervalSettings)object0;
                    return;
                }
                if(dJIKey0.equals(this.myM)) {
                    this.myS = (PhotoAEBCount)object0;
                    return;
                }
                if(dJIKey0.equals(this.myN)) {
                    this.myT = (PhotoBurstCount)object0;
                    return;
                }
                if(dJIKey0.equals(this.myR)) {
                    this.myU = (PhotoTimeLapseSettings)object0;
                    return;
                }
                if(dJIKey0.equals(this.myO)) {
                    this.myV = (PhotoBurstCount)object0;
                    return;
                }
                if(dJIKey0.equals(this.myP)) {
                    this.panoramaMode = (PhotoPanoramaMode)object0;
                    DJILog.d(("panoramaMode " + this.panoramaMode), new Object[0]);
                    return;
                }
                if(dJIKey0.equals(this.mxX)) {
                    this.jgb = (CameraType)object0;
                    this.myW = CommonUtil.isTopModeSupported(this.jgb);
                    return;
                }
                if(dJIKey0.equals(this.mza)) {
                    this.mzb = (FlightAction)object0;
                }
            }
        }
    }

    @Override  // dji.ui.base.ExpandableListViewWidget
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableListView expandableListView0, View view0, int v, long v1) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dYN() {

        class dji.ui.internal.advance.CameraPhotoModeListWidget.1 implements Runnable {
            final CameraPhotoModeListWidget mzc;

            dji.ui.internal.advance.CameraPhotoModeListWidget.1(CameraPhotoModeListWidget cameraPhotoModeListWidget0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void dYP() {
    }

    private boolean dYQ() {
    }

    private void dYR() {
    }

    private void dYS() {
    }

    private boolean dYT() {
    }

    @Override  // dji.ui.base.ExpandableListViewWidget
    public void fr(Object object0) {
    }

    private void getBurstCount() {
        DJISDKModel.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.myN, this);
    }

    private void getTimeLapseParam() {
        DJISDKModel.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.myR, this);
    }

    @Override  // dji.ui.base.ExpandableListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onDetachedFromWindow() {
    }

    private void startTimer() {
        if(this.jKK != null && !this.jKK.isDisposed()) {
            this.jKK.dispose();
        }
        this.jKK = Flowable.intervalRange(0L, 1001L, 0L, 1L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new Consumer() {
            final CameraPhotoModeListWidget mzc;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }).doOnComplete(new Action() {
            final CameraPhotoModeListWidget mzc;

            @Override  // dji.thirdparty.io.reactivex.functions.Action
            public void run() throws Exception {
            }
        }).subscribe();
    }
}

