package djimrtc.natives.model;

public class MRTCMetaData {
    public static final class Builder {
        private byte[] data;
        private boolean isEnabled;
        private boolean isSupported;
        private int msgIndex;
        private String msgName;

        static int access$000(Builder mRTCMetaData$Builder0) {
        }

        static String access$100(Builder mRTCMetaData$Builder0) {
            return mRTCMetaData$Builder0.msgName;
        }

        static boolean access$200(Builder mRTCMetaData$Builder0) {
        }

        static boolean access$300(Builder mRTCMetaData$Builder0) {
        }

        static byte[] access$400(Builder mRTCMetaData$Builder0) {
            return mRTCMetaData$Builder0.data;
        }

        public MRTCMetaData build() {
        }

        public Builder setData(byte[] arr_b) {
        }

        public Builder setEnabled(boolean z) {
            this.isEnabled = z;
            return this;
        }

        public Builder setMsgIndex(int v) {
        }

        public Builder setMsgName(String s) {
        }

        public Builder setSupported(boolean z) {
        }
    }

    private final byte[] data;
    private final boolean isEnabled;
    private final boolean isSupported;
    private final int msgIndex;
    private final String msgName;

    public MRTCMetaData(Builder mRTCMetaData$Builder0) {
    }

    public byte[] getData() {
    }

    public int getMsgIndex() {
    }

    public String getMsgName() {
    }

    public boolean isEnabled() {
    }

    public boolean isSupported() {
    }
}

