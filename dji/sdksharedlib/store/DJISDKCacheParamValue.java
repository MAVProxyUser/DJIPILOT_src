package dji.sdksharedlib.store;

public class DJISDKCacheParamValue {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Source extends Enum {
        public static final enum Source Get;
        public static final enum Source Push;
        public static final enum Source Set;
        private static final Source[] mqE;

        static {
            Source.Push = new Source("Push", 0);
            Source.Get = new Source("Get", 1);
            Source.Set = new Source("Set", 2);
            Source.mqE = new Source[]{Source.Push, Source.Get, Source.Set};
        }

        private Source(String s, int v) {
            super(s, v);
        }

        public static Source valueOf(String s) {
            return (Source)Enum.valueOf(Source.class, s);
        }

        public static Source[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Status extends Enum {
        public static final enum Status Conflicted;
        public static final enum Status Empty;
        public static final enum Status Valid;
        private static final Status[] mqF;

        static {
        }

        private Status(String s, int v) {
        }

        public static Status valueOf(String s) {
        }

        public static Status[] values() {
        }
    }

    private static final String TAG;
    private long createdAt;
    private Object data;
    private long expireDurationInMillis;
    private Object prePushData;
    private Source source;
    private Status status;

    public DJISDKCacheParamValue(Object object0) {
    }

    public DJISDKCacheParamValue(Object object0, Status dJISDKCacheParamValue$Status0, Source dJISDKCacheParamValue$Source0) {
    }

    public DJISDKCacheParamValue(Object object0, Status dJISDKCacheParamValue$Status0, Source dJISDKCacheParamValue$Source0, long v) {
    }

    private boolean arrayEquals(Object object0, Object object1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public long getCreatedAt() {
    }

    public Object getData() {
    }

    public long getExpireDurationInMillis() {
    }

    public Object getPrePushData() {
    }

    public Source getSource() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isDataEquals(Object object0) {
    }

    public boolean isPrePushDataEquals(Object object0) {
    }

    public boolean isValid() {
    }

    public void updateCreatedAt() {
    }

    public void updatePrePushData(Object object0) {
    }

    public void updateSource(Source dJISDKCacheParamValue$Source0) {
    }
}

