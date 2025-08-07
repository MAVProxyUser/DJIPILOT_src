package dji.upgrade.internal.model;

import dji.common.error.DJIError;
import dji.upgrade.component.firmware.model.FirmwareSubModuleUpgradeInformation;
import dji.upgrade.component.firmware.model.FirmwareUpgradingProcessState;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentProductType;

public class FirmwareSubModuleUpgradeInformationImpl implements FirmwareSubModuleUpgradeInformation {
    public static final class Builder {
        private float bcx;
        private DJIError error;
        private int moduleId;
        private int moduleType;
        private int nfW;
        private FirmwareUpgradingProcessState ngJ;
        private UpgradeComponentProductType ngt;
        private int ngu;
        private String version;

        public Builder Ct(String s) {
        }

        public Builder Kkkk(DJIError dJIError0) {
        }

        public Builder VV(int v) {
        }

        public Builder VW(int v) {
        }

        public Builder VX(int v) {
        }

        public Builder VY(int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
            return firmwareSubModuleUpgradeInformationImpl$Builder0.ngu;
        }

        static UpgradeComponentProductType Wwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
            return firmwareSubModuleUpgradeInformationImpl$Builder0.nfW;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
        }

        static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
        }

        static FirmwareUpgradingProcessState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
            return firmwareSubModuleUpgradeInformationImpl$Builder0.bcx;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradingProcessState firmwareUpgradingProcessState0) {
        }

        public Builder dT(float f) {
            this.bcx = f;
            return this;
        }

        public FirmwareSubModuleUpgradeInformationImpl egf() {
        }
    }

    private final float bcx;
    private final DJIError error;
    private final int moduleId;
    private final int moduleType;
    private final int nfW;
    private final FirmwareUpgradingProcessState ngJ;
    private final UpgradeComponentProductType ngt;
    private final int ngu;
    private final String version;

    private FirmwareSubModuleUpgradeInformationImpl(Builder firmwareSubModuleUpgradeInformationImpl$Builder0) {
    }

    FirmwareSubModuleUpgradeInformationImpl(Builder firmwareSubModuleUpgradeInformationImpl$Builder0, dji.upgrade.internal.model.FirmwareSubModuleUpgradeInformationImpl.1 firmwareSubModuleUpgradeInformationImpl$10) {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareSubModuleUpgradeInformation
    public int eeD() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareSubModuleUpgradeInformation
    public int eeE() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareSubModuleUpgradeInformation
    public int eeF() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareSubModuleUpgradeInformation
    public FirmwareUpgradingProcessState eeG() {
    }

    public int eeu() {
    }

    public UpgradeComponentProductType efX() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareSubModuleUpgradeInformation
    public DJIError getError() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareSubModuleUpgradeInformation
    public float getProgress() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareSubModuleUpgradeInformation
    public String getVersion() {
    }

    @Override
    public String toString() {
    }

    class dji.upgrade.internal.model.FirmwareSubModuleUpgradeInformationImpl.1 {
    }

}

