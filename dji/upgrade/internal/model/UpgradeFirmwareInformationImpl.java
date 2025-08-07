package dji.upgrade.internal.model;

import dji.upgrade.component.firmware.model.UpgradeFirmwareInformation;

public class UpgradeFirmwareInformationImpl implements UpgradeFirmwareInformation {
    public static final class Builder {
        private long fileSize;
        private String gBR;
        private String gBS;
        private String version;

        public Builder Cv(String s) {
        }

        public Builder Cw(String s) {
            this.version = s;
            return this;
        }

        public Builder Cx(String s) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeFirmwareInformationImpl$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeFirmwareInformationImpl$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeFirmwareInformationImpl$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeFirmwareInformationImpl$Builder0) {
        }

        public Builder aD(long v) {
            this.fileSize = v;
            return this;
        }

        public UpgradeFirmwareInformationImpl egi() {
            return new UpgradeFirmwareInformationImpl(this, null);
        }
    }

    private final long fileSize;
    private final String gBR;
    private final String gBS;
    private final String version;

    private UpgradeFirmwareInformationImpl(Builder upgradeFirmwareInformationImpl$Builder0) {
    }

    UpgradeFirmwareInformationImpl(Builder upgradeFirmwareInformationImpl$Builder0, dji.upgrade.internal.model.UpgradeFirmwareInformationImpl.1 upgradeFirmwareInformationImpl$10) {
    }

    @Override  // dji.upgrade.component.firmware.model.UpgradeFirmwareInformation
    public String eeH() {
    }

    @Override  // dji.upgrade.component.firmware.model.UpgradeFirmwareInformation
    public String eeI() {
    }

    @Override  // dji.upgrade.component.firmware.model.UpgradeFirmwareInformation
    public long getFileSize() {
    }

    @Override  // dji.upgrade.component.firmware.model.UpgradeFirmwareInformation
    public String getVersion() {
    }

    class dji.upgrade.internal.model.UpgradeFirmwareInformationImpl.1 {
    }

}

