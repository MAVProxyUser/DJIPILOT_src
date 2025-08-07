package dji.ui.internal.camera;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toast;
import dji.common.bus.UXSDKEventBus;
import dji.common.camera.LaserServiceMode;
import dji.common.camera.LogExportState;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.FileIndexMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.camera.WatermarkSettings;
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
import dji.ui.R.array;
import dji.ui.R.string;
import dji.ui.internal.Events.CameraMfDemarcateEvent;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import dji.ui.model.CameraSettingModel.ItemInfo;
import dji.ui.model.CameraSettingModel.Product;
import dji.ui.model.FunctionType;
import dji.ui.model.ListItem;
import dji.ui.utils.UILibSharedPreferences;
import dji.ui.utils.ViewUtils;

public class DULCameraOtherSettingListView extends DULCameraSettingListView {
    private static final String TAG;
    private boolean fbd;
    private FlatCameraMode flatCameraMode;
    private FocusMode focusMode;
    private ExposureMode jFp;
    private CameraType jgb;
    private LogExportState jrM;
    private DJIKey mBt;
    private LaserServiceMode mBu;
    private DJIKey mFA;
    private DJIKey mFB;
    private DJIKey mFC;
    private DJIKey mFD;
    private DJIKey mFE;
    private DJIKey mFF;
    private DJIKey mFG;
    private DJIKey mFH;
    private DJIKey mFI;
    private DJIKey mFJ;
    private DJIKey mFK;
    private DJIKey mFL;
    private DJIKey mFM;
    private DJIKey mFN;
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
    private boolean mFY;
    private boolean mFZ;
    private DJIKey mFz;
    private boolean mGA;
    private boolean mGB;
    private Product mGC;
    private RCMode mGD;
    private RCModeChannel mGE;
    private boolean mGF;
    private boolean mGG;
    private boolean mGa;
    private boolean mGb;
    private WatermarkSettings mGc;
    private ListItem mGd;
    private ListItem mGe;
    private ListItem mGf;
    private ListItem mGg;
    private ListItem mGh;
    private ListItem mGi;
    private ListItem mGj;
    private ListItem mGk;
    private ListItem mGl;
    private ListItem mGm;
    private DJIKey mGn;
    private boolean mGo;
    private TypedArray mGp;
    private String[] mGq;
    private CameraKey mGr;
    private CameraKey mGs;
    private DJIKey mGt;
    private DJIKey mGu;
    private DJIKey mGv;
    private boolean mGw;
    private boolean mGx;
    private boolean mGy;
    private boolean mGz;
    private DJIKey mxV;
    private DJIKey mxW;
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
    private DJIKey mzw;

    static {
    }

    public DULCameraOtherSettingListView(Context context0) {
        super(context0, null, 0);
        this.mzL = new Builder().build();
        this.mGF = false;
        this.mGG = false;
    }

    public DULCameraOtherSettingListView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        this.mzL = new Builder().build();
        this.mGF = false;
        this.mGG = false;
    }

    public DULCameraOtherSettingListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
    }

    private void Kkkk(int v, boolean z) {
        this.mtw.TZ(v).setVisible(z);
        this.mtw.notifyItemChanged(v);
    }

    private void Kkkkkkkkk(int v, String s) {
        this.Kkk(v, false);
        dji.ui.internal.camera.DULCameraOtherSettingListView.19 dULCameraOtherSettingListView$190 = new OnEventListener(v) {
            final DULCameraOtherSettingListView mGH;
            final int val$index;

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        };
        ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), s, dULCameraOtherSettingListView$190);
    }

    private void UL(int v) {
    }

    private void Wwwwwwwwww(String s, String s1, String s2, String s3) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.16 implements OnEventListener {
            final SlidingDialog fWV;
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.16(DULCameraOtherSettingListView dULCameraOtherSettingListView0, SlidingDialog slidingDialog0) {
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

    private boolean Wwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    static Context Wwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    static Context Wwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
        return dULCameraOtherSettingListView0.context;
    }

    static boolean Wwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
        return dULCameraOtherSettingListView0.mtX;
    }

    static Context Wwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.1 implements OnSubscribe {
            final DJIKey cNT;
            final DULCameraOtherSettingListView mGH;
            final Object val$value;

            dji.ui.internal.camera.DULCameraOtherSettingListView.1(DULCameraOtherSettingListView dULCameraOtherSettingListView0, DJIKey dJIKey0, Object object0) {
            }

            public void call(Subscriber subscriber0) {
                KeyManager keyManager0 = KeyManager.getInstance();
                dji.ui.internal.camera.DULCameraOtherSettingListView.1.1 dULCameraOtherSettingListView$1$10 = new SetCallback(subscriber0) {
                    final dji.ui.internal.camera.DULCameraOtherSettingListView.1 mGI;
                    final Subscriber val$subscriber;

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {
                    }
                };
                keyManager0.setValue(this.cNT, this.val$value, dULCameraOtherSettingListView$1$10);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    static Context Wwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
        return dULCameraOtherSettingListView0.context;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
        return dULCameraOtherSettingListView0.keyIndex;
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
        dULCameraOtherSettingListView0.eao();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
        dULCameraOtherSettingListView0.eal();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
        dULCameraOtherSettingListView0.eaj();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportState logExportState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileIndexMode settingsDefinitions$FileIndexMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0, int v) {
        dULCameraOtherSettingListView0.UL(v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, int v, int v1) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.17 implements OnEventListener {
            final DULCameraOtherSettingListView mGH;
            final int val$index;

            dji.ui.internal.camera.DULCameraOtherSettingListView.17(DULCameraOtherSettingListView dULCameraOtherSettingListView0, int v) {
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

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraOtherSettingListView dULCameraOtherSettingListView0, boolean z) {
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

    private void dZw() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
    }

    private void eaA() {
    }

    private void eaa() {
    }

    private void eab() {
    }

    private void eac() {
    }

    private boolean ead() {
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

    private void eaj() {
        ListItem listItem0 = this.mGi;
        if(listItem0 != null) {
            listItem0.mLe = this.mFY;
            this.mtw.notifyItemChanged(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_DEFOG, this.mGC));
        }
    }

    private void eak() {
        ListItem listItem0 = this.mGj;
        if(listItem0 != null) {
            listItem0.mLe = this.mFZ;
            this.mtw.notifyItemChanged(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_MECHANICAL_SHUTTER, this.mGC));
        }
    }

    private void eal() {
    }

    private void eam() {
    }

    private void ean() {
        ListItem listItem0 = this.mGm;
        if(listItem0 != null) {
            listItem0.mLe = this.mFR.value();
            this.mtw.notifyItemChanged(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_FILE_INDEX, this.mGC));
        }
    }

    private void eao() {
    }

    private void eap() {
        ListItem listItem0 = this.mtw.TZ(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_AFC, this.mGC));
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_AFC, this.mGC) <= this.mGC.getItemInfoList().size() - 1) {
            listItem0.setVisible(((ItemInfo)this.mGC.getItemInfoList().get(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_AFC, this.mGC))).isShow());
        }
        listItem0.mLe = this.mGy;
        this.mtw.notifyItemChanged(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_AFC, this.mGC));
    }

    private void eaq() {
        ListItem listItem0 = this.mtw.TZ(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_DEWARPING, this.mGC));
        listItem0.setVisible(this.mGB);
        listItem0.mLe = !this.mGB || !this.mGA ? 0 : 1;
        this.mtw.notifyItemChanged(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_DEWARPING, this.mGC));
    }

    private void ear() {
        if((this.mGx) && KeyManager.getInstance() != null && !CommonUtil.isGD610Camera(this.keyIndex)) {
            this.setAFCEnable(UILibSharedPreferences.dt(this.getContext()));
        }
    }

    private void eas() {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.13 implements ActionCallback {
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.13() {
                DULCameraOtherSettingListView.this = dULCameraOtherSettingListView0;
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

    private void eat() {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.14 implements ActionCallback {
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.14(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void eau() {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.15 implements ActionCallback {
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.15(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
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

    private void eax() {
        UXSDKEventBus.getInstance().post(new CameraMfDemarcateEvent(true, this.keyIndex));
    }

    private void eay() {
    }

    private void eaz() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.mGp = this.getResources().obtainTypedArray(array.camera_anti_flicker_img_array);
        this.mGq = this.getResources().getStringArray(array.camera_file_index_name_array);
        this.mGy = UILibSharedPreferences.dt(context0);
    }

    private void jP(String s) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.18 implements SetCallback {
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.18(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                Toast.makeText(this.mGH.getContext(), this.mGH.getContext().getText(string.camera_create_folder_successed), 0).show();
            }
        }

    }

    private void setAFCEnable(boolean z) {
    }

    private void setOneKeySwitchUI(boolean z) {
    }

    private void wl(boolean z) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.2 implements SetCallback {
            final boolean dRl;
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.2(DULCameraOtherSettingListView dULCameraOtherSettingListView0, boolean z) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                DJILog.d("DULCameraOtherSettingListView", "Histogram enabled " + this.dRl + " successfully", new Object[0]);
            }
        }

    }

    private void wm(boolean z) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.3 implements Action1 {
            final boolean dRl;
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.3(DULCameraOtherSettingListView dULCameraOtherSettingListView0, boolean z) {
            }

            public void call(Boolean boolean0) {
                DULCameraOtherSettingListView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mGH, this.dRl);
                DULCameraOtherSettingListView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mGH);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.internal.camera.DULCameraOtherSettingListView.4 implements Action1 {
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.4() {
                DULCameraOtherSettingListView.this = dULCameraOtherSettingListView0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Throwable)object0));
            }

            public void call(Throwable throwable0) {
            }
        }

    }

    private void wn(boolean z) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.5 implements ActionCallback {
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.5(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void wo(boolean z) {
        if(KeyManager.getInstance() == null) {
            return;
        }
        KeyManager.getInstance().setValue(this.mFD, Boolean.valueOf(z), new SetCallback(z) {
            final boolean dRl;
            final DULCameraOtherSettingListView mGH;

            {
                DULCameraOtherSettingListView.this = dULCameraOtherSettingListView0;
                this.dRl = z;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                DULCameraOtherSettingListView.this.eag();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        });
    }

    private void wp(boolean z) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.7 implements SetCallback {
            final boolean dRl;
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.7(boolean z) {
                DULCameraOtherSettingListView.this = dULCameraOtherSettingListView0;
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

    private void wq(boolean z) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.8 implements SetCallback {
            final boolean dRl;
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.8(DULCameraOtherSettingListView dULCameraOtherSettingListView0, boolean z) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void wr(boolean z) {
        if(KeyManager.getInstance() == null) {
            return;
        }
        KeyManager.getInstance().setValue(this.mFH, Boolean.valueOf(z), new SetCallback(z) {
            final boolean dRl;
            final DULCameraOtherSettingListView mGH;

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        });
    }

    private void ws(boolean z) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.10 implements SetCallback {
            final boolean dRl;
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.10(DULCameraOtherSettingListView dULCameraOtherSettingListView0, boolean z) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {

                class dji.ui.internal.camera.DULCameraOtherSettingListView.10.1 implements Runnable {
                    final dji.ui.internal.camera.DULCameraOtherSettingListView.10 mGJ;

                    dji.ui.internal.camera.DULCameraOtherSettingListView.10.1() {
                        dji.ui.internal.camera.DULCameraOtherSettingListView.10.this = dULCameraOtherSettingListView$100;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                DJILog.d("DULCameraOtherSettingListView", "Camera watermark enabled " + this.dRl + " successfully", new Object[0]);
            }
        }

    }

    private void wt(boolean z) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.11 implements SetCallback {
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.11(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {

                class dji.ui.internal.camera.DULCameraOtherSettingListView.11.1 implements Runnable {
                    final dji.ui.internal.camera.DULCameraOtherSettingListView.11 mGK;

                    dji.ui.internal.camera.DULCameraOtherSettingListView.11.1() {
                        dji.ui.internal.camera.DULCameraOtherSettingListView.11.this = dULCameraOtherSettingListView$110;
                        super();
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

    private void wu(boolean z) {
    }

    private void wv(boolean z) {

        class dji.ui.internal.camera.DULCameraOtherSettingListView.12 implements SetCallback {
            final DULCameraOtherSettingListView mGH;

            dji.ui.internal.camera.DULCameraOtherSettingListView.12(DULCameraOtherSettingListView dULCameraOtherSettingListView0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }
}

