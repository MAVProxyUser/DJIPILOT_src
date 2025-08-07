package com.dji.industry.pilot.flightbase.livevideo;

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
            private static final ScreenType[] dDa;
            private float ratio;

            static {
            }

            private ScreenType(String s, int v, float f) {
            }

            public float getRatio() {
            }

            public static ScreenType valueOf(String s) {
                return (ScreenType)Enum.valueOf(ScreenType.class, s);
            }

            public static ScreenType[] values() {
            }
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class VideoType extends Enum {
            public static final enum VideoType Ratio16X9;
            public static final enum VideoType Ratio17X9;
            public static final enum VideoType Ratio244X100;
            public static final enum VideoType Ratio336x256;
            public static final enum VideoType Ratio3X2;
            public static final enum VideoType Ratio3X2_IN16X9;
            public static final enum VideoType Ratio4X3;
            public static final enum VideoType Ratio4X3_IN16X9;
            public static final enum VideoType Ratio640x368;
            public static final enum VideoType Ratio640x512;
            private static final VideoType[] dDb;
            private float ratio;
            private float relRatio;

            static {
            }

            private VideoType(String s, int v, float f) {
            }

            private VideoType(String s, int v, float f, float f1) {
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
        public static final float dCT;
        public static final float dCU;
        public static final float dCV;
        public static final float dCW;
        private ScreenType dCX;
        private VideoType dCY;
        private boolean dCZ;
        private int screenHeight;
        private int screenWidth;

        public void Ccccccccccc(int v, int v1) {
            this.screenWidth = v;
            this.screenHeight = v1;
            ScreenType[] arr_autoVideoSizeCalculator$Options$ScreenType = ScreenType.values();
            ScreenType autoVideoSizeCalculator$Options$ScreenType0 = ScreenType.Ratio16X9;
            float f = 3.402823E+38f;
            for(int v2 = 0; v2 < arr_autoVideoSizeCalculator$Options$ScreenType.length; ++v2) {
                ScreenType autoVideoSizeCalculator$Options$ScreenType1 = arr_autoVideoSizeCalculator$Options$ScreenType[v2];
                float f1 = Math.abs(autoVideoSizeCalculator$Options$ScreenType1.getRatio() - ((float)v) * 1.0f / ((float)v1));
                if((f1 < f)) {
                    autoVideoSizeCalculator$Options$ScreenType0 = autoVideoSizeCalculator$Options$ScreenType1;
                    f = f1;
                }
            }
            this.dCX = autoVideoSizeCalculator$Options$ScreenType0;
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
            return autoVideoSizeCalculator$Options0.screenWidth;
        }

        static ScreenType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
        }

        static VideoType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options autoVideoSizeCalculator$Options0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoType autoVideoSizeCalculator$Options$VideoType0) {
        }

        public ScreenType avH() {
        }

        public VideoType avI() {
        }

        public boolean avJ() {
        }

        public int avK() {
            return this.screenWidth;
        }

        public int avL() {
        }

        public void dt(boolean z) {
            this.dCZ = z;
        }
    }

    private Options dCG;
    private int dCH;
    private int dCI;
    private int[] dCJ;
    private int[] dCK;
    private AutoVideoSizeListener dCL;
    public static String dCM;
    private int videoHeight;
    private int videoWidth;

    static {
    }

    public static VideoType Uuuuuuuuuuu(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoVideoSizeListener autoVideoSizeCalculator$AutoVideoSizeListener0) {
    }

    public void avA() {
    }

    private boolean avB() {
    }

    private int avC() {
        if(this.dCG != null && Options.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCG) != null && Options.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCG) != null) {
            if(Options.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCG).isNormalType()) {
                return Options.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCG).getRelRatio() < Options.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCG).getRatio() ? 1 : 0;
            }
            int v = Float.compare(Options.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCG).getRelRatio(), Options.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCG).getRatio());
            if(v != 0) {
                return v <= 0 ? 0 : 2;
            }
            return 1;
        }
        return 0;
    }

    public int avD() {
        return this.dCH;
    }

    public int avE() {
    }

    public int[] avF() {
    }

    public int[] avG() {
    }

    public Options avz() {
    }

    public int getVideoHeight() {
    }

    public int getVideoWidth() {
    }
}

