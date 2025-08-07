package dji.common.camera;

public class SSDState {
    public static final class Builder {
        private int burstPhotoShootCount;
        private SSDCapacity capacity;
        private boolean isConnected;
        private long remainingSpaceInMB;
        private int remainingTime;
        private SSDOperationState ssdState;
        private VideoFrameRate videoFrameRate;
        private VideoResolution videoResolution;

        static SSDOperationState access$000(Builder sSDState$Builder0) {
            return sSDState$Builder0.ssdState;
        }

        static boolean access$100(Builder sSDState$Builder0) {
        }

        static SSDCapacity access$200(Builder sSDState$Builder0) {
            return sSDState$Builder0.capacity;
        }

        static int access$300(Builder sSDState$Builder0) {
        }

        static long access$400(Builder sSDState$Builder0) {
        }

        static VideoResolution access$500(Builder sSDState$Builder0) {
        }

        static VideoFrameRate access$600(Builder sSDState$Builder0) {
        }

        static int access$700(Builder sSDState$Builder0) {
            return sSDState$Builder0.burstPhotoShootCount;
        }

        public SSDState build() {
        }

        public Builder burstPhotoShootCount(int v) {
            this.burstPhotoShootCount = v;
            return this;
        }

        public Builder capacity(SSDCapacity sSDCapacity0) {
        }

        public Builder isConnected(boolean z) {
            this.isConnected = z;
            return this;
        }

        public Builder remainingSpaceInMB(long v) {
        }

        public Builder remainingTime(int v) {
        }

        public Builder ssdState(SSDOperationState sSDOperationState0) {
        }

        public Builder videoFrameRate(VideoFrameRate settingsDefinitions$VideoFrameRate0) {
        }

        public Builder videoResolution(VideoResolution settingsDefinitions$VideoResolution0) {
        }
    }

    public interface Callback {
        void onUpdate(SSDState arg1);
    }

    private int burstPhotoShootCount;
    private SSDCapacity capacity;
    private boolean isConnected;
    private long remainingSpaceInMB;
    private int remainingTime;
    private SSDOperationState ssdState;
    private VideoFrameRate videoFrameRate;
    private VideoResolution videoResolution;

    private SSDState(Builder sSDState$Builder0) {
    }

    SSDState(Builder sSDState$Builder0, dji.common.camera.SSDState.1 sSDState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getAvailableRecordingTimeInSeconds() {
    }

    public SSDCapacity getCapacity() {
    }

    public int getRAWPhotoBurstCount() {
    }

    public long getRemainingSpaceInMB() {
    }

    public SSDOperationState getSSDOperationState() {
    }

    public VideoFrameRate getVideoFrameRate() {
    }

    public VideoResolution getVideoResolution() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isConnected() {
    }

    class dji.common.camera.SSDState.1 {
    }

}

