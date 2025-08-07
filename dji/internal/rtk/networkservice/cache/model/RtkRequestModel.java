package dji.internal.rtk.networkservice.cache.model;

public class RtkRequestModel {
    public static class Builder {
        private String deviceId;
        private String encData;
        private int encVersion;

        static String access$000(Builder rtkRequestModel$Builder0) {
        }

        static int access$100(Builder rtkRequestModel$Builder0) {
        }

        static String access$200(Builder rtkRequestModel$Builder0) {
        }

        public RtkRequestModel build() {
        }

        public Builder deviceId(String s) {
        }

        public Builder encData(String s) {
        }

        public Builder encVersion(int v) {
            this.encVersion = v;
            return this;
        }
    }

    private final String deviceId;
    private final String encData;
    private final int encVersion;

    public RtkRequestModel(Builder rtkRequestModel$Builder0) {
    }
}

