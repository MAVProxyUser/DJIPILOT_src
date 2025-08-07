package com.dji.industry.reporter.customized;

import com.dji.industry.reporter.internal.BaseReporter;
import dji.upgrade.UpgradeManagerDynamicComponentListener;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeFirmwareListener;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;
import java.util.ArrayList;
import java.util.HashMap;

public class UpgradeReporter extends BaseReporter {
    private final UpgradeFirmwareListener gRl;
    private final UpgradeManagerDynamicComponentListener gRm;

    private String Wwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
        return componentType0 == ComponentType.AIRCRAFT || componentType0 == ComponentType.REMOTE_CONTROLLER || componentType0 == ComponentType.CAMERA || componentType0 == ComponentType.BATTERY_BOX;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0, UpgradeComponent upgradeComponent0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeReporter upgradeReporter0, ComponentType componentType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeReporter upgradeReporter0, String s, HashMap hashMap0) {
    }

    public static void lambda$EhGhWRhcih839wCuer-G-nL746k(UpgradeReporter upgradeReporter0, UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
    }

    public static void lambda$vkcSd_eUOxv_7K-COtPtOXDTsGU(UpgradeReporter upgradeReporter0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0, UpgradeComponent upgradeComponent0) {
        upgradeReporter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeDynamicComponentChangeState0, upgradeComponent0);
    }

    @Override  // com.dji.industry.reporter.internal.BaseReporter
    public void onStart() {
    }

    @Override  // com.dji.industry.reporter.internal.BaseReporter
    public void onStop() {
    }

    class com.dji.industry.reporter.customized.UpgradeReporter.1 implements UpgradeFirmwareListener {
        final UpgradeReporter gRn;

        com.dji.industry.reporter.customized.UpgradeReporter.1(UpgradeReporter upgradeReporter0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, ArrayList arrayList0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void bK(boolean z) {
        }
    }


    class com.dji.industry.reporter.customized.UpgradeReporter.2 {
        static final int[] cQP;
        static final int[] gBx;

        static {
        }
    }

}

