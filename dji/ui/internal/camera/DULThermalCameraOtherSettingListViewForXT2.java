package dji.ui.internal.camera;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toast;
import dji.common.bus.UXSDKEventBus;
import dji.common.camera.LaserServiceMode;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.FileIndexMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.ThermalCustomExternalSceneSettingsProfile;
import dji.common.camera.SettingsDefinitions.ThermalFFCMode;
import dji.common.camera.SettingsDefinitions.ThermalGainMode;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.camera.SettingsDefinitions.ThermalProfile;
import dji.common.camera.SettingsDefinitions.ThermalROI;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.camera.WatermarkSettings;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.remotecontroller.RCMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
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
import dji.ui.internal.Events.CameraResetEvent;
import dji.ui.internal.Events.TempAlertEvent;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import dji.ui.model.CameraSettingModel.Product;
import dji.ui.model.FunctionType;
import dji.ui.model.ListItem;
import dji.ui.utils.UILibSharedPreferences;
import dji.ui.utils.ViewUtils;

public class DULThermalCameraOtherSettingListViewForXT2 extends DULCameraSettingListView {
    private static final String TAG;
    private boolean fbd;
    private FlatCameraMode flatCameraMode;
    private DJIKey ftJ;
    private DJIKey ftK;
    private DisplayMode ftU;
    private CameraType jgb;
    private DJIKey mBP;
    private DJIKey mBt;
    private LaserServiceMode mBu;
    private DJIKey mCk;
    private DJIKey mCp;
    private ThermalProfile mCs;
    private ThermalGainMode mCt;
    private DJIKey mEj;
    private DJIKey mEk;
    private ThermalPalette[] mEl;
    private ThermalPalette mEm;
    private DJIKey mEq;
    private DJIKey mEv;
    private DJIKey mFD;
    private DJIKey mFE;
    private DJIKey mFF;
    private DJIKey mFJ;
    private DJIKey mFO;
    private DJIKey mFP;
    private boolean mFQ;
    private FileIndexMode mFR;
    private AntiFlickerFrequency mFS;
    private boolean mFT;
    private String[] mFU;
    private static final int[] mFV;
    private boolean mFW;
    private boolean mFX;
    private DJIKey mFz;
    private Product mGC;
    private RCMode mGD;
    private RCModeChannel mGE;
    private boolean mGF;
    private boolean mGb;
    private WatermarkSettings mGc;
    private ListItem mGd;
    private ListItem mGf;
    private ListItem mGg;
    private ListItem mGh;
    private ListItem mGk;
    private ListItem mGl;
    private ListItem mGm;
    private DJIKey mGn;
    private boolean mGo;
    private TypedArray mGp;
    private DJIKey mGt;
    private DJIKey mGu;
    private DJIKey mGv;
    private boolean mGw;
    private DJIKey mHB;
    private DJIKey mHC;
    private DJIKey mHD;
    private String mHG;
    private ThermalFFCMode mHH;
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
    private DJIKey mHZ;
    private DJIKey mIa;
    private DJIKey mIb;
    private boolean mIc;
    private boolean mIe;
    private int mIf;
    private int mIg;
    private ThermalROI mIh;
    private boolean mIi;
    private String[] mIj;
    private int mtx;
    private DJIKey mxW;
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
    private DJIKey mzT;
    private DJIKey mzw;
    protected CompositeSubscription subscription;

    static {
    }

    public DULThermalCameraOtherSettingListViewForXT2(Context context0) {
    }

    public DULThermalCameraOtherSettingListViewForXT2(Context context0, AttributeSet attributeSet0) {
    }

    public DULThermalCameraOtherSettingListViewForXT2(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Ill(int v, int v1, int v2) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.14 implements ActionCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;
            final int mIp;
            final int val$index;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.14(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, int v, int v1) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
                if(this.mIk.mtX) {
                    ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mIk.context, string.camera_format_sd_card_busy_title, "");
                    ListItem listItem0 = this.mIk.mtw.TZ(this.val$index);
                    if(this.val$index == this.mIk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_FORMAT_SDCARD1, this.mIk.mGC)) {
                        listItem0.setTitle(this.mIk.getResources().getString(string.camera_format_sd_card1));
                    }
                    else {
                        listItem0.setTitle(this.mIk.getResources().getString(string.camera_format_sd_card2));
                    }
                    listItem0.setEnabled(true);
                    this.mIk.mtw.notifyItemChanged(this.val$index);
                }
                DJILog.d("DULThermalCameraOtherSettingListView", "Failed to format sdcard", new Object[0]);
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
    }

    private void Kkkk(int v, boolean z) {
    }

    private void Kkkkkkkkk(int v, String s) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.17 implements OnEventListener {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;
            final int val$index;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.17(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, int v) {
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
    }

    private void UQ(int v) {
    }

    private void UR(int v) {
    }

    private void Wwwwwwwwww(String s, String s1, String s2, String s3) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.18 implements OnEventListener {
            final SlidingDialog fWV;
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.18(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, SlidingDialog slidingDialog0) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
                dialogInterface0.dismiss();
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    static void Wwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
        dULThermalCameraOtherSettingListViewForXT20.eag();
    }

    static void Wwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static Context Wwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
        return dULThermalCameraOtherSettingListViewForXT20.context;
    }

    static boolean Wwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static Context Wwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static boolean Wwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static boolean Wwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.4 implements OnSubscribe {
            final DJIKey cNT;
            final DULThermalCameraOtherSettingListViewForXT2 mIk;
            final Object val$value;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.4(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, DJIKey dJIKey0, Object object0) {
            }

            public void call(Subscriber subscriber0) {

                class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.4.1 implements SetCallback {
                    final dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.4 mIq;
                    final Subscriber val$subscriber;

                    dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.4.1(Subscriber subscriber0) {
                        dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.4.this = dULThermalCameraOtherSettingListViewForXT2$40;
                        this.val$subscriber = subscriber0;
                        super();
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    static Context Wwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
        return dULThermalCameraOtherSettingListViewForXT20.context;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
        return dULThermalCameraOtherSettingListViewForXT20.mtX;
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static ThermalFFCMode Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalScene settingsDefinitions$ThermalScene0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
        dULThermalCameraOtherSettingListViewForXT20.eae();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalFFCMode settingsDefinitions$ThermalFFCMode0) {
        int v = settingsDefinitions$ThermalFFCMode0.value();
        if(v < this.mHP.length) {
            this.Illl(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_FFC_MODE, this.mGC), v, 0);
            this.mtw.TZ(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_FFC_MODE, this.mGC)).setValue(this.mHP[v]);
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, boolean z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PIPPosition settingsDefinitions$PIPPosition0) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.21 implements Runnable {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.21(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalFFCMode settingsDefinitions$ThermalFFCMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalGainMode settingsDefinitions$ThermalGainMode0) {
        int v = settingsDefinitions$ThermalGainMode0.value();
        if(v < this.mHO.length) {
            this.mtw.TZ(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_GAIN_MODE, this.mGC)).setValue(this.mHO[v]);
            this.dx(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_GAIN_MODE, this.mGC), v);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalROI settingsDefinitions$ThermalROI0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, int v) {
        dULThermalCameraOtherSettingListViewForXT20.UL(v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, ThermalFFCMode settingsDefinitions$ThermalFFCMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, int v, int v1) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.19 implements OnEventListener {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;
            final int val$index;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.19(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, int v) {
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

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.3 implements Runnable {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.3(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override
            public void run() {
                this.mIk.mtw.notifyItemChanged(this.mIk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_PALETTE_LIST, this.mIk.mGC));
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void bBJ() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZZ() {
    }

    private void dZd() {
        this.mzN = (this.mzL.areFrontLEDsOn()) || (this.mzL.areRearLEDsOn());
        this.mzQ = this.mzL.isStatusIndicatorOn();
    }

    private boolean dZe() {
        if(KeyManager.getInstance() != null) {
            FlightControllerKey flightControllerKey0 = FlightControllerKey.create("HasInternalBeaconLeds");
            return ((Boolean)KeyManager.getInstance().getValue(flightControllerKey0)) == Boolean.TRUE;
        }
        return false;
    }

    private void dZh() {
    }

    private boolean dZi() {
    }

    private void dZw() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
    }

    private void eaJ() {
    }

    private void eaK() {
    }

    protected void eaL() {
        int v = UILibSharedPreferences.dl(this.getContext());
        this.mtw.TZ(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_TEMP_ALERT, this.mGC)).setValue(this.mHV[v ^ 1]);
        this.Kkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_TEMP_ALERT, this.mGC), true);
    }

    private void eaM() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.15 implements ActionCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.15(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void eaN() {
    }

    private void eaO() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.9 implements OnEventListener {
            final SlidingDialog fWV;
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.9(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, SlidingDialog slidingDialog0) {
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

    private void eaP() {
        if(this.eaQ()) {
            this.Illllllllll(this.getResources().getString(string.camera_format_sd_card), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_FORMAT_SDCARD1, this.mGC));
        }
    }

    private boolean eaQ() {
    }

    private void eac() {
    }

    private void eae() {
    }

    private void eaf() {
    }

    private void eag() {
    }

    private void eah() {
    }

    private void eai() {
    }

    private void eal() {
    }

    private void eam() {
    }

    private void ean() {
    }

    private void eao() {
    }

    private void eas() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.13 implements ActionCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.13(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
                DJILog.d("DULThermalCameraOtherSettingListView", "Camera reset setting successfully", new Object[0]);
                UXSDKEventBus.getInstance().post(new CameraResetEvent());
                if(DULThermalCameraOtherSettingListViewForXT2.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.mIk)) {
                    if(CommonUtil.isResetParmsWithoutRestartCamera(DULThermalCameraOtherSettingListViewForXT2.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.mIk))) {
                        Toast.makeText(this.mIk.getContext(), this.mIk.getResources().getString(string.camera_setting_reset_success), 0).show();
                        return;
                    }
                    ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mIk.getContext(), 4, string.camera_setting_reset_success, "");
                }
            }
        }

    }

    private void eau() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.16 implements ActionCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.16() {
                DULThermalCameraOtherSettingListViewForXT2.this = dULThermalCameraOtherSettingListViewForXT20;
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

    private void eav() {
        if(!this.mFQ && !this.mGo) {
            this.Kkkkkkkkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_CAMERA_RESET, this.mGC), (CommonUtil.isResetParmsWithoutRestartCamera(this.keyIndex) ? this.getContext().getString(string.camera_setting_reset_camera_setting_confirm2) : this.getContext().getString(string.camera_setting_reset_camera_setting_confirm)));
            return;
        }
        Context context0 = this.getContext();
        String s = this.context.getString(string.camera_setting_reset_busy_tip);
        ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, string.camera_setting_reset_busy_title, s);
    }

    private void eay() {
    }

    private void eaz() {
    }

    private void eq(Boolean boolean0) {
    }

    private void fs(Object object0) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void jP(String s) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.20 implements SetCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.20(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void onAttachedToWindow() {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.1 implements Action1 {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.1(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TempAlertEvent events$TempAlertEvent0) {
                this.mIk.eaL();
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if(this.subscription != null && !this.subscription.isUnsubscribed()) {
            this.subscription.unsubscribe();
        }
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.2 implements Runnable {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.2(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void setSunburnDetectStatus(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10 implements SetCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;
            final boolean mIl;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, boolean z) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {

                class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10.2 implements Runnable {
                    final dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10 mIm;

                    dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10.2(dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10 dULThermalCameraOtherSettingListViewForXT2$100) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {

                class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10.1 implements Runnable {
                    final dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10 mIm;

                    dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10.1(dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.10 dULThermalCameraOtherSettingListViewForXT2$100) {
                    }

                    @Override
                    public void run() {
                        DULThermalCameraOtherSettingListViewForXT2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mIm.mIk, this.mIm.mIl);
                    }
                }

            }
        }

    }

    private void wA(boolean z) {
    }

    private void wB(boolean z) {
    }

    private void wC(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.23 implements SetCallback {
            final boolean dRl;
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.23(boolean z) {
                DULThermalCameraOtherSettingListViewForXT2.this = dULThermalCameraOtherSettingListViewForXT20;
                this.dRl = z;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void wl(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.7 implements SetCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.7(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void wm(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.5 implements Action1 {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.5(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.6 implements Action1 {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.6(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void call(Throwable throwable0) {
            }
        }

    }

    private void wp(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.22 implements SetCallback {
            final boolean dRl;
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.22(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20, boolean z) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void ws(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.8 implements SetCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.8() {
                DULThermalCameraOtherSettingListViewForXT2.this = dULThermalCameraOtherSettingListViewForXT20;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.d("DULThermalCameraOtherSettingListView", "set watermark settings failed: " + (dJIError0 == null ? null : dJIError0.getDescription()), new Object[0]);
                dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.8.1 dULThermalCameraOtherSettingListViewForXT2$8$10 = new Runnable() {
                    final dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.8 mIr;

                    @Override
                    public void run() {
                    }
                };
                DULThermalCameraOtherSettingListViewForXT2.this.post(dULThermalCameraOtherSettingListViewForXT2$8$10);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void wt(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.11 implements SetCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.11(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {

                class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.11.1 implements Runnable {
                    final dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.11 mIo;

                    dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.11.1(dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.11 dULThermalCameraOtherSettingListViewForXT2$110) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void wz(boolean z) {

        class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.12 implements SetCallback {
            final DULThermalCameraOtherSettingListViewForXT2 mIk;

            dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.12(DULThermalCameraOtherSettingListViewForXT2 dULThermalCameraOtherSettingListViewForXT20) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    class dji.ui.internal.camera.DULThermalCameraOtherSettingListViewForXT2.24 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
        }
    }

}

