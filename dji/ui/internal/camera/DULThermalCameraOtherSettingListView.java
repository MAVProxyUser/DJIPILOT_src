package dji.ui.internal.camera;

import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toast;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FileIndexMode;
import dji.common.camera.SettingsDefinitions.ThermalCustomExternalSceneSettingsProfile;
import dji.common.camera.SettingsDefinitions.ThermalFFCMode;
import dji.common.camera.SettingsDefinitions.ThermalFrameRateUpperBound;
import dji.common.camera.SettingsDefinitions.ThermalGainMode;
import dji.common.camera.SettingsDefinitions.ThermalLensFocalLength;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.camera.SettingsDefinitions.ThermalProfile;
import dji.common.camera.SettingsDefinitions.ThermalROI;
import dji.common.camera.SettingsDefinitions.ThermalResolution;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LEDsSettings.Builder;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.remotecontroller.RCMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus.RCModeChannel;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.R.string;
import dji.ui.internal.Events.TempAlertEvent;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.model.CameraSettingModel.Product;
import dji.ui.model.FunctionType;
import dji.ui.model.ListItem;

public class DULThermalCameraOtherSettingListView extends DULCameraSettingListView {
    private static final String TAG;
    private boolean fbd;
    private ThermalGainMode gLg;
    private boolean gLi;
    private CameraType jgb;
    private DJIKey mBP;
    private DJIKey mCk;
    private DJIKey mCp;
    private ThermalProfile mCs;
    private DJIKey mEj;
    protected DJIKey mEk;
    private ThermalPalette[] mEl;
    private ThermalPalette mEm;
    private DJIKey mEq;
    private DJIKey mEv;
    private DJIKey mFD;
    private DJIKey mFE;
    private boolean mFQ;
    private FileIndexMode mFR;
    private boolean mFW;
    private Product mGC;
    private RCMode mGD;
    private RCModeChannel mGE;
    private ListItem mGf;
    private ListItem mGl;
    private ListItem mGm;
    private DJIKey mGn;
    private boolean mGo;
    private DJIKey mGu;
    private DJIKey mGv;
    private boolean mGz;
    private DJIKey mHB;
    private DJIKey mHC;
    private DJIKey mHD;
    private DJIKey mHE;
    private boolean mHF;
    private String mHG;
    private ThermalFFCMode mHH;
    private ThermalCustomExternalSceneSettingsProfile mHI;
    private ThermalROI mHJ;
    private ThermalScene mHK;
    private String[] mHL;
    private String[] mHM;
    private String[] mHN;
    private String[] mHO;
    private String[] mHP;
    private String[] mHQ;
    private String[] mHR;
    private String[] mHS;
    private String[] mHT;
    private String[] mHU;
    private String[] mHV;
    private ListItem mHW;
    private DJIKey mxX;
    private DJIKey mye;
    private DJIKey mzH;
    private DJIKey mzI;
    private DJIKey mzJ;
    private DJIKey mzK;
    private LEDsSettings mzL;
    private LEDsSettings mzM;
    private boolean mzN;
    private boolean mzO;
    private boolean mzP;
    private boolean mzQ;
    private DJIKey mzW;
    protected CompositeSubscription subscription;

    public DULThermalCameraOtherSettingListView(Context context0) {
        super(context0, null, 0);
        this.mEm = ThermalPalette.WHITE_HOT;
        this.mzL = new Builder().build();
        this.subscription = new CompositeSubscription();
    }

    public DULThermalCameraOtherSettingListView(Context context0, AttributeSet attributeSet0) {
    }

    public DULThermalCameraOtherSettingListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
    }

    private void Kkkkkkkk(int v, String s) {
        AlertDialog.Builder alertDialog$Builder0 = new AlertDialog.Builder(this.context).setTitle(v).setMessage(s);
        dji.ui.internal.camera.DULThermalCameraOtherSettingListView.15 dULThermalCameraOtherSettingListView$150 = new DialogInterface.OnClickListener() {
            final DULThermalCameraOtherSettingListView mHX;

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        };
        alertDialog$Builder0.setNegativeButton(string.app_cancel, dULThermalCameraOtherSettingListView$150).show();
    }

    private void Kkkkkkkkk(int v, String s) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.16 implements OnEventListener {
            final DULThermalCameraOtherSettingListView mHX;
            final int val$index;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.16(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    private void UL(int v) {
        if((CommonUtil.isMultiRcSupported()) && !this.fbd) {
            Toast.makeText(this.getContext(), this.getContext().getResources().getString(string.muti_rc_no_gimbal_control_auth_not_execute_action), 0).show();
            return;
        }
        if(v == this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_CAMERA_RESET, this.mGC)) {
            this.eas();
            return;
        }
        if(v == this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_FORMAT_SDCARD, this.mGC)) {
            this.eat();
            return;
        }
        if(v == this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_TRIGGER_FFC, this.mGC)) {
            this.eaM();
        }
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.2 implements OnSubscribe {
            final DJIKey cNT;
            final DULThermalCameraOtherSettingListView mHX;
            final Object val$value;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.2(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0, DJIKey dJIKey0, Object object0) {
            }

            public void call(Subscriber subscriber0) {
                KeyManager keyManager0 = KeyManager.getInstance();
                dji.ui.internal.camera.DULThermalCameraOtherSettingListView.2.1 dULThermalCameraOtherSettingListView$2$10 = new SetCallback(subscriber0) {
                    final dji.ui.internal.camera.DULThermalCameraOtherSettingListView.2 mHY;
                    final Subscriber val$subscriber;

                    {
                        dji.ui.internal.camera.DULThermalCameraOtherSettingListView.2.this = dULThermalCameraOtherSettingListView$20;
                        this.val$subscriber = subscriber0;
                        super();
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                        if(!this.val$subscriber.isUnsubscribed()) {
                            this.val$subscriber.onNext(Boolean.valueOf(false));
                            this.val$subscriber.onCompleted();
                        }
                        DJILog.e("DULThermalCameraOtherSettingListView", "set failed " + dJIError0.toString(), new Object[0]);
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {
                        if(!this.val$subscriber.isUnsubscribed()) {
                            this.val$subscriber.onNext(Boolean.valueOf(true));
                            this.val$subscriber.onCompleted();
                        }
                    }
                };
                keyManager0.setValue(this.cNT, this.val$value, dULThermalCameraOtherSettingListView$2$10);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
        return dULThermalCameraOtherSettingListView0.context;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
        return dULThermalCameraOtherSettingListView0.mtX;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
        return dULThermalCameraOtherSettingListView0.keyIndex;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
        return dULThermalCameraOtherSettingListView0.mtX;
    }

    static ThermalFFCMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalScene settingsDefinitions$ThermalScene0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalFFCMode settingsDefinitions$ThermalFFCMode0) {
        ListItem listItem0 = this.mHW;
        if(listItem0 != null) {
            listItem0.mLe = settingsDefinitions$ThermalFFCMode0 == ThermalFFCMode.AUTO ? 1 : 0;
            this.post(new Runnable() {
                final DULThermalCameraOtherSettingListView mHX;

                @Override
                public void run() {
                }
            });
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalGainMode settingsDefinitions$ThermalGainMode0) {
        int v = settingsDefinitions$ThermalGainMode0.value();
        if(v < this.mHO.length) {
            this.Illl(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_GAIN_MODE, this.mGC), v, 0);
            this.mtw.TZ(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_GAIN_MODE, this.mGC)).setValue(this.mHO[v]);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalROI settingsDefinitions$ThermalROI0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0, int v, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0, ThermalFFCMode settingsDefinitions$ThermalFFCMode0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZZ() {
    }

    private void dZd() {
    }

    private boolean dZe() {
    }

    private void dZh() {
    }

    private boolean dZi() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
    }

    private void dy(int v, int v1) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.14 implements DialogInterface.OnClickListener {
            final DULThermalCameraOtherSettingListView mHX;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.14(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
                dialogInterface0.dismiss();
            }
        }

    }

    private void eaI() {
    }

    private void eaJ() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.getResources().getString(string.thermal_camera_profile));
        ThermalProfile settingsDefinitions$ThermalProfile0 = this.mCs;
        if(settingsDefinitions$ThermalProfile0 != null) {
            if(settingsDefinitions$ThermalProfile0.getResolution() != null && this.mCs.getResolution() != ThermalResolution.UNKNOWN) {
                stringBuilder0.append(this.mHR[this.mCs.getResolution().ordinal()]);
            }
            if(this.mCs.getFrameRateUpperBound() == ThermalFrameRateUpperBound.UPPER_BOUND_8_DOT_3_HZ) {
                stringBuilder0.append(", <9Hz");
            }
            else if(this.jgb == CameraType.DJICameraTypeTP1810) {
                stringBuilder0.append(", 25Hz");
            }
            else {
                stringBuilder0.append(", 30Hz");
            }
            if(this.mCs.getFocalLength() != null && this.mCs.getFocalLength() != ThermalLensFocalLength.UNKNOWN) {
                stringBuilder0.append(", ");
                stringBuilder0.append(this.mHS[this.mCs.getFocalLength().ordinal()]);
            }
            if(this.mCs.getVersion() != null && (CommonUtil.isShowVersionNeeded(this.keyIndex))) {
                stringBuilder0.append(", ");
                stringBuilder0.append(this.mHQ[this.mCs.getVersion().ordinal()]);
            }
        }
        if(!TextUtils.isEmpty(this.mHG) && (CommonUtil.isShowVersionNeeded(this.keyIndex))) {
            stringBuilder0.append(", ");
            stringBuilder0.append(this.mHG.substring(this.mHG.lastIndexOf("_") + 1));
        }
        this.mtw.TZ(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_CAMERA_PROFILE, this.mGC)).setTitle(stringBuilder0.toString());
    }

    private void eaK() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.4 implements Runnable {
            final DULThermalCameraOtherSettingListView mHX;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.4() {
                DULThermalCameraOtherSettingListView.this = dULThermalCameraOtherSettingListView0;
                super();
            }

            @Override
            public void run() {
                Product cameraSettingModel$Product0 = DULThermalCameraOtherSettingListView.this.mGC;
                DULThermalCameraOtherSettingListView.this.mtw.notifyItemChanged(DULThermalCameraOtherSettingListView.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_PALETTE_LIST, cameraSettingModel$Product0));
            }
        }

    }

    protected void eaL() {
    }

    private void eaM() {
        if(KeyManager.getInstance() == null) {
            return;
        }
        CameraKey cameraKey0 = CameraKey.createLensKey("TriggerThermalFFC", this.keyIndex, this.lensIndex);
        KeyManager.getInstance().performAction(cameraKey0, new ActionCallback() {
            final DULThermalCameraOtherSettingListView mHX;

            {
                DULThermalCameraOtherSettingListView.this = dULThermalCameraOtherSettingListView0;
                super();
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
                if(DULThermalCameraOtherSettingListView.Wwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView.this)) {
                    DULThermalCameraOtherSettingListView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListView.this, string.camera_trigger_ffc_busy_title, "");
                }
                DJILog.d("DULThermalCameraOtherSettingListView", "Failed to trigger FFC", new Object[0]);
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
                DJILog.d("DULThermalCameraOtherSettingListView", "Camera trigger FFC successfully", new Object[0]);
            }
        }, new Object[0]);
    }

    private void eaN() {
    }

    private void eac() {
    }

    private void eaf() {
        ListItem listItem0 = this.mGl;
        if(listItem0 != null) {
            listItem0.mLe = this.mzO;
            this.mtw.notifyItemChanged(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_SMART_LED_AUTO, this.mGC));
        }
    }

    private void eag() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.3 implements Runnable {
            final DULThermalCameraOtherSettingListView mHX;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.3(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void ean() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.10 implements Runnable {
            final DULThermalCameraOtherSettingListView mHX;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.10(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void eas() {
        if(KeyManager.getInstance() == null) {
            return;
        }
        CameraKey cameraKey0 = CameraKey.create("restoreFactorySettings", this.keyIndex);
        KeyManager.getInstance().performAction(cameraKey0, new ActionCallback() {
            final DULThermalCameraOtherSettingListView mHX;

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }, new Object[0]);
    }

    private void eat() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.12 implements ActionCallback {
            final DULThermalCameraOtherSettingListView mHX;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.12(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void eav() {
    }

    private void eaw() {
    }

    private void eq(Boolean boolean0) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void onAttachedToWindow() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.1 implements Action1 {
            final DULThermalCameraOtherSettingListView mHX;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.1(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TempAlertEvent events$TempAlertEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void onDetachedFromWindow() {
    }

    private void wm(boolean z) {
        LEDsSettings lEDsSettings0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mzM).frontLEDsOn(z).rearLEDsOn(z).statusIndicatorOn(z).beaconsOn(z).build();
        this.Wwwwwwwwwwwwwwwwwwwww(this.mzJ, lEDsSettings0).subscribe(new Action1() {
            final DULThermalCameraOtherSettingListView mHX;

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }, new Action1() {
            final DULThermalCameraOtherSettingListView mHX;

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void call(Throwable throwable0) {
            }
        });
    }

    private void ww(boolean z) {
    }

    protected void wx(boolean z) {
    }

    private void wy(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.7 implements SetCallback {
            final boolean dRl;
            final DULThermalCameraOtherSettingListView mHX;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.7(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0, boolean z) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                DJILog.d("DULThermalCameraOtherSettingListView", "Camera video caption enabled " + this.dRl + " successfully", new Object[0]);
            }
        }

    }

    private void wz(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListView.8 implements SetCallback {
            final DULThermalCameraOtherSettingListView mHX;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListView.8(DULThermalCameraOtherSettingListView dULThermalCameraOtherSettingListView0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                ThermalFFCMode settingsDefinitions$ThermalFFCMode0 = DULThermalCameraOtherSettingListView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mHX);
                DULThermalCameraOtherSettingListView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mHX, settingsDefinitions$ThermalFFCMode0);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }
}

