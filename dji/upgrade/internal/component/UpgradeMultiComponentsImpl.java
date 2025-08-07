package dji.upgrade.internal.component;

import dji.common.error.DJIError;
import dji.common.error.DJIInternalUpgradeError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import dji.upgrade.component.firmware.UpgradeMultiComponentsListener;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.FirmwareUpgradingProcessState;
import dji.upgrade.internal.UpgradeManagerImpl;
import dji.upgrade.internal.csdk.upgradeadapter.UpgradeMultiComponentsLogicAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class UpgradeMultiComponentsImpl implements UpgradeMultiComponents {
    private static final String TAG;
    private CopyOnWriteArrayList listeners;
    private static final String nep;
    private HashMap neq;
    private ArrayList ner;
    private UpgradeMultiComponentsLogicAdapter nes;
    private CompletionCallback net;
    private int neu;

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public boolean Kkkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public boolean Kkkkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public boolean Wwwwwwwwww(HashMap hashMap0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public boolean Wwwwwwwwwww(HashMap hashMap0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.ner.size() == 0) {
            if(commonCallbacks$CompletionCallback0 != null) {
                commonCallbacks$CompletionCallback0.onResult(DJIInternalUpgradeError.MULTI_COMPONENTS_NO_COMPONENT);
            }
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(0, commonCallbacks$CompletionCallback0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.neq.size() == 0) {
            if(commonCallbacks$CompletionCallback0 != null) {
                commonCallbacks$CompletionCallback0.onResult(DJIInternalUpgradeError.MULTI_COMPONENTS_NO_COMPONENT);
            }
            return;
        }
        ((UpgradeComponentImpl)new ArrayList(this.neq.keySet()).get(0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMultiComponentsListener upgradeMultiComponentsListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, int v, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0, FirmwareDownloadingProcessState firmwareDownloadingProcessState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0, FirmwareUpgradingProcessState firmwareUpgradingProcessState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadingProcessState firmwareDownloadingProcessState0) {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeMultiComponentsListener upgradeMultiComponentsListener0) {
    }

    private void bindData() {
    }

    public void destroy() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public ArrayList eev() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public boolean eew() {
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public boolean eex() {
        this.neq.clear();
        for(Object object0: UpgradeManagerImpl.getInstance().edU()) {
            this.neq.put(((UpgradeComponentImpl)(((UpgradeComponent)object0))), "LAST_VERSION");
        }
        return this.wW(true);
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponents
    public void eey() {
    }

    public void init() {
    }

    public static void lambda$FBFmccbkyQOaAeYaJjDw58yWA0o(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public static void lambda$S_dYBDyNvDWeC7OSqoaTGKSCaLE(UpgradeMultiComponentsImpl upgradeMultiComponentsImpl0, UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0, FirmwareUpgradingProcessState firmwareUpgradingProcessState0) {
    }

    public static void lambda$oGXVpqHPnkwRNDD7nAFuZvt-yKE(UpgradeMultiComponentsImpl upgradeMultiComponentsImpl0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    public static void lambda$v_mhv-W1TsMbOK1Fx5C7VBBbJ7Q(UpgradeMultiComponentsImpl upgradeMultiComponentsImpl0, CompletionCallback commonCallbacks$CompletionCallback0, int v, DJIError dJIError0) {
        upgradeMultiComponentsImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, v, dJIError0);
    }

    private boolean wW(boolean z) {
    }
}

