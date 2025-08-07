package dji.upgrade.internal.csdk.upgradeadapter;

import android.content.Context;
import dji.midware.data.config.P3.Ccode;
import dji.midware.link.DJILinkModeController.LinkModeSwitchCallBack;
import dji.midware.link.DJILinkModeController;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableEmitter;
import dji.thirdparty.io.reactivex.ObservableOnSubscribe;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.ComponentVersionCheckHandle;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.DataLinkReverseCallbackHandle;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.DownloadProcessCallbackHandle;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentCallbackHandle;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeProcessCallbackHandle;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradePushStateCallbackHandle;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeSubModulesProcessCallbackHandle;
import java.io.File;

public class UpgradeAdapterManager {
    private static final String TAG;
    private Context mContext;
    private UpgradeLogicAdapter ndG;
    private DJILinkModeController neU;
    private ComponentVersionCheckHandle neV;
    private UpgradeProcessCallbackHandle neW;
    private UpgradeSubModulesProcessCallbackHandle neX;
    private DownloadProcessCallbackHandle neY;
    private UpgradePushStateCallbackHandle neZ;
    private UpgradeComponentCallbackHandle nfa;
    private DataLinkReverseCallbackHandle nfb;

    private boolean Cl(String s) {
    }

    private boolean Illlllllllllll(File file0) {
        if(file0 != null && (file0.exists()) && (file0.isDirectory())) {
            File[] arr_file = file0.listFiles();
            if(arr_file != null) {
                for(int v = 0; v < arr_file.length; ++v) {
                    File file1 = arr_file[v];
                    if(file1.isFile()) {
                        file1.delete();
                    }
                    else if(file1.isDirectory()) {
                        this.Illlllllllllll(file1);
                    }
                }
            }
            file0.delete();
            return true;
        }
        return false;
    }

    private long Www(File file0) {
    }

    static DJILinkModeController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeAdapterManager upgradeAdapterManager0) {
        return upgradeAdapterManager0.neU;
    }

    static LinkModeSwitchCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeAdapterManager upgradeAdapterManager0, long v) {
        return upgradeAdapterManager0.getLinkModeSwitchCallBack(v);
    }

    static UpgradeLogicAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeAdapterManager upgradeAdapterManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeAdapterManager upgradeAdapterManager0, long v, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeAdapterManager upgradeAdapterManager0, File file0) {
    }

    public static native void addUpgradeDebugMode(int arg0) {
    }

    private void bindData() {
    }

    private native void dataLinkReverseCallback(long arg1, boolean arg2) {
    }

    public void destroy() {
    }

    public static String dw(Context context0) {
    }

    public UpgradeLogicAdapter efl() {
        return this.ndG;
    }

    public Observable efm() {

        class dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.9 implements ObservableOnSubscribe {
            final UpgradeAdapterManager nfc;

            dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.9(UpgradeAdapterManager upgradeAdapterManager0) {
            }

            @Override  // dji.thirdparty.io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    public long efn() {
    }

    private LinkModeSwitchCallBack getLinkModeSwitchCallBack(long v) {

        class dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.8 extends LinkModeSwitchCallBack {
            final UpgradeAdapterManager nfc;
            final long val$callbackPtr;

            dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.8(long v) {
                UpgradeAdapterManager.this = upgradeAdapterManager0;
                this.val$callbackPtr = v;
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void init(Context context0) {
    }

    private native void initialize() {
    }

    private native void setComponentVersionCheckStateCallback(ComponentVersionCheckHandle arg1) {
    }

    private native void setDownloadStateObserver(DownloadProcessCallbackHandle arg1) {
    }

    private native void setFirmwareStoreDirectory(String arg1) {
    }

    public static native void setIsInternalUpgradeMode(boolean arg0) {
    }

    private native void setSDRLinkReverseHandle(DataLinkReverseCallbackHandle arg1) {
    }

    private native void setUpgradeComponentObserver(UpgradeComponentCallbackHandle arg1) {
    }

    private native void setUpgradePushStateObserver(UpgradePushStateCallbackHandle arg1) {
    }

    private native void setUpgradeStateObserver(UpgradeProcessCallbackHandle arg1) {
    }

    private native void setUpgradeSubModulesStateObserver(UpgradeSubModulesProcessCallbackHandle arg1) {
    }

    private void unBindData() {
    }

    private native void unInitialize() {
    }

    class dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.1 implements ComponentVersionCheckHandle {
        final UpgradeAdapterManager nfc;

        dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.1(UpgradeAdapterManager upgradeAdapterManager0) {
        }

        @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$ComponentVersionCheckHandle
        public void onCallback(long v, int v1, int v2, int v3, String s, String s1, int v4, int v5) {
        }
    }


    class dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.2 implements UpgradeProcessCallbackHandle {
        final UpgradeAdapterManager nfc;

        dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.2() {
            UpgradeAdapterManager.this = upgradeAdapterManager0;
            super();
        }

        @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$UpgradeProcessCallbackHandle
        public void onCallback(long v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, float f, float f1, int v8) {
        }
    }


    class dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.3 implements UpgradeSubModulesProcessCallbackHandle {
        final UpgradeAdapterManager nfc;

        dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.3(UpgradeAdapterManager upgradeAdapterManager0) {
        }

        @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$UpgradeSubModulesProcessCallbackHandle
        public void onCallback(long v, int v1, int v2, String[] arr_s) {
        }
    }


    class dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.4 implements DownloadProcessCallbackHandle {
        final UpgradeAdapterManager nfc;

        dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.4(UpgradeAdapterManager upgradeAdapterManager0) {
        }

        @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$DownloadProcessCallbackHandle
        public void onCallback(int v, int v1, float f, int v2) {
        }
    }


    class dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.5 implements UpgradePushStateCallbackHandle {
        final UpgradeAdapterManager nfc;

        dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.5() {
            UpgradeAdapterManager.this = upgradeAdapterManager0;
            super();
        }

        @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$UpgradePushStateCallbackHandle
        public void onCallback(long v, int v1, int v2, int v3, int v4, float f) {
            if(UpgradeAdapterManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeAdapterManager.this) != null) {
                UpgradeAdapterManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeAdapterManager.this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, v2, v3, v4, f);
            }
        }
    }


    class dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.6 implements UpgradeComponentCallbackHandle {
        final UpgradeAdapterManager nfc;

        dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.6() {
            UpgradeAdapterManager.this = upgradeAdapterManager0;
            super();
        }

        @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$UpgradeComponentCallbackHandle
        public void onCallback(long v, int v1, int v2, int v3) {
        }
    }


    class dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.7 implements DataLinkReverseCallbackHandle {
        final UpgradeAdapterManager nfc;

        dji.upgrade.internal.csdk.upgradeadapter.UpgradeAdapterManager.7() {
            UpgradeAdapterManager.this = upgradeAdapterManager0;
            super();
        }

        @Override  // dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects$DataLinkReverseCallbackHandle
        public void onCallback(boolean z, long v) {
        }
    }

}

