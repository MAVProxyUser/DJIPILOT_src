package dji.upgrade.internal.csdk.upgradeadapter;

import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.log.DJILog;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeMultiComponentsListener;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeMultiComponentsCallbacks.UpgradeTotalDownloadProgressCallback;
import dji.upgrade.component.firmware.model.UpgradeMultiComponentsCallbacks.UpgradeTotalStateCallback;
import dji.upgrade.component.firmware.model.UpgradeMultiComponentsCallbacks.UpgradeTotalUpgradeProgressCallback;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.NativeCompletionCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;

public class UpgradeMultiComponentsLogicAdapter {
    private static final int SUCCESS;
    private static final String TAG;
    private static final String nep;
    private ArrayList nfG;
    private HashMap nfH;
    private UpgradeTotalStateCallback nfI;
    private UpgradeTotalUpgradeProgressCallback nfJ;
    private UpgradeTotalDownloadProgressCallback nfK;
    private boolean nfL;
    private UpgradeMultiComponentsListener nfM;

    public void Kkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Kkkkkkkkkkk(ArrayList arrayList0) {
    }

    public void Kkkkkkkkkkkk(ArrayList arrayList0) {
    }

    static UpgradeTotalDownloadProgressCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMultiComponentsLogicAdapter upgradeMultiComponentsLogicAdapter0) {
    }

    static HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMultiComponentsLogicAdapter upgradeMultiComponentsLogicAdapter0) {
        return upgradeMultiComponentsLogicAdapter0.nfH;
    }

    static UpgradeTotalUpgradeProgressCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMultiComponentsLogicAdapter upgradeMultiComponentsLogicAdapter0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, Integer integer0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMultiComponentsLogicAdapter upgradeMultiComponentsLogicAdapter0) {
        return upgradeMultiComponentsLogicAdapter0.nfG;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, Integer integer0) {
    }

    static UpgradeTotalStateCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMultiComponentsLogicAdapter upgradeMultiComponentsLogicAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTotalDownloadProgressCallback upgradeMultiComponentsCallbacks$UpgradeTotalDownloadProgressCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTotalStateCallback upgradeMultiComponentsCallbacks$UpgradeTotalStateCallback0) {
        this.nfI = upgradeMultiComponentsCallbacks$UpgradeTotalStateCallback0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTotalUpgradeProgressCallback upgradeMultiComponentsCallbacks$UpgradeTotalUpgradeProgressCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, boolean z) {
        this.nfH.clear();
        for(Object object0: map0.entrySet()) {
            this.nfH.put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
        }
        DJILog.d("MultiLogicAdapter", "configComponetsNeedUpgrade: componentsNeedUpgrade size = " + this.nfH.size(), new Object[0]);
        this.nfL = z;
    }

    public static void lambda$hMfJ3EC7QVwVeEdPXD8xaOnJqgw(CompletionCallback commonCallbacks$CompletionCallback0, Integer integer0) {
    }

    public static void lambda$i8YwdHmLMMN59mVsABdjlkYF2pk(CompletionCallback commonCallbacks$CompletionCallback0, Integer integer0) {
        UpgradeMultiComponentsLogicAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, integer0);
    }

    private native void startUpgradeMultiComponents(String[] arg1, NativeCompletionCallback arg2, boolean arg3) {
    }

    private native void startUpgradeMultiComponentsWithVersion(String[] arg1, NativeCompletionCallback arg2, boolean arg3) {
    }

    class dji.upgrade.internal.csdk.upgradeadapter.UpgradeMultiComponentsLogicAdapter.2 {
        static final int[] cQP;

        static {
        }
    }


    class dji.upgrade.internal.csdk.upgradeadapter.UpgradeMultiComponentsLogicAdapter.1 implements UpgradeMultiComponentsListener {
        final UpgradeMultiComponentsLogicAdapter nfN;

        dji.upgrade.internal.csdk.upgradeadapter.UpgradeMultiComponentsLogicAdapter.1(UpgradeMultiComponentsLogicAdapter upgradeMultiComponentsLogicAdapter0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeMultiComponentsListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeMultiComponentsListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeMultiComponentsListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }
    }

}

