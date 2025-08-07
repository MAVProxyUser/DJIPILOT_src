package dji.upgrade.internal.model;

import dji.common.error.DJIError;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState;

public class FirmwareDownloadProgressImpl implements FirmwareDownloadProgress {
    public static final class Builder {
        private float bcx;
        private DJIError error;
        private FirmwareDownloadingProcessState ngI;
        private String version;

        public Builder Cs(String s) {
        }

        public Builder Kkkkk(DJIError dJIError0) {
        }

        static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareDownloadProgressImpl$Builder0) {
        }

        static FirmwareDownloadingProcessState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareDownloadProgressImpl$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareDownloadProgressImpl$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadingProcessState firmwareDownloadingProcessState0) {
            this.ngI = firmwareDownloadingProcessState0;
            return this;
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder firmwareDownloadProgressImpl$Builder0) {
        }

        public Builder dS(float f) {
        }

        public FirmwareDownloadProgressImpl ege() {
            return new FirmwareDownloadProgressImpl(this, null);
        }
    }

    private final float bcx;
    private final DJIError error;
    private final FirmwareDownloadingProcessState ngI;
    private final String version;

    private FirmwareDownloadProgressImpl(Builder firmwareDownloadProgressImpl$Builder0) {
    }

    FirmwareDownloadProgressImpl(Builder firmwareDownloadProgressImpl$Builder0, dji.upgrade.internal.model.FirmwareDownloadProgressImpl.1 firmwareDownloadProgressImpl$10) {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareDownloadProgress
    public FirmwareDownloadingProcessState eeC() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareDownloadProgress
    public DJIError getError() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareDownloadProgress
    public float getProgress() {
    }

    @Override  // dji.upgrade.component.firmware.model.FirmwareDownloadProgress
    public String getVersion() {
        return this.version;
    }

    class dji.upgrade.internal.model.FirmwareDownloadProgressImpl.1 {
    }

}

