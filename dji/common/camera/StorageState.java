package dji.common.camera;

public class StorageState {
    public static final class Builder {
        private long availableCaptureCount;
        private int availableRecordingTime;
        private boolean hasError;
        private boolean isFormatted;
        private boolean isFormatting;
        private boolean isFull;
        private boolean isInitializing;
        private boolean isInserted;
        private boolean isInvalidFormat;
        private boolean isReadOnly;
        private boolean isVerified;
        private int remainingSpace;
        private StorageLocation storageLocation;
        private int totalSpace;

        static boolean access$000(Builder storageState$Builder0) {
        }

        static boolean access$100(Builder storageState$Builder0) {
        }

        static int access$1000(Builder storageState$Builder0) {
        }

        static int access$1100(Builder storageState$Builder0) {
        }

        static int access$1200(Builder storageState$Builder0) {
        }

        static StorageLocation access$1300(Builder storageState$Builder0) {
        }

        static boolean access$200(Builder storageState$Builder0) {
        }

        static boolean access$300(Builder storageState$Builder0) {
        }

        static boolean access$400(Builder storageState$Builder0) {
            return storageState$Builder0.isFormatting;
        }

        static boolean access$500(Builder storageState$Builder0) {
        }

        static boolean access$600(Builder storageState$Builder0) {
            return storageState$Builder0.isFull;
        }

        static long access$700(Builder storageState$Builder0) {
        }

        static boolean access$800(Builder storageState$Builder0) {
        }

        static boolean access$900(Builder storageState$Builder0) {
        }

        public Builder availableCaptureCount(long v) {
        }

        public Builder availableRecordingTime(int v) {
        }

        public StorageState build() {
        }

        public Builder hasError(boolean z) {
        }

        public Builder isFormatted(boolean z) {
        }

        public Builder isFormatting(boolean z) {
        }

        public Builder isFull(boolean z) {
        }

        public Builder isInitializing(boolean z) {
        }

        public Builder isInserted(boolean z) {
            this.isInserted = z;
            return this;
        }

        public Builder isInvalidFormat(boolean z) {
        }

        public Builder isReadOnly(boolean z) {
        }

        public Builder isVerified(boolean z) {
        }

        public Builder remainingSpace(int v) {
        }

        public Builder storageLocation(StorageLocation settingsDefinitions$StorageLocation0) {
        }

        public Builder totalSpace(int v) {
            this.totalSpace = v;
            return this;
        }
    }

    public interface Callback {
        void onUpdate(StorageState arg1);
    }

    private long availableCaptureCount;
    private int availableRecordingTime;
    private boolean hasError;
    private boolean isFormatted;
    private boolean isFormatting;
    private boolean isFull;
    private boolean isInitializing;
    private boolean isInserted;
    private boolean isInvalidFormat;
    private boolean isReadOnly;
    private boolean isVerified;
    private int remainingSpace;
    private StorageLocation storageLocation;
    private int totalSpace;

    private StorageState(Builder storageState$Builder0) {
    }

    StorageState(Builder storageState$Builder0, dji.common.camera.StorageState.1 storageState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public long getAvailableCaptureCount() {
    }

    public int getAvailableRecordingTimeInSeconds() {
        return this.availableRecordingTime;
    }

    public int getRemainingSpaceInMB() {
    }

    public StorageLocation getStorageLocation() {
        return this.storageLocation;
    }

    public int getTotalSpaceInMB() {
    }

    public boolean hasError() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isFormatted() {
    }

    public boolean isFormatting() {
    }

    public boolean isFull() {
    }

    public boolean isInitializing() {
    }

    public boolean isInserted() {
    }

    public boolean isInvalidFormat() {
    }

    public boolean isReadOnly() {
    }

    public boolean isVerified() {
    }

    public void remainingSpaceInMB(int v) {
    }

    @Override
    public String toString() {
    }

    public void totalSpaceInMB(int v) {
    }

    class dji.common.camera.StorageState.1 {
    }

}

