package com.dji.industry.pilot.upgrade2.controller;

import com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter;
import com.dji.industry.pilot.upgrade2.model.UpgradeMultiComponentsListenerAdapter;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import java.util.ArrayList;
import java.util.List;

class UpgradeComponentAdapter {
    public interface UpgradeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent arg1, FirmwareDownloadProgress arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent arg1, FirmwareUpgradeProgress arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent arg1, ArrayList arg2);
    }

    private static final String TAG;
    private UpgradeComponent cQQ;
    private List gAa;
    private final Object gAb;
    private boolean gAc;
    private UpgradeFirmwareListenerAdapter gAd;
    private UpgradeMultiComponentsListenerAdapter gAe;
    private UpgradeMultiComponents gzM;

    static {
    }

    public UpgradeComponentAdapter(UpgradeComponent upgradeComponent0) {
    }

    public UpgradeComponentAdapter(UpgradeMultiComponents upgradeMultiComponents0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        UpgradeMultiComponents upgradeMultiComponents0 = this.gzM;
        if(upgradeMultiComponents0 != null) {
            upgradeMultiComponents0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
            return;
        }
        UpgradeComponent upgradeComponent0 = this.cQQ;
        if(upgradeComponent0 != null) {
            upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
        UpgradeMultiComponents upgradeMultiComponents0 = this.gzM;
        if(upgradeMultiComponents0 != null) {
            upgradeMultiComponents0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
            return;
        }
        UpgradeComponent upgradeComponent0 = this.cQQ;
        if(upgradeComponent0 != null) {
            upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
            return;
        }
        UpgradeLog.LOGE("UpgradeComponentAdapter", "No internal component available");
        commonCallbacks$CompletionCallback0.onResult(DJIError.COMMON_EXECUTION_FAILED);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, ArrayList arrayList0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeListener upgradeComponentAdapter$UpgradeListener0) {
        Object object0 = this.gAb;
        synchronized(object0) {
            this.gAa.remove(upgradeComponentAdapter$UpgradeListener0);
            if(this.gAa.size() == 0) {
                this.bLd();
            }
            return;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static UpgradeComponent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentAdapter upgradeComponentAdapter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentAdapter upgradeComponentAdapter0, UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentAdapter upgradeComponentAdapter0, UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        upgradeComponentAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0, firmwareUpgradeProgress0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentAdapter upgradeComponentAdapter0, UpgradeComponent upgradeComponent0, ArrayList arrayList0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentAdapter upgradeComponentAdapter0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeListener upgradeComponentAdapter$UpgradeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void bLc() {
    }

    private void bLd() {
        this.gAc = false;
        UpgradeMultiComponents upgradeMultiComponents0 = this.gzM;
        if(upgradeMultiComponents0 != null) {
            upgradeMultiComponents0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gAe);
            return;
        }
        UpgradeComponent upgradeComponent0 = this.cQQ;
        if(upgradeComponent0 != null) {
            upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gAd);
        }
    }

    class com.dji.industry.pilot.upgrade2.controller.UpgradeComponentAdapter.1 extends UpgradeFirmwareListenerAdapter {
        final UpgradeComponentAdapter gAf;

        com.dji.industry.pilot.upgrade2.controller.UpgradeComponentAdapter.1() {
            UpgradeComponentAdapter.this = upgradeComponentAdapter0;
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
            UpgradeComponent upgradeComponent1 = UpgradeComponentAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentAdapter.this);
            UpgradeComponentAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentAdapter.this, upgradeComponent1, firmwareDownloadProgress0);
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
            UpgradeComponentAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentAdapter.this, firmwareUpgradeStateCheckInfo0);
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, ArrayList arrayList0) {
        }
    }


    class com.dji.industry.pilot.upgrade2.controller.UpgradeComponentAdapter.2 extends UpgradeMultiComponentsListenerAdapter {
        final UpgradeComponentAdapter gAf;

        com.dji.industry.pilot.upgrade2.controller.UpgradeComponentAdapter.2(UpgradeComponentAdapter upgradeComponentAdapter0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeMultiComponentsListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
            UpgradeComponentAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gAf, firmwareUpgradeStateCheckInfo0);
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeMultiComponentsListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeMultiComponentsListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }
    }

}

