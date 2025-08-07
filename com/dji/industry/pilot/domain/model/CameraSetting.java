package com.dji.industry.pilot.domain.model;

public class CameraSetting {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraAperture extends Enum {
        public static final enum CameraAperture F_10;
        public static final enum CameraAperture F_11;
        public static final enum CameraAperture F_13;
        public static final enum CameraAperture F_14;
        public static final enum CameraAperture F_16;
        public static final enum CameraAperture F_18;
        public static final enum CameraAperture F_19;
        public static final enum CameraAperture F_1_DOT_6;
        public static final enum CameraAperture F_1_DOT_7;
        public static final enum CameraAperture F_1_DOT_8;
        public static final enum CameraAperture F_2;
        public static final enum CameraAperture F_20;
        public static final enum CameraAperture F_22;
        public static final enum CameraAperture F_2_DOT_2;
        public static final enum CameraAperture F_2_DOT_4;
        public static final enum CameraAperture F_2_DOT_5;
        public static final enum CameraAperture F_2_DOT_6;
        public static final enum CameraAperture F_2_DOT_8;
        public static final enum CameraAperture F_3_DOT_2;
        public static final enum CameraAperture F_3_DOT_4;
        public static final enum CameraAperture F_3_DOT_5;
        public static final enum CameraAperture F_4;
        public static final enum CameraAperture F_4_DOT_5;
        public static final enum CameraAperture F_4_DOT_8;
        public static final enum CameraAperture F_5;
        public static final enum CameraAperture F_5_DOT_6;
        public static final enum CameraAperture F_6_DOT_3;
        public static final enum CameraAperture F_6_DOT_8;
        public static final enum CameraAperture F_7_DOT_1;
        public static final enum CameraAperture F_8;
        public static final enum CameraAperture F_9;
        public static final enum CameraAperture F_9_DOT_6;
        public static final enum CameraAperture UNKNOWN;
        private static final CameraAperture[] dkZ;
        private final int value;

        static {
        }

        private CameraAperture(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static CameraAperture find(int v) {
        }

        public static CameraAperture findByIndex(int v) {
        }

        public static int findIndex(CameraAperture cameraSetting$CameraAperture0) {
        }

        public int value() {
        }

        public static CameraAperture valueOf(String s) {
        }

        public static CameraAperture[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraExposureCompensation extends Enum {
        public static final enum CameraExposureCompensation FIXED;
        public static final enum CameraExposureCompensation N_0_0;
        public static final enum CameraExposureCompensation N_0_3;
        public static final enum CameraExposureCompensation N_0_7;
        public static final enum CameraExposureCompensation N_1_0;
        public static final enum CameraExposureCompensation N_1_3;
        public static final enum CameraExposureCompensation N_1_7;
        public static final enum CameraExposureCompensation N_2_0;
        public static final enum CameraExposureCompensation N_2_3;
        public static final enum CameraExposureCompensation N_2_7;
        public static final enum CameraExposureCompensation N_3_0;
        public static final enum CameraExposureCompensation N_3_3;
        public static final enum CameraExposureCompensation N_3_7;
        public static final enum CameraExposureCompensation N_4_0;
        public static final enum CameraExposureCompensation N_4_3;
        public static final enum CameraExposureCompensation N_4_7;
        public static final enum CameraExposureCompensation N_5_0;
        public static final enum CameraExposureCompensation P_0_3;
        public static final enum CameraExposureCompensation P_0_7;
        public static final enum CameraExposureCompensation P_1_0;
        public static final enum CameraExposureCompensation P_1_3;
        public static final enum CameraExposureCompensation P_1_7;
        public static final enum CameraExposureCompensation P_2_0;
        public static final enum CameraExposureCompensation P_2_3;
        public static final enum CameraExposureCompensation P_2_7;
        public static final enum CameraExposureCompensation P_3_0;
        public static final enum CameraExposureCompensation P_3_3;
        public static final enum CameraExposureCompensation P_3_7;
        public static final enum CameraExposureCompensation P_4_0;
        public static final enum CameraExposureCompensation P_4_3;
        public static final enum CameraExposureCompensation P_4_7;
        public static final enum CameraExposureCompensation P_5_0;
        public static final enum CameraExposureCompensation UNKNOWN;
        private static final CameraExposureCompensation[] dla;
        private final int value;

        static {
        }

        private CameraExposureCompensation(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static CameraExposureCompensation find(int v) {
        }

        public static CameraExposureCompensation findByIndex(int v) {
        }

        public static int findIndex(CameraExposureCompensation cameraSetting$CameraExposureCompensation0) {
        }

        public int value() {
        }

        public static CameraExposureCompensation valueOf(String s) {
        }

        public static CameraExposureCompensation[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraExposureMode extends Enum {
        public static final enum CameraExposureMode APERTURE_PRIORITY;
        public static final enum CameraExposureMode CINE;
        public static final enum CameraExposureMode MANUAL;
        public static final enum CameraExposureMode PROGRAM;
        public static final enum CameraExposureMode SHUTTER_PRIORITY;
        public static final enum CameraExposureMode UNKNOWN;
        private static final CameraExposureMode[] dlb;
        private final int value;

        static {
            CameraExposureMode.PROGRAM = new CameraExposureMode("PROGRAM", 0, 1);
            CameraExposureMode.SHUTTER_PRIORITY = new CameraExposureMode("SHUTTER_PRIORITY", 1, 2);
            CameraExposureMode.APERTURE_PRIORITY = new CameraExposureMode("APERTURE_PRIORITY", 2, 3);
            CameraExposureMode.MANUAL = new CameraExposureMode("MANUAL", 3, 4);
            CameraExposureMode.CINE = new CameraExposureMode("CINE", 4, 7);
            CameraExposureMode.UNKNOWN = new CameraExposureMode("UNKNOWN", 5, 0xFF);
            CameraExposureMode.dlb = new CameraExposureMode[]{CameraExposureMode.PROGRAM, CameraExposureMode.SHUTTER_PRIORITY, CameraExposureMode.APERTURE_PRIORITY, CameraExposureMode.MANUAL, CameraExposureMode.CINE, CameraExposureMode.UNKNOWN};
        }

        private CameraExposureMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CameraExposureMode find(int v) {
        }

        public int value() {
        }

        public static CameraExposureMode valueOf(String s) {
        }

        public static CameraExposureMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraMeteringMode extends Enum {
        public static final enum CameraMeteringMode Average;
        public static final enum CameraMeteringMode Center;
        public static final enum CameraMeteringMode Spot;
        public static final enum CameraMeteringMode Unknown;
        private static final CameraMeteringMode[] dlc;
        private final int value;

        static {
            CameraMeteringMode.Center = new CameraMeteringMode("Center", 0, 0);
            CameraMeteringMode.Average = new CameraMeteringMode("Average", 1, 1);
            CameraMeteringMode.Spot = new CameraMeteringMode("Spot", 2, 2);
            CameraMeteringMode.Unknown = new CameraMeteringMode("Unknown", 3, 0xFF);
            CameraMeteringMode.dlc = new CameraMeteringMode[]{CameraMeteringMode.Center, CameraMeteringMode.Average, CameraMeteringMode.Spot, CameraMeteringMode.Unknown};
        }

        private CameraMeteringMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CameraMeteringMode find(int v) {
            CameraMeteringMode cameraSetting$CameraMeteringMode0 = CameraMeteringMode.Unknown;
            for(int v1 = 0; v1 < CameraMeteringMode.values().length; ++v1) {
                if(CameraMeteringMode.values()[v1]._equals(v)) {
                    return CameraMeteringMode.values()[v1];
                }
            }
            return cameraSetting$CameraMeteringMode0;
        }

        public int value() {
        }

        public static CameraMeteringMode valueOf(String s) {
        }

        public static CameraMeteringMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Orientation extends Enum {
        public static final enum Orientation LANDSCAPE;
        public static final enum Orientation PORTRAIT;
        public static final enum Orientation UNKNOWN;
        private static final Orientation[] dld;
        private final int value;

        static {
        }

        private Orientation(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static Orientation find(int v) {
        }

        public int value() {
        }

        public static Orientation valueOf(String s) {
            return (Orientation)Enum.valueOf(Orientation.class, s);
        }

        public static Orientation[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalFrameRateUpperBound extends Enum {
        public static final enum ThermalFrameRateUpperBound UNKNOWN;
        public static final enum ThermalFrameRateUpperBound UPPER_BOUND_30_HZ;
        public static final enum ThermalFrameRateUpperBound UPPER_BOUND_8_DOT_3_HZ;
        private static final ThermalFrameRateUpperBound[] dle;
        private final int value;

        static {
        }

        private ThermalFrameRateUpperBound(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        public static ThermalFrameRateUpperBound find(int v) {
        }

        public int value() {
        }

        public static ThermalFrameRateUpperBound valueOf(String s) {
        }

        public static ThermalFrameRateUpperBound[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalLensFocalLength extends Enum {
        public static final enum ThermalLensFocalLength LENGTH_13_MM;
        public static final enum ThermalLensFocalLength LENGTH_19_MM;
        public static final enum ThermalLensFocalLength LENGTH_50_MM;
        public static final enum ThermalLensFocalLength LENGTH_6_DOT_8_MM;
        public static final enum ThermalLensFocalLength LENGTH_7_DOT_5_MM;
        public static final enum ThermalLensFocalLength LENGTH_9_MM;
        public static final enum ThermalLensFocalLength UNKNOWN;
        private static final ThermalLensFocalLength[] dlf;
        private final int value;

        static {
            ThermalLensFocalLength.LENGTH_6_DOT_8_MM = new ThermalLensFocalLength("LENGTH_6_DOT_8_MM", 0, 0);
            ThermalLensFocalLength.LENGTH_7_DOT_5_MM = new ThermalLensFocalLength("LENGTH_7_DOT_5_MM", 1, 1);
            ThermalLensFocalLength.LENGTH_9_MM = new ThermalLensFocalLength("LENGTH_9_MM", 2, 2);
            ThermalLensFocalLength.LENGTH_13_MM = new ThermalLensFocalLength("LENGTH_13_MM", 3, 3);
            ThermalLensFocalLength.LENGTH_19_MM = new ThermalLensFocalLength("LENGTH_19_MM", 4, 4);
            ThermalLensFocalLength.LENGTH_50_MM = new ThermalLensFocalLength("LENGTH_50_MM", 5, 6);
            ThermalLensFocalLength.UNKNOWN = new ThermalLensFocalLength("UNKNOWN", 6, 0xFF);
            ThermalLensFocalLength.dlf = new ThermalLensFocalLength[]{ThermalLensFocalLength.LENGTH_6_DOT_8_MM, ThermalLensFocalLength.LENGTH_7_DOT_5_MM, ThermalLensFocalLength.LENGTH_9_MM, ThermalLensFocalLength.LENGTH_13_MM, ThermalLensFocalLength.LENGTH_19_MM, ThermalLensFocalLength.LENGTH_50_MM, ThermalLensFocalLength.UNKNOWN};
        }

        private ThermalLensFocalLength(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static ThermalLensFocalLength find(int v) {
            ThermalLensFocalLength cameraSetting$ThermalLensFocalLength0 = ThermalLensFocalLength.UNKNOWN;
            for(int v1 = 0; v1 < ThermalLensFocalLength.values().length; ++v1) {
                if(ThermalLensFocalLength.values()[v1]._equals(v)) {
                    return ThermalLensFocalLength.values()[v1];
                }
            }
            return cameraSetting$ThermalLensFocalLength0;
        }

        public int value() {
        }

        public static ThermalLensFocalLength valueOf(String s) {
        }

        public static ThermalLensFocalLength[] values() {
            return (ThermalLensFocalLength[])ThermalLensFocalLength.dlf.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalMeasurementMode extends Enum {
        public static final enum ThermalMeasurementMode AREA_METERING;
        public static final enum ThermalMeasurementMode DISABLED;
        public static final enum ThermalMeasurementMode SPOT_METERING;
        public static final enum ThermalMeasurementMode UNKNOWN;
        private static final ThermalMeasurementMode[] dlg;
        private int value;

        static {
        }

        private ThermalMeasurementMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ThermalMeasurementMode find(int v) {
        }

        public int value() {
        }

        public static ThermalMeasurementMode valueOf(String s) {
        }

        public static ThermalMeasurementMode[] values() {
            return (ThermalMeasurementMode[])ThermalMeasurementMode.dlg.clone();
        }
    }

    public static class ThermalProfile {
        public static final class Builder {
            private ThermalResolution dlh;
            private ThermalFrameRateUpperBound dli;
            private ThermalLensFocalLength dlj;
            private ThermalVersion dlk;

            static ThermalVersion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cameraSetting$ThermalProfile$Builder0) {
            }

            static ThermalLensFocalLength Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cameraSetting$ThermalProfile$Builder0) {
            }

            static ThermalFrameRateUpperBound Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cameraSetting$ThermalProfile$Builder0) {
            }

            static ThermalResolution Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder cameraSetting$ThermalProfile$Builder0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalFrameRateUpperBound cameraSetting$ThermalFrameRateUpperBound0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalLensFocalLength cameraSetting$ThermalLensFocalLength0) {
                this.dlj = cameraSetting$ThermalLensFocalLength0;
                return this;
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalResolution cameraSetting$ThermalResolution0) {
                this.dlh = cameraSetting$ThermalResolution0;
                return this;
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalVersion cameraSetting$ThermalVersion0) {
            }

            public ThermalProfile apb() {
                return new ThermalProfile(this);
            }
        }

        private final ThermalResolution dlh;
        private final ThermalFrameRateUpperBound dli;
        private final ThermalLensFocalLength dlj;
        private final ThermalVersion dlk;

        public ThermalProfile(Builder cameraSetting$ThermalProfile$Builder0) {
        }

        public ThermalResolution aoX() {
        }

        public ThermalFrameRateUpperBound aoY() {
        }

        public ThermalLensFocalLength aoZ() {
        }

        public ThermalVersion apa() {
        }

        @Override
        public String toString() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalResolution extends Enum {
        public static final enum ThermalResolution RESOLUTION_1024x768;
        public static final enum ThermalResolution RESOLUTION_336x256;
        public static final enum ThermalResolution RESOLUTION_384x288;
        public static final enum ThermalResolution RESOLUTION_640x512;
        public static final enum ThermalResolution UNKNOWN;
        private static final ThermalResolution[] dll;
        private final int value;

        static {
        }

        private ThermalResolution(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static ThermalResolution find(int v) {
        }

        public int value() {
        }

        public static ThermalResolution valueOf(String s) {
        }

        public static ThermalResolution[] values() {
            return (ThermalResolution[])ThermalResolution.dll.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalVersion extends Enum {
        public static final enum ThermalVersion XT_ADVANCED_RADIOMETRY_ENABLED;
        public static final enum ThermalVersion XT_STANDARD;
        private static final ThermalVersion[] dlm;

        static {
        }

        private ThermalVersion(String s, int v) {
        }

        public static ThermalVersion valueOf(String s) {
            return (ThermalVersion)Enum.valueOf(ThermalVersion.class, s);
        }

        public static ThermalVersion[] values() {
        }
    }

}

