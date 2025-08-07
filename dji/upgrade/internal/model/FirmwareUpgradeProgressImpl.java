package dji.upgrade.internal.model;

import dji.common.error.DJIError;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProcessStartType;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradingProcessState;

public class FirmwareUpgradeProgressImpl implements FirmwareUpgradeProgress {
    public static final class Builder {
        private float bcx;
        private DJIError error;
        private FirmwareUpgradingProcessState ngJ;
        private int ngK;
        private FirmwareUpgradeProcessStartType ngL;
        private String version;

        public Builder Cu(String s) {
        }

        public Builder Kkk(DJIError dJIError0) {
        }

        public Builder VZ(int v) {
            this.ngK = v;
            return this;
        }

        static FirmwareUpgradeProcessStartType Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareUpgradeProgressImpl$Builder0) {
            return firmwareUpgradeProgressImpl$Builder0.ngL;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareUpgradeProgressImpl$Builder0) {
        }

        static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareUpgradeProgressImpl$Builder0) {
        }

        static FirmwareUpgradingProcessState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareUpgradeProgressImpl$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareUpgradeProgressImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradingProcessState firmwareUpgradingProcessState0) {
            this.ngJ = firmwareUpgradingProcessState0;
            return this;
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareUpgradeProgressImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProcessStartType firmwareUpgradeProcessStartType0) {
        }

        public Builder dU(float f) {
        }

        public FirmwareUpgradeProgressImpl egh() {
        }
    }

    private final float bcx;
    private final DJIError error;
    private final FirmwareUpgradingProcessState ngJ;
    private final int ngK;
    private final FirmwareUpgradeProcessStartType ngL;
    private final String version;

    private FirmwareUpgradeProgressImpl(Builder firmwareUpgradeProgressImpl$Builder0) {
    }

    FirmwareUpgradeProgressImpl(Builder firmwareUpgradeProgressImpl$Builder0, dji.upgrade.internal.model.FirmwareUpgradeProgressImpl.1 firmwareUpgradeProgressImpl$10) {
        this(firmwareUpgradeProgressImpl$Builder0);
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareUpgradeProgress
    public FirmwareUpgradingProcessState eeG() {
    }

    public FirmwareUpgradeProcessStartType egg() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareUpgradeProgress
    public DJIError getError() {
        return this.error;
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareUpgradeProgress
    public float getProgress() {
    }

    public int getSubType() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareUpgradeProgress
    public String getVersion() {
    }

    @Override
    public String toString() {
        return "FirmwareUpgradeProgressImpl{progress=" + this.bcx + ", version=\'" + this.version + '\'' + ", processState=" + this.ngJ + ", error=" + this.error + ", subType=" + this.ngK + ", startType=" + this.ngL + '}';
    }

    class dji.upgrade.internal.model.FirmwareUpgradeProgressImpl.1 {
    }

}

