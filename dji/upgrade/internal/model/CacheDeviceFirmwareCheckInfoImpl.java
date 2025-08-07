package dji.upgrade.internal.model;

import dji.common.error.DJIError;
import dji.common.product.Model;
import dji.upgrade.component.firmware.model.CacheDeviceFirmwareCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeFirmwareState;

public class CacheDeviceFirmwareCheckInfoImpl implements CacheDeviceFirmwareCheckInfo {
    public static final class Builder {
        private DJIError error;
        private String ngA;
        private String ngc;
        private String ngd;
        private UpgradeFirmwareState ngz;
        private Model productModel;

        public Builder Cp(String s) {
        }

        public Builder Cq(String s) {
        }

        public Builder Cr(String s) {
        }

        public Builder IIllllllll(Model model0) {
        }

        public Builder Kkkkkk(DJIError dJIError0) {
        }

        static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cacheDeviceFirmwareCheckInfoImpl$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cacheDeviceFirmwareCheckInfoImpl$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cacheDeviceFirmwareCheckInfoImpl$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cacheDeviceFirmwareCheckInfoImpl$Builder0) {
            return cacheDeviceFirmwareCheckInfoImpl$Builder0.ngA;
        }

        static Model Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cacheDeviceFirmwareCheckInfoImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeFirmwareState upgradeFirmwareState0) {
        }

        static UpgradeFirmwareState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cacheDeviceFirmwareCheckInfoImpl$Builder0) {
        }

        public CacheDeviceFirmwareCheckInfoImpl egd() {
        }
    }

    private final DJIError error;
    private final String ngA;
    private String ngc;
    private String ngd;
    private final UpgradeFirmwareState ngz;
    private final Model productModel;

    private CacheDeviceFirmwareCheckInfoImpl(Builder cacheDeviceFirmwareCheckInfoImpl$Builder0) {
    }

    CacheDeviceFirmwareCheckInfoImpl(Builder cacheDeviceFirmwareCheckInfoImpl$Builder0, dji.upgrade.internal.model.CacheDeviceFirmwareCheckInfoImpl.1 cacheDeviceFirmwareCheckInfoImpl$10) {
        this(cacheDeviceFirmwareCheckInfoImpl$Builder0);
    }

    @Override  // dji.upgrade.component.firmware.model.CacheDeviceFirmwareCheckInfo
    public Model bNK() {
    }

    @Override  // dji.upgrade.component.firmware.model.CacheDeviceFirmwareCheckInfo
    public String dGc() {
    }

    @Override  // dji.upgrade.component.firmware.model.CacheDeviceFirmwareCheckInfo
    public String eeA() {
    }

    @Override  // dji.upgrade.component.firmware.model.CacheDeviceFirmwareCheckInfo
    public String eeB() {
    }

    @Override  // dji.upgrade.component.firmware.model.CacheDeviceFirmwareCheckInfo
    public UpgradeFirmwareState eez() {
        return this.ngz;
    }

    @Override  // dji.upgrade.component.firmware.model.CacheDeviceFirmwareCheckInfo
    public DJIError getError() {
    }

    @Override
    public String toString() {
        return "CacheDeviceFirmwareCheckInfoImpl{state=" + this.ngz + ", productModel=" + this.productModel + ", rcDisplayName=\'" + this.ngA + '\'' + ", serverVersion=\'" + this.ngc + '\'' + ", deviceVersion=\'" + this.ngd + '\'' + ", error=" + (this.error == null ? null : this.error.getDescription()) + '}';
    }

    class dji.upgrade.internal.model.CacheDeviceFirmwareCheckInfoImpl.1 {
    }

}

