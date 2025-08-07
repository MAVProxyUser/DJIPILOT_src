package dji.midware.util;

public class AutoVideoSizeCalculator {
    public interface AutoVideoSizeListener {
        void onVideoSizeChanged(int arg1, int arg2, int arg3, int arg4);
    }

    public static class Options {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class ScreenType extends Enum {
            public static final enum ScreenType Ratio16X10;
            public static final enum ScreenType Ratio16X9;
            public static final enum ScreenType Ratio18x9;
            public static final enum ScreenType Ratio4X3;
            private static final ScreenType[] lpF;
            private float ratio;

            static {
                ScreenType.Ratio16X9 = new ScreenType("Ratio16X9", 0, 1.777778f);
                ScreenType.Ratio16X10 = new ScreenType("Ratio16X10", 1, 1.6f);
                ScreenType.Ratio4X3 = new ScreenType("Ratio4X3", 2, 1.333333f);
                ScreenType.Ratio18x9 = new ScreenType("Ratio18x9", 3, 2.0f);
                ScreenType.lpF = new ScreenType[]{ScreenType.Ratio16X9, ScreenType.Ratio16X10, ScreenType.Ratio4X3, ScreenType.Ratio18x9};
            }

            private ScreenType(String s, int v, float f) {
            }

            public float getRatio() {
            }

            public static ScreenType valueOf(String s) {
            }

            public static ScreenType[] values() {
            }
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class VideoType extends Enum {
            public static final enum VideoType Ratio16X9;
            public static final enum VideoType Ratio17X9;
            public static final enum VideoType Ratio17X9_IN16x9;
            public static final enum VideoType Ratio244X100;
            public static final enum VideoType Ratio3X2;
            public static final enum VideoType Ratio3X2_IN16X9;
            public static final enum VideoType Ratio4X3;
            public static final enum VideoType Ratio4X3_IN16X9;
            public static final enum VideoType Ratio5x4;
            public static final enum VideoType Ratio5x4_IN16x9;
            private static final VideoType[] lpG;
            private float ratio;
            private float relRatio;

            static {
            }

            private VideoType(String s, int v, float f) {
            }

            private VideoType(String s, int v, float f, float f1) {
                super(s, v);
                this.ratio = f1;
                this.relRatio = f;
            }

            public float getRatio() {
            }

            public float getRelRatio() {
            }

            public boolean isNormalType() {
            }

            public static VideoType valueOf(String s) {
            }

            public static VideoType[] values() {
            }
        }

        public static final float dCN;
        public static final float dCO;
        public static final float dCP;
        public static final float dCQ;
        public static final float dCR;
        public static final float dCS;
        public static final float dCV;
        private boolean dCZ;
        public static final float lpC;
        private ScreenType lpD;
        private VideoType lpE;
        private int screenHeight;
        private int screenWidth;

        public void Ccccccccccc(int v, int v1) {
        }

        public void Illlllllll(int v, int v1, int v2) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
            return autoVideoSizeCalculator$Options0.screenWidth;
        }

        static ScreenType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
            return autoVideoSizeCalculator$Options0.lpD;
        }

        static VideoType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoType autoVideoSizeCalculator$Options$VideoType0) {
        }

        public boolean avJ() {
        }

        public int avK() {
            return this.screenWidth;
        }

        public int avL() {
        }

        public ScreenType dIU() {
        }

        public void dt(boolean z) {
        }

        public VideoType getVideoType() {
            return this.lpE;
        }
    }

    private static final String TAG;
    private int dCH;
    private int dCI;
    private int[] dCJ;
    private int[] dCK;
    public static String dCM;
    private Options lpA;
    private AutoVideoSizeListener lpB;
    private int videoHeight;
    private int videoWidth;

    static {
    }

    public AutoVideoSizeCalculator() {
        this.dCJ = new int[2];
        this.dCK = new int[2];
        this.lpA = new Options();
    }

    private static boolean Sc(int v) {
    }

    private static boolean Sd(int v) {
    }

    private static boolean Se(int v) {
    }

    static boolean Sf(int v) {
    }

    static boolean Sg(int v) {
    }

    static boolean Sh(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoVideoSizeListener autoVideoSizeCalculator$AutoVideoSizeListener0) {
    }

    public void avA() {
    }

    private boolean avB() {
    }

    private int avC() {
    }

    public int avD() {
    }

    public int avE() {
    }

    public int[] avF() {
    }

    public int[] avG() {
        return this.dCK;
    }

    public Options dIS() {
        return this.lpA;
    }

    public boolean dIT() {
    }

    public static VideoType dp(float f) {
    }

    public int getVideoHeight() {
        return this.videoHeight;
    }

    public int getVideoWidth() {
    }

    private static boolean isXT2Camera(int v) {
    }
}

