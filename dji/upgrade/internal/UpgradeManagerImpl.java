package dji.upgrade.internal;

import android.content.Context;
import dji.midware.upgradeComponent.DJIUpgradeComponent;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.upgrade.UpgradeManager;
import dji.upgrade.UpgradeManagerDynamicComponentListener;
import dji.upgrade.component.database.DatabaseUpgradeComponent;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeExternalComponents;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState;
import dji.upgrade.component.firmware.model.FirmwareUpgradingProcessState;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;
import dji.upgrade.component.firmware.model.UpgradeFirmwareState;
import dji.upgrade.internal.component.BattteryBoxUpgradeComponentImpl;
import dji.upgrade.internal.component.DatabaseUpgradeComponentImpl;
import dji.upgrade.internal.component.UpgradeComponentImpl;
import dji.upgrade.internal.component.UpgradeExternalComponentsImpl;
import dji.upgrade.internal.component.UpgradeMultiComponentsImpl;
import dji.upgrade.internal.csdk.CSDKManager;
import dji.upgrade.internal.csdk.upgradeadapter.model.DownloadProcessInformation;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.ComponentVersionFetchState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.FirmwareDownloadProcessState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentDynamicState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentProductType;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeProcessState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeStatePushComponentType;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeCheckInformation;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeComponentChangeInfomation;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeProcessInformation;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradePushInformation;
import dji.upgrade.internal.model.InternalUpgradeComponentType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class UpgradeManagerImpl implements DJIParamAccessListener, UpgradeManager {
    static class SingletonHolder {
        private static final UpgradeManagerImpl ndm;

        static {
        }

        static UpgradeManagerImpl eeO() {
        }
    }

    private static final String TAG;
    private boolean isInitialized;
    private CompositeDisposable lWq;
    private CopyOnWriteArrayList listeners;
    private Context mContext;
    private UpgradeComponentImpl ncX;
    private UpgradeComponentImpl ncY;
    private UpgradeMultiComponentsImpl ncZ;
    private UpgradeExternalComponentsImpl nda;
    private DatabaseUpgradeComponentImpl ndb;
    private Observable ndc;
    private Observable ndd;
    private Observable nde;
    private Observable ndf;
    private Observable ndg;
    private Observable ndh;
    private UpgradeComponentProductType ndi;
    private UpgradeComponentProductType ndj;
    private CopyOnWriteArrayList ndk;

    private UpgradeManagerImpl() {
    }

    UpgradeManagerImpl(dji.upgrade.internal.UpgradeManagerImpl.1 upgradeManagerImpl$10) {
    }

    private void Kkkkkkkkkkkkkk(ArrayList arrayList0) throws Exception {
        this.Kkkkkkkkkkkkkkk(arrayList0);
    }

    private void Kkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
    }

    @Override  // dji.upgrade.UpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeManagerDynamicComponentListener upgradeManagerDynamicComponentListener0) {
    }

    @Override  // dji.upgrade.UpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeManagerDynamicComponentListener upgradeManagerDynamicComponentListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadProcessInformation downloadProcessInformation0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeCheckInformation upgradeCheckInformation0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeCheckInformation0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeCheckInformation0.efK(), upgradeCheckInformation0.efL());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeProcessInformation upgradeProcessInformation0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradePushInformation upgradePushInformation0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradePushInformation0);
    }

    private ComponentType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeStatePushComponentType nativeObjects$UpgradeStatePushComponentType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadProcessInformation downloadProcessInformation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentVersionFetchState nativeObjects$ComponentVersionFetchState0, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProcessState nativeObjects$FirmwareDownloadProcessState0, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0, int v) {
        this.nda.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nativeObjects$UpgradeComponentProductType0, upgradeDynamicComponentChangeState0);
        ComponentType componentType0 = InternalUpgradeComponentType.Wa(UpgradeComponentProductType.getUpgradeComponentTypeIntValue(nativeObjects$UpgradeComponentProductType0));
        if(upgradeDynamicComponentChangeState0 == UpgradeDynamicComponentChangeState.ADD) {
            if(nativeObjects$UpgradeComponentProductType0 == UpgradeComponentProductType.BatteryBoxPM430) {
                BattteryBoxUpgradeComponentImpl battteryBoxUpgradeComponentImpl0 = new BattteryBoxUpgradeComponentImpl();
                battteryBoxUpgradeComponentImpl0.init();
                battteryBoxUpgradeComponentImpl0.ndW = nativeObjects$UpgradeComponentProductType0;
                battteryBoxUpgradeComponentImpl0.ndX = UpgradeComponentDynamicState.Normal;
                battteryBoxUpgradeComponentImpl0.ndY = v;
                this.ndk.add(battteryBoxUpgradeComponentImpl0);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(battteryBoxUpgradeComponentImpl0, upgradeDynamicComponentChangeState0);
                return;
            }
            UpgradeComponentImpl upgradeComponentImpl0 = new UpgradeComponentImpl(componentType0);
            upgradeComponentImpl0.init();
            upgradeComponentImpl0.ndW = nativeObjects$UpgradeComponentProductType0;
            upgradeComponentImpl0.ndX = UpgradeComponentDynamicState.Normal;
            upgradeComponentImpl0.ndY = v;
            this.ndk.add(upgradeComponentImpl0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponentImpl0, upgradeDynamicComponentChangeState0);
            return;
        }
        if(upgradeDynamicComponentChangeState0 == UpgradeDynamicComponentChangeState.REMOVE) {
            for(Object object0: this.ndk) {
                UpgradeComponentImpl upgradeComponentImpl1 = (UpgradeComponentImpl)object0;
                int v1 = 1;
                int v2 = upgradeComponentImpl1.ndW == nativeObjects$UpgradeComponentProductType0 ? 1 : 0;
                if(upgradeComponentImpl1.ndY != v) {
                    v1 = 0;
                }
                if((v2 & v1) == 0) {
                    continue;
                }
                CSDKManager.LOGD("UpgradeManager", "Remove component = " + upgradeComponentImpl1.ndW.toString() + " , check state = " + upgradeComponentImpl1.ndZ.eez().toString() + " , download state = " + upgradeComponentImpl1.nea.eeC().toString() + " , upgrade state = " + upgradeComponentImpl1.neb.eeG().toString());
                if(upgradeComponentImpl1.ndZ.eez() != UpgradeFirmwareState.CHECKING && upgradeComponentImpl1.nea.eeC() != FirmwareDownloadingProcessState.DOWNLOADING && upgradeComponentImpl1.neb.eeG() != FirmwareUpgradingProcessState.TRANSFERRING && upgradeComponentImpl1.neb.eeG() != FirmwareUpgradingProcessState.UPGRADING) {
                    upgradeComponentImpl1.destroy();
                    this.ndk.remove(upgradeComponentImpl1);
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponentImpl1, UpgradeDynamicComponentChangeState.REMOVE);
                    continue;
                }
                upgradeComponentImpl1.ndX = UpgradeComponentDynamicState.Removed;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeProcessState nativeObjects$UpgradeProcessState0, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeCheckInformation upgradeCheckInformation0) {
        Iterator iterator0 = this.ndk.iterator();
        int v = 0;
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            UpgradeComponentImpl upgradeComponentImpl0 = (UpgradeComponentImpl)object0;
            if(upgradeComponentImpl0.ndW != upgradeCheckInformation0.efL() || upgradeComponentImpl0.ndY != upgradeCheckInformation0.efM()) {
                continue;
            }
            upgradeComponentImpl0.eeW();
            v = 1;
        }
        this.nda.eeW();
        if(v == 1) {
            return;
        }
        this.ncX.eeW();
        this.ncY.eeW();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentChangeInfomation upgradeComponentChangeInfomation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeProcessInformation upgradeProcessInformation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradePushInformation upgradePushInformation0) {
    }

    @Override  // dji.upgrade.UpgradeManager
    public void acY() {
    }

    @Override  // dji.upgrade.UpgradeManager
    public DatabaseUpgradeComponent acZ() {
    }

    private void bindData() {
    }

    public boolean dv(Context context0) {
    }

    @Override  // dji.upgrade.UpgradeManager
    public UpgradeComponent edS() {
    }

    @Override  // dji.upgrade.UpgradeManager
    public UpgradeComponent edT() {
    }

    @Override  // dji.upgrade.UpgradeManager
    public ArrayList edU() {
    }

    @Override  // dji.upgrade.UpgradeManager
    public UpgradeMultiComponents edV() {
    }

    @Override  // dji.upgrade.UpgradeManager
    public UpgradeExternalComponents edW() {
    }

    @Override  // dji.upgrade.UpgradeManager
    public long edX() {
    }

    @Override  // dji.upgrade.UpgradeManager
    public void edY() {
    }

    public boolean eeJ() {
        synchronized(this) {
            if(!this.isInitialized) {
                return false;
            }
            goto label_4;
        }
        return false;
        try {
        label_4:
            CSDKManager.getInstance().destroy();
            this.unBindData();
            this.ncX.destroy();
            this.ncY.destroy();
            this.ndb.destroy();
            this.mContext = null;
            this.isInitialized = false;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return true;
    }

    public UpgradeComponentProductType eeK() {
    }

    public UpgradeComponentProductType eeL() {
        return this.ndj;
    }

    private void eeM() {
    }

    private void eeN() {
    }

    public static UpgradeManagerImpl getInstance() {
    }

    public static void lambda$Bw8TxYfrCn7Y9rIBQzBIhVn6QME(UpgradeManagerImpl upgradeManagerImpl0, DownloadProcessInformation downloadProcessInformation0) {
    }

    public static void lambda$QzQoP82QIa9r1C7a-54_QDr5S7s(UpgradeManagerImpl upgradeManagerImpl0, UpgradeCheckInformation upgradeCheckInformation0) {
    }

    public static void lambda$fEUj44YXUmygR7Rf4ojBGjW3p1w(UpgradeManagerImpl upgradeManagerImpl0, ArrayList arrayList0) {
    }

    public static void lambda$kNrBGRJWaEni5emV5Zpn1f1ZeDQ(UpgradeManagerImpl upgradeManagerImpl0, UpgradeProcessInformation upgradeProcessInformation0) {
    }

    public static void lambda$qvq7NyXnUYdM_z-hCdDCUd8msGc(UpgradeManagerImpl upgradeManagerImpl0, UpgradeComponentChangeInfomation upgradeComponentChangeInfomation0) {
    }

    public void onEvent3BackgroundThread(DJIUpgradeComponent dJIUpgradeComponent0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void unBindData() {
        this.lWq.dispose();
        DJIEventBusUtil.fj(this);
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    class dji.upgrade.internal.UpgradeManagerImpl.1 {
        static final int[] ndl;

        static {
            dji.upgrade.internal.UpgradeManagerImpl.1.ndl = new int[UpgradeStatePushComponentType.values().length];
            try {
                dji.upgrade.internal.UpgradeManagerImpl.1.ndl[UpgradeStatePushComponentType.RC.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.UpgradeManagerImpl.1.ndl[UpgradeStatePushComponentType.Aircraft.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.UpgradeManagerImpl.1.ndl[UpgradeStatePushComponentType.Camera.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.UpgradeManagerImpl.1.ndl[UpgradeStatePushComponentType.BatteryBox.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.upgrade.internal.UpgradeManagerImpl.1.ndl[UpgradeStatePushComponentType.Gimbal.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

