package dji.upgrade.internal.component;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.common.error.DJIError;
import dji.common.error.DJIInternalUpgradeError;
import dji.common.product.Model;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataUpgradeSelfRequest;
import dji.sdksharedlib.extension.CacheHelper;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeFirmwareListener;
import dji.upgrade.component.firmware.UpgradeMultiComponentsListener;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeFirmwareInformation;
import dji.upgrade.component.firmware.model.UpgradeFirmwareState;
import dji.upgrade.internal.csdk.CSDKManager;
import dji.upgrade.internal.csdk.upgradeadapter.UpgradeLogicAdapter;
import dji.upgrade.internal.csdk.upgradeadapter.model.DownloadProcessInformation;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentDynamicState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentProductType;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeStatePushComponentType;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeCheckInformation;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeProcessInformation;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradePushInformation;
import dji.upgrade.internal.model.CacheDeviceFirmwareCheckInfoImpl.Builder;
import dji.upgrade.internal.model.CacheDeviceFirmwareCheckInfoImpl;
import dji.upgrade.internal.model.FirmwareDownloadProgressImpl;
import dji.upgrade.internal.model.FirmwareUpgradeProgressImpl;
import dji.upgrade.internal.model.FirmwareUpgradeStateCheckInfoImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class UpgradeComponentImpl implements UpgradeComponent {
    private static final String TAG;
    private CompletionCallback completionCallback;
    private Handler handler;
    private CopyOnWriteArrayList listeners;
    private ComponentType ndF;
    protected UpgradeLogicAdapter ndG;
    private String ndH;
    private String ndI;
    private String ndJ;
    public String ndK;
    private List ndL;
    private CopyOnWriteArrayList ndM;
    private boolean ndN;
    private UpgradeFirmwareInformation ndO;
    private boolean ndP;
    private DataUpgradeSelfRequest ndQ;
    private static final int ndR;
    private static final int ndS;
    private static final int ndT;
    private static final int ndU;
    private static final int ndV;
    public UpgradeComponentProductType ndW;
    public UpgradeComponentDynamicState ndX;
    public int ndY;
    public FirmwareUpgradeStateCheckInfoImpl ndZ;
    public FirmwareDownloadProgressImpl nea;
    public FirmwareUpgradeProgressImpl neb;

    public UpgradeComponentImpl(ComponentType componentType0) {
    }

    private void IN() {
    }

    public void Kkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Kkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.upgrade.internal.component.UpgradeComponentImpl.5 implements CompletionCallbackWith {
            final UpgradeComponentImpl ned;
            final UpgradeComponentProductType nee;
            final CompletionCallback val$callback;

            dji.upgrade.internal.component.UpgradeComponentImpl.5(UpgradeComponentImpl upgradeComponentImpl0, CompletionCallback commonCallbacks$CompletionCallback0, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
            }

            public void Kkkk(String[] arr_s) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
                this.Kkkk(((String[])object0));
            }
        }

    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        UpgradeStatePushComponentType nativeObjects$UpgradeStatePushComponentType0 = this.efd();
        UpgradeLogicAdapter upgradeLogicAdapter0 = this.ndG;
        if(upgradeLogicAdapter0 != null) {
            upgradeLogicAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nativeObjects$UpgradeStatePushComponentType0, new CompletionCallbackWith(commonCallbacks$CompletionCallbackWith0, nativeObjects$UpgradeStatePushComponentType0) {
                final UpgradeComponentImpl ned;
                final UpgradeStatePushComponentType nei;
                final CompletionCallbackWith val$callback;

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeCheckInformation upgradeCheckInformation0) {

                    class dji.upgrade.internal.component.UpgradeComponentImpl.3.1 implements CompletionCallbackWith {
                        final UpgradeCheckInformation neg;
                        final CacheDeviceFirmwareCheckInfoImpl nej;
                        final dji.upgrade.internal.component.UpgradeComponentImpl.3 nek;

                        dji.upgrade.internal.component.UpgradeComponentImpl.3.1(dji.upgrade.internal.component.UpgradeComponentImpl.3 upgradeComponentImpl$30, UpgradeCheckInformation upgradeCheckInformation0, CacheDeviceFirmwareCheckInfoImpl cacheDeviceFirmwareCheckInfoImpl0) {
                        }

                        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeFirmwareInformation upgradeFirmwareInformation0) {
                        }

                        @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                        public void onFailure(DJIError dJIError0) {
                        }

                        @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                        public void onSuccess(Object object0) {
                        }
                    }

                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.upgrade.internal.component.UpgradeComponentImpl.6 implements CompletionCallbackWith {
            final UpgradeComponentImpl ned;
            final CompletionCallbackWith val$callback;

            dji.upgrade.internal.component.UpgradeComponentImpl.6(UpgradeComponentImpl upgradeComponentImpl0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.upgrade.internal.component.UpgradeComponentImpl.4 implements CompletionCallbackWithTwoParam {
            final UpgradeComponentImpl ned;
            final UpgradeComponentProductType nee;
            final CompletionCallbackWith val$callback;
            final String val$version;

            dji.upgrade.internal.component.UpgradeComponentImpl.4(UpgradeComponentImpl upgradeComponentImpl0, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            public void Xxx(String s, String s1) {

                class dji.upgrade.internal.component.UpgradeComponentImpl.4.1 implements CompletionCallbackWith {
                    final String nel;
                    final String nem;
                    final dji.upgrade.internal.component.UpgradeComponentImpl.4 nen;

                    dji.upgrade.internal.component.UpgradeComponentImpl.4.1(dji.upgrade.internal.component.UpgradeComponentImpl.4 upgradeComponentImpl$40, String s, String s1) {
                    }

                    public void Illllllllllllllllll(Long long0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onFailure(DJIError dJIError0) {
                        CSDKManager.LOGE("fetchFirmwareInformation", "fetchFirmwareReleaseFileSize failure:" + dJIError0.getErrorCode() + "product is:" + this.nen.nee);
                        if(this.nen.val$callback != null) {
                            this.nen.val$callback.onFailure(dJIError0);
                        }
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onSuccess(Object object0) {
                        this.Illllllllllllllllll(((Long)object0));
                    }
                }

            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
            public void onSuccess(Object object0, Object object1) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeCheckInformation upgradeCheckInformation0) {
        this.ndJ = upgradeCheckInformation0.eeB();
        FirmwareUpgradeStateCheckInfoImpl firmwareUpgradeStateCheckInfoImpl0 = new FirmwareUpgradeStateCheckInfoImpl(UpgradeFirmwareState.getUpgradeFirmwareState(upgradeCheckInformation0.efJ(), upgradeCheckInformation0.efK()), upgradeCheckInformation0.getError());
        CSDKManager.LOGD("updateCacheDeviceCheckInfo", "current firmware check info:" + firmwareUpgradeStateCheckInfoImpl0.toString() + "--pre firmware check info:" + this.ndZ.toString() + "--component type:" + this.ndF);
        if(firmwareUpgradeStateCheckInfoImpl0.equals(this.ndZ)) {
            return;
        }
        this.ndZ = firmwareUpgradeStateCheckInfoImpl0;
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.upgrade.internal.component.UpgradeComponentImpl.2 implements CompletionCallbackWith {
            final UpgradeComponentImpl ned;
            final UpgradeComponentProductType nee;
            final FirmwareUpgradeStateCheckInfoImpl nef;
            final CompletionCallback val$callback;

            dji.upgrade.internal.component.UpgradeComponentImpl.2(UpgradeComponentImpl upgradeComponentImpl0, CompletionCallback commonCallbacks$CompletionCallback0, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, FirmwareUpgradeStateCheckInfoImpl firmwareUpgradeStateCheckInfoImpl0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeCheckInformation upgradeCheckInformation0) {

                class dji.upgrade.internal.component.UpgradeComponentImpl.2.1 implements CompletionCallbackWith {
                    final UpgradeCheckInformation neg;
                    final dji.upgrade.internal.component.UpgradeComponentImpl.2 neh;

                    dji.upgrade.internal.component.UpgradeComponentImpl.2.1(dji.upgrade.internal.component.UpgradeComponentImpl.2 upgradeComponentImpl$20, UpgradeCheckInformation upgradeCheckInformation0) {
                    }

                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeFirmwareInformation upgradeFirmwareInformation0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private CacheDeviceFirmwareCheckInfoImpl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeCheckInformation upgradeCheckInformation0) {
        UpgradeFirmwareState upgradeFirmwareState0 = UpgradeFirmwareState.getUpgradeFirmwareState(upgradeCheckInformation0.efJ(), upgradeCheckInformation0.efK());
        DJIError dJIError0 = upgradeCheckInformation0.getError();
        Model model0 = upgradeCheckInformation0.bNK();
        String s = upgradeCheckInformation0.eeB();
        String s1 = upgradeCheckInformation0.dGc();
        String s2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeCheckInformation0.efL());
        return new Builder().Cr(s1).IIllllllll(model0).Kkkkkk(dJIError0).Cp(s2).Cq(s).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeFirmwareState0).egd();
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        UpgradeLogicAdapter upgradeLogicAdapter0 = this.ndG;
        if(upgradeLogicAdapter0 != null) {
            upgradeLogicAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMultiComponentsListener upgradeMultiComponentsListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0, UpgradeCheckInformation upgradeCheckInformation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeCheckInformation upgradeCheckInformation0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMultiComponentsListener upgradeMultiComponentsListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadProcessInformation downloadProcessInformation0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeProcessInformation upgradeProcessInformation0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradePushInformation upgradePushInformation0) {
    }

    static CompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0) {
    }

    static CacheDeviceFirmwareCheckInfoImpl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0, UpgradeCheckInformation upgradeCheckInformation0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgressImpl firmwareDownloadProgressImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgressImpl firmwareUpgradeProgressImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfoImpl firmwareUpgradeStateCheckInfoImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0, boolean z) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0 = this.efb();
        if(nativeObjects$UpgradeComponentProductType0 == UpgradeComponentProductType.Unknown) {
            if(commonCallbacks$CompletionCallback0 != null) {
                commonCallbacks$CompletionCallback0.onResult(DJIInternalUpgradeError.UPGRADE_COMPONENT_NOT_RECOGNISED);
            }
            return;
        }
        UpgradeLogicAdapter upgradeLogicAdapter0 = this.ndG;
        if(upgradeLogicAdapter0 != null) {
            upgradeLogicAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nativeObjects$UpgradeComponentProductType0, this.ndY, new -..Lambda.UpgradeComponentImpl.LDcIWLg5BKBbhAQt5RP5oMravFI(this, commonCallbacks$CompletionCallback0));
        }
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeFirmwareListener upgradeFirmwareListener0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static CompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static UpgradeFirmwareInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0, UpgradeFirmwareInformation upgradeFirmwareInformation0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0) {
        upgradeComponentImpl0.eeZ();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0, UpgradeCheckInformation upgradeCheckInformation0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0, FirmwareUpgradeStateCheckInfoImpl firmwareUpgradeStateCheckInfoImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentImpl upgradeComponentImpl0, boolean z) {
        upgradeComponentImpl0.ndN = z;
        return z;
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeFirmwareListener upgradeFirmwareListener0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void aSU() {

        class dji.upgrade.internal.component.UpgradeComponentImpl.8 extends Handler {
            final UpgradeComponentImpl ned;

            dji.upgrade.internal.component.UpgradeComponentImpl.8(Looper looper0) {
                UpgradeComponentImpl.this = upgradeComponentImpl0;
                super(looper0);
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public FirmwareUpgradeStateCheckInfo aia() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public DJIError bKW() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public int bKX() {
    }

    public void destroy() {
    }

    public void eeW() {

        class dji.upgrade.internal.component.UpgradeComponentImpl.1 implements CompletionCallbackWith {
            final UpgradeCheckInformation nec;
            final UpgradeComponentImpl ned;

            dji.upgrade.internal.component.UpgradeComponentImpl.1(UpgradeComponentImpl upgradeComponentImpl0, UpgradeCheckInformation upgradeCheckInformation0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeFirmwareInformation upgradeFirmwareInformation0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    public void eeX() {
    }

    private boolean eeY() {
        if(CacheHelper.toBool(CacheHelper.AG("AreMotorsOn"))) {
            return false;
        }
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        return productType0 != ProductType.WM230 && productType0 != ProductType.KumquatX || !DJIUSBWifiSwitchManager.getInstance().diH();
    }

    private void eeZ() {

        class dji.upgrade.internal.component.UpgradeComponentImpl.7 implements CompletionCallbackWith {
            final UpgradeComponentImpl ned;

            dji.upgrade.internal.component.UpgradeComponentImpl.7(UpgradeComponentImpl upgradeComponentImpl0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            public void onSuccess(Boolean boolean0) {
                UpgradeComponentImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ned, boolean0.booleanValue());
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public void eel() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public String eem() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public UpgradeFirmwareInformation een() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public String eeo() {
        return this.ndK;
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public List eep() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public String eeq() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public String eer() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public boolean ees() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public ComponentType eet() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeComponent
    public int eeu() {
    }

    private UpgradeComponentProductType efa() {
    }

    private UpgradeComponentProductType efb() {
    }

    private DeviceType efc() {
    }

    private UpgradeStatePushComponentType efd() {
        if(this.ndF == ComponentType.AIRCRAFT) {
            return UpgradeStatePushComponentType.Aircraft;
        }
        return this.ndF == ComponentType.REMOTE_CONTROLLER ? UpgradeStatePushComponentType.RC : UpgradeStatePushComponentType.Unknown;
    }

    public void init() {
    }

    public static void lambda$Ijh7paMkgUsvZL6GlUMZjZbQX80(UpgradeComponentImpl upgradeComponentImpl0, String s, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public static void lambda$LDcIWLg5BKBbhAQt5RP5oMravFI(UpgradeComponentImpl upgradeComponentImpl0, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
        upgradeComponentImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, dJIError0);
    }

    public static void lambda$M3xcaIXeLPZfE3zCq4t4T3G429E(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public static void lambda$YUD8EwRlSf9w71Olhj32a-29R6M(UpgradeComponentImpl upgradeComponentImpl0, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
        upgradeComponentImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, dJIError0);
    }

    public static void lambda$srC8bEiSL7kKweQ_mfbvWVZUfug(UpgradeComponentImpl upgradeComponentImpl0, String s, CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
        upgradeComponentImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, commonCallbacks$CompletionCallback0, dJIError0);
    }

    public void onEvent3BackgroundThread(DataUpgradeSelfRequest dataUpgradeSelfRequest0) {
    }

    private void wV(boolean z) {
    }

    class dji.upgrade.internal.component.UpgradeComponentImpl.9 {
        static final int[] gCH;

        static {
        }
    }

}

