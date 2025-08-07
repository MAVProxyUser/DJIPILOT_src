package dji.midware.media.event;

public class PanoramaEvent {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PanoramaType extends Enum {
        public static final enum PanoramaType CameraDownloadFailure;
        public static final enum PanoramaType CameraDownloadSuccess;
        public static final enum PanoramaType DownloadFailure;
        public static final enum PanoramaType DownloadStart;
        public static final enum PanoramaType DownloadSuccess;
        public static final enum PanoramaType Failure;
        public static final enum PanoramaType Finish;
        public static final enum PanoramaType Generate;
        public static final enum PanoramaType Other;
        public static final enum PanoramaType Progress;
        public static final enum PanoramaType SpherePreview;
        private static final PanoramaType[] kTO;

        static {
        }

        private PanoramaType(String s, int v) {
        }

        public static PanoramaType valueOf(String s) {
            return (PanoramaType)Enum.valueOf(PanoramaType.class, s);
        }

        public static PanoramaType[] values() {
        }
    }

    public PanoramaType kTN;
    public String path;
    public int progress;

}

