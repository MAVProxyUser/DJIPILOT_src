package dji.logic.album.manager.accessory;

public class DJICustomizeDCFFileInfo {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FileSource extends Enum {
        public static final enum FileSource CURRENT_SCREEN;
        public static final enum FileSource ORIGINAL_CAMERA_STREAM;
        public static final enum FileSource SPECIAL_RSR;
        public static final enum FileSource UNKNOWN;
        private static final FileSource[] jPA;
        private final int mValue;

        static {
        }

        private FileSource(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static FileSource find(int v) {
        }

        public int value() {
        }

        public static FileSource valueOf(String s) {
        }

        public static FileSource[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StreamSourceCamera extends Enum {
        public static final enum StreamSourceCamera DEFAULT;
        public static final enum StreamSourceCamera THERMAL_CAM;
        public static final enum StreamSourceCamera UNKNOWN;
        public static final enum StreamSourceCamera WIDE_CAM;
        public static final enum StreamSourceCamera ZOOM_CAM;
        private static final StreamSourceCamera[] jPB;
        private final int mValue;

        static {
        }

        private StreamSourceCamera(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static StreamSourceCamera find(int v) {
        }

        public static StreamSourceCamera valueOf(String s) {
        }

        public static StreamSourceCamera[] values() {
        }
    }

}

