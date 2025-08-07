package dji.upgrade.internal.csdk.upgradeadapter.model;

public class DownloadProcessInformation {
    public static final class Builder {
        private float bcx;
        private int errorCode;
        private FirmwareDownloadProcessState nfO;
        private UpgradeComponentProductType nfP;

        public Builder VM(int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0) {
        }

        static UpgradeComponentProductType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder downloadProcessInformation$Builder0) {
        }

        static FirmwareDownloadProcessState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder downloadProcessInformation$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder downloadProcessInformation$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder downloadProcessInformation$Builder0) {
            return downloadProcessInformation$Builder0.bcx;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProcessState nativeObjects$FirmwareDownloadProcessState0) {
            this.nfO = nativeObjects$FirmwareDownloadProcessState0;
            return this;
        }

        public Builder dO(float f) {
        }

        public DownloadProcessInformation efI() {
            return new DownloadProcessInformation(this, null);
        }
    }

    private final float bcx;
    private final int errorCode;
    private final FirmwareDownloadProcessState nfO;
    private final UpgradeComponentProductType nfP;

    private DownloadProcessInformation(Builder downloadProcessInformation$Builder0) {
    }

    DownloadProcessInformation(Builder downloadProcessInformation$Builder0, dji.upgrade.internal.csdk.upgradeadapter.model.DownloadProcessInformation.1 downloadProcessInformation$10) {
    }

    public FirmwareDownloadProcessState efG() {
        return this.nfO;
    }

    public UpgradeComponentProductType efH() {
    }

    public int getErrorCode() {
    }

    public float getProgress() {
    }

    @Override
    public String toString() {
    }

    class dji.upgrade.internal.csdk.upgradeadapter.model.DownloadProcessInformation.1 {
    }

}

