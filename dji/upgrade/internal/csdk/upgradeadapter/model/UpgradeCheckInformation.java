package dji.upgrade.internal.csdk.upgradeadapter.model;

import dji.common.error.DJIError;
import dji.common.product.Model;

public class UpgradeCheckInformation {
    public static final class Builder {
        private UpgradeComponentProductType componentProductType;
        private DJIError error;
        private int ndY;
        private String ngc;
        private String ngd;
        private ComponentVersionCheckState nge;
        private ComponentVersionFetchState ngf;
        private Model productModel;

        public Builder Cn(String s) {
        }

        public Builder Co(String s) {
            this.ngd = s;
            return this;
        }

        public Builder IIlllllllll(Model model0) {
        }

        public Builder Kkkkkkk(DJIError dJIError0) {
        }

        public Builder VN(int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
        }

        static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeCheckInformation$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeCheckInformation$Builder0) {
        }

        static UpgradeComponentProductType Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeCheckInformation$Builder0) {
        }

        static Model Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeCheckInformation$Builder0) {
        }

        static ComponentVersionFetchState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeCheckInformation$Builder0) {
        }

        static ComponentVersionCheckState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeCheckInformation$Builder0) {
            return upgradeCheckInformation$Builder0.nge;
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeCheckInformation$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder upgradeCheckInformation$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentVersionCheckState nativeObjects$ComponentVersionCheckState0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentVersionFetchState nativeObjects$ComponentVersionFetchState0) {
        }

        public UpgradeCheckInformation efN() {
            return new UpgradeCheckInformation(this, null);
        }
    }

    private UpgradeComponentProductType componentProductType;
    private final DJIError error;
    private final int ndY;
    private final String ngc;
    private final String ngd;
    private final ComponentVersionCheckState nge;
    private final ComponentVersionFetchState ngf;
    private final Model productModel;

    private UpgradeCheckInformation(Builder upgradeCheckInformation$Builder0) {
    }

    UpgradeCheckInformation(Builder upgradeCheckInformation$Builder0, dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeCheckInformation.1 upgradeCheckInformation$10) {
    }

    public Model bNK() {
        return this.productModel;
    }

    public String dGc() {
        return this.ngd;
    }

    public String eeB() {
    }

    public ComponentVersionCheckState efJ() {
    }

    public ComponentVersionFetchState efK() {
        return this.ngf;
    }

    public UpgradeComponentProductType efL() {
    }

    public int efM() {
    }

    public DJIError getError() {
    }

    @Override
    public String toString() {
    }

    class dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeCheckInformation.1 {
    }

}

