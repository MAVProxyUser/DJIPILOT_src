package dji.common.camera;

import dji.midware.data.model.P3.DataCameraSetPhoto.TYPE;

public class SettingsDefinitions {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AntiFlickerFrequency extends Enum {
        private static final AntiFlickerFrequency[] $VALUES;
        public static final enum AntiFlickerFrequency AUTO;
        public static final enum AntiFlickerFrequency DISABLED;
        public static final enum AntiFlickerFrequency MANUAL_50HZ;
        public static final enum AntiFlickerFrequency MANUAL_60HZ;
        public static final enum AntiFlickerFrequency UNKNOWN;
        private final int value;

        static {
        }

        private AntiFlickerFrequency(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static AntiFlickerFrequency find(int v) {
        }

        public int value() {
        }

        public static AntiFlickerFrequency valueOf(String s) {
        }

        public static AntiFlickerFrequency[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Aperture extends Enum {
        private static final Aperture[] $VALUES;
        public static final enum Aperture F_10;
        public static final enum Aperture F_11;
        public static final enum Aperture F_13;
        public static final enum Aperture F_14;
        public static final enum Aperture F_16;
        public static final enum Aperture F_18;
        public static final enum Aperture F_19;
        public static final enum Aperture F_1_DOT_6;
        public static final enum Aperture F_1_DOT_7;
        public static final enum Aperture F_1_DOT_8;
        public static final enum Aperture F_2;
        public static final enum Aperture F_20;
        public static final enum Aperture F_22;
        public static final enum Aperture F_2_DOT_2;
        public static final enum Aperture F_2_DOT_4;
        public static final enum Aperture F_2_DOT_5;
        public static final enum Aperture F_2_DOT_6;
        public static final enum Aperture F_2_DOT_8;
        public static final enum Aperture F_3_DOT_2;
        public static final enum Aperture F_3_DOT_4;
        public static final enum Aperture F_3_DOT_5;
        public static final enum Aperture F_4;
        public static final enum Aperture F_4_DOT_5;
        public static final enum Aperture F_4_DOT_8;
        public static final enum Aperture F_5;
        public static final enum Aperture F_5_DOT_6;
        public static final enum Aperture F_6_DOT_3;
        public static final enum Aperture F_6_DOT_8;
        public static final enum Aperture F_7_DOT_1;
        public static final enum Aperture F_8;
        public static final enum Aperture F_9;
        public static final enum Aperture F_9_DOT_6;
        public static final enum Aperture UNKNOWN;
        private final int value;

        static {
        }

        private Aperture(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static Aperture find(int v) {
        }

        public int value() {
        }

        public static Aperture valueOf(String s) {
        }

        public static Aperture[] values() {
            return (Aperture[])Aperture.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraColor extends Enum {
        private static final CameraColor[] $VALUES;
        public static final enum CameraColor AQUA;
        public static final enum CameraColor ART;
        public static final enum CameraColor BLACKBOARD;
        public static final enum CameraColor BLACK_AND_WHITE;
        public static final enum CameraColor BRIGHT;
        public static final enum CameraColor DELTA;
        public static final enum CameraColor DK79;
        public static final enum CameraColor D_CINELIKE;
        public static final enum CameraColor D_LOG;
        public static final enum CameraColor FILM_A;
        public static final enum CameraColor FILM_B;
        public static final enum CameraColor FILM_C;
        public static final enum CameraColor FILM_D;
        public static final enum CameraColor FILM_E;
        public static final enum CameraColor FILM_F;
        public static final enum CameraColor FILM_G;
        public static final enum CameraColor FILM_H;
        public static final enum CameraColor FILM_I;
        public static final enum CameraColor HLG;
        public static final enum CameraColor INVERSE;
        public static final enum CameraColor JUGO;
        public static final enum CameraColor K_DX;
        public static final enum CameraColor M_31;
        public static final enum CameraColor NONE;
        public static final enum CameraColor PORTRAIT;
        public static final enum CameraColor POSTERIZE;
        public static final enum CameraColor PRISMO;
        public static final enum CameraColor REMINISCENCE;
        public static final enum CameraColor SOLARIZE;
        public static final enum CameraColor TRUE_COLOR;
        public static final enum CameraColor TRUE_COLOR_EXT;
        public static final enum CameraColor UNKNOWN;
        public static final enum CameraColor VISION_4;
        public static final enum CameraColor VISION_6;
        public static final enum CameraColor WHITEBOARD;
        private final int value;

        static {
        }

        private CameraColor(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static CameraColor find(int v) {
        }

        public int value() {
            return this.value;
        }

        public static CameraColor valueOf(String s) {
        }

        public static CameraColor[] values() {
            return (CameraColor[])CameraColor.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraMode extends Enum {
        private static final CameraMode[] $VALUES;
        public static final enum CameraMode BROADCAST;
        public static final enum CameraMode MEDIA_DOWNLOAD;
        public static final enum CameraMode PLAYBACK;
        public static final enum CameraMode RECORD_VIDEO;
        public static final enum CameraMode SHOOT_PHOTO;
        public static final enum CameraMode UNKNOWN;
        private final int value;

        static {
            CameraMode.SHOOT_PHOTO = new CameraMode("SHOOT_PHOTO", 0, 0);
            CameraMode.RECORD_VIDEO = new CameraMode("RECORD_VIDEO", 1, 1);
            CameraMode.PLAYBACK = new CameraMode("PLAYBACK", 2, 2);
            CameraMode.MEDIA_DOWNLOAD = new CameraMode("MEDIA_DOWNLOAD", 3, 4);
            CameraMode.BROADCAST = new CameraMode("BROADCAST", 4, 5);
            CameraMode.UNKNOWN = new CameraMode("UNKNOWN", 5, 0xFF);
            CameraMode.$VALUES = new CameraMode[]{CameraMode.SHOOT_PHOTO, CameraMode.RECORD_VIDEO, CameraMode.PLAYBACK, CameraMode.MEDIA_DOWNLOAD, CameraMode.BROADCAST, CameraMode.UNKNOWN};
        }

        private CameraMode(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        public static CameraMode find(int v) {
        }

        public int value() {
        }

        public static CameraMode valueOf(String s) {
        }

        public static CameraMode[] values() {
        }
    }

    public static class CameraPhotoAEBParam {
        public int captureCount;
        public int exposureOffset;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraType extends Enum {
        private static final CameraType[] $VALUES;
        public static final enum CameraType DJICameraFPV;
        public static final enum CameraType DJICameraTypeCV600;
        public static final enum CameraType DJICameraTypeFC1102;
        public static final enum CameraType DJICameraTypeFC1705;
        public static final enum CameraType DJICameraTypeFC220;
        public static final enum CameraType DJICameraTypeFC220S;
        public static final enum CameraType DJICameraTypeFC230;
        public static final enum CameraType DJICameraTypeFC240;
        public static final enum CameraType DJICameraTypeFC2403;
        public static final enum CameraType DJICameraTypeFC240_1;
        public static final enum CameraType DJICameraTypeFC245_IMX477;
        public static final enum CameraType DJICameraTypeFC260;
        public static final enum CameraType DJICameraTypeFC300S;
        public static final enum CameraType DJICameraTypeFC300X;
        public static final enum CameraType DJICameraTypeFC300XW;
        public static final enum CameraType DJICameraTypeFC330X;
        public static final enum CameraType DJICameraTypeFC336;
        public static final enum CameraType DJICameraTypeFC350;
        public static final enum CameraType DJICameraTypeFC550;
        public static final enum CameraType DJICameraTypeFC550Raw;
        public static final enum CameraType DJICameraTypeFC6310;
        public static final enum CameraType DJICameraTypeFC6310A;
        public static final enum CameraType DJICameraTypeFC6310S;
        public static final enum CameraType DJICameraTypeFC6510;
        public static final enum CameraType DJICameraTypeFC6520;
        public static final enum CameraType DJICameraTypeFC6532;
        public static final enum CameraType DJICameraTypeFC6540;
        public static final enum CameraType DJICameraTypeFC65XXUnknown;
        public static final enum CameraType DJICameraTypeGD600;
        public static final enum CameraType DJICameraTypeGD610DualLight;
        public static final enum CameraType DJICameraTypeGD610TripleLight;
        public static final enum CameraType DJICameraTypeHG330;
        public static final enum CameraType DJICameraTypeHasselH6D100C;
        public static final enum CameraType DJICameraTypeHasselH6D50C;
        public static final enum CameraType DJICameraTypeP3SE;
        public static final enum CameraType DJICameraTypeTP1810;
        public static final enum CameraType DJICameraTypeTau336;
        public static final enum CameraType DJICameraTypeTau640;
        public static final enum CameraType DJICameraTypeWM247;
        public static final enum CameraType DJIPayloadCamera;
        public static final enum CameraType OTHER;
        private final int data;
        private static volatile CameraType[] sValues;

        static {
        }

        private CameraType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        private boolean _equals(int v) {
        }

        public static CameraType find(int v) {
        }

        public int value() {
        }

        public static CameraType valueOf(String s) {
            return (CameraType)Enum.valueOf(CameraType.class, s);
        }

        public static CameraType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CustomSettingsProfile extends Enum {
        private static final CustomSettingsProfile[] $VALUES;
        public static final enum CustomSettingsProfile DEFAULT;
        public static final enum CustomSettingsProfile PROFILE_1;
        public static final enum CustomSettingsProfile PROFILE_2;
        public static final enum CustomSettingsProfile PROFILE_3;
        public static final enum CustomSettingsProfile PROFILE_4;
        public static final enum CustomSettingsProfile UNKNOWN;
        private final int value;

        static {
        }

        private CustomSettingsProfile(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static CustomSettingsProfile find(int v) {
        }

        public int value() {
        }

        public static CustomSettingsProfile valueOf(String s) {
        }

        public static CustomSettingsProfile[] values() {
            return (CustomSettingsProfile[])CustomSettingsProfile.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DisplayMode extends Enum {
        private static final DisplayMode[] $VALUES;
        public static final enum DisplayMode MSX;
        public static final enum DisplayMode OTHER;
        public static final enum DisplayMode PIP;
        public static final enum DisplayMode THERMAL_ONLY;
        public static final enum DisplayMode VISUAL_ONLY;
        private int data;

        static {
        }

        private DisplayMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        private boolean _equals(int v) {
        }

        public static DisplayMode find(int v) {
        }

        public int value() {
        }

        public static DisplayMode valueOf(String s) {
        }

        public static DisplayMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EIColor extends Enum {
        private static final EIColor[] $VALUES;
        public static final enum EIColor D_LOG;
        public static final enum EIColor REC_709;
        public static final enum EIColor UNKNOWN;
        private final int value;

        static {
        }

        private EIColor(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        public static EIColor find(int v) {
        }

        public int value() {
        }

        public static EIColor valueOf(String s) {
        }

        public static EIColor[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ExposureCompensation extends Enum {
        private static final ExposureCompensation[] $VALUES;
        public static final enum ExposureCompensation FIXED;
        public static final enum ExposureCompensation N_0_0;
        public static final enum ExposureCompensation N_0_3;
        public static final enum ExposureCompensation N_0_7;
        public static final enum ExposureCompensation N_1_0;
        public static final enum ExposureCompensation N_1_3;
        public static final enum ExposureCompensation N_1_7;
        public static final enum ExposureCompensation N_2_0;
        public static final enum ExposureCompensation N_2_3;
        public static final enum ExposureCompensation N_2_7;
        public static final enum ExposureCompensation N_3_0;
        public static final enum ExposureCompensation N_3_3;
        public static final enum ExposureCompensation N_3_7;
        public static final enum ExposureCompensation N_4_0;
        public static final enum ExposureCompensation N_4_3;
        public static final enum ExposureCompensation N_4_7;
        public static final enum ExposureCompensation N_5_0;
        public static final enum ExposureCompensation P_0_3;
        public static final enum ExposureCompensation P_0_7;
        public static final enum ExposureCompensation P_1_0;
        public static final enum ExposureCompensation P_1_3;
        public static final enum ExposureCompensation P_1_7;
        public static final enum ExposureCompensation P_2_0;
        public static final enum ExposureCompensation P_2_3;
        public static final enum ExposureCompensation P_2_7;
        public static final enum ExposureCompensation P_3_0;
        public static final enum ExposureCompensation P_3_3;
        public static final enum ExposureCompensation P_3_7;
        public static final enum ExposureCompensation P_4_0;
        public static final enum ExposureCompensation P_4_3;
        public static final enum ExposureCompensation P_4_7;
        public static final enum ExposureCompensation P_5_0;
        public static final enum ExposureCompensation UNKNOWN;
        private final int value;

        static {
        }

        private ExposureCompensation(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static ExposureCompensation find(int v) {
        }

        public int value() {
        }

        public static ExposureCompensation valueOf(String s) {
        }

        public static ExposureCompensation[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ExposureMode extends Enum {
        private static final ExposureMode[] $VALUES;
        public static final enum ExposureMode APERTURE_PRIORITY;
        public static final enum ExposureMode CINE;
        public static final enum ExposureMode MANUAL;
        public static final enum ExposureMode PROGRAM;
        public static final enum ExposureMode SHUTTER_PRIORITY;
        public static final enum ExposureMode UNKNOWN;
        private final int value;

        static {
        }

        private ExposureMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ExposureMode find(int v) {
            ExposureMode settingsDefinitions$ExposureMode0 = ExposureMode.UNKNOWN;
            for(int v1 = 0; v1 < ExposureMode.values().length; ++v1) {
                if(ExposureMode.values()[v1]._equals(v)) {
                    return ExposureMode.values()[v1];
                }
            }
            return settingsDefinitions$ExposureMode0;
        }

        public int value() {
        }

        public static ExposureMode valueOf(String s) {
        }

        public static ExposureMode[] values() {
            return (ExposureMode[])ExposureMode.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ExposureSensitivityMode extends Enum {
        private static final ExposureSensitivityMode[] $VALUES;
        public static final enum ExposureSensitivityMode EI;
        public static final enum ExposureSensitivityMode ISO;
        public static final enum ExposureSensitivityMode UNKNOWN;
        private final int value;

        static {
        }

        private ExposureSensitivityMode(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static ExposureSensitivityMode find(int v) {
            ExposureSensitivityMode settingsDefinitions$ExposureSensitivityMode0 = ExposureSensitivityMode.UNKNOWN;
            for(int v1 = 0; v1 < ExposureSensitivityMode.values().length; ++v1) {
                if(ExposureSensitivityMode.values()[v1]._equals(v)) {
                    return ExposureSensitivityMode.values()[v1];
                }
            }
            return settingsDefinitions$ExposureSensitivityMode0;
        }

        public int value() {
        }

        public static ExposureSensitivityMode valueOf(String s) {
        }

        public static ExposureSensitivityMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ExposureState extends Enum {
        private static final ExposureState[] $VALUES;
        public static final enum ExposureState NORMAL;
        public static final enum ExposureState OVEREXPOSED;
        public static final enum ExposureState UNDEREXPOSED;
        public static final enum ExposureState UNKNOWN;
        private final int value;

        static {
        }

        private ExposureState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ExposureState find(int v) {
        }

        public int value() {
        }

        public static ExposureState valueOf(String s) {
        }

        public static ExposureState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FileIndexMode extends Enum {
        private static final FileIndexMode[] $VALUES;
        public static final enum FileIndexMode RESET;
        public static final enum FileIndexMode SEQUENCE;
        public static final enum FileIndexMode UNKNOWN;
        private final int value;

        static {
        }

        private FileIndexMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static FileIndexMode find(int v) {
        }

        public int value() {
        }

        public static FileIndexMode valueOf(String s) {
        }

        public static FileIndexMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FileType extends Enum {
        private static final FileType[] $VALUES;
        public static final enum FileType DNG;
        public static final enum FileType JPEG;
        public static final enum FileType UNKNOWN;
        public static final enum FileType VIDEO;
        private final int value;

        static {
        }

        private FileType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static FileType find(int v) {
        }

        public int value() {
        }

        public static FileType valueOf(String s) {
        }

        public static FileType[] values() {
            return (FileType[])FileType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlatCameraMode extends Enum {
        private static final FlatCameraMode[] $VALUES;
        public static final enum FlatCameraMode INTERNAL_AI_SPOT_CHECKING;
        public static final enum FlatCameraMode PHOTO_AEB;
        public static final enum FlatCameraMode PHOTO_BURST;
        public static final enum FlatCameraMode PHOTO_COUNTDOWN;
        public static final enum FlatCameraMode PHOTO_EHDR;
        public static final enum FlatCameraMode PHOTO_HDR;
        public static final enum FlatCameraMode PHOTO_HIGH_RESOLUTION;
        public static final enum FlatCameraMode PHOTO_HYPER_LAPSE;
        public static final enum FlatCameraMode PHOTO_HYPER_LIGHT;
        public static final enum FlatCameraMode PHOTO_INTERVAL;
        public static final enum FlatCameraMode PHOTO_PANORAMA;
        public static final enum FlatCameraMode PHOTO_SINGLE;
        public static final enum FlatCameraMode PHOTO_SUPER_RESOLUTION;
        public static final enum FlatCameraMode PHOTO_TIME_LAPSE;
        public static final enum FlatCameraMode SLOW_MOTION;
        public static final enum FlatCameraMode UNKNOWN;
        public static final enum FlatCameraMode VIDEO_ASTEROID;
        public static final enum FlatCameraMode VIDEO_BOOMERANG;
        public static final enum FlatCameraMode VIDEO_CIRCLE;
        public static final enum FlatCameraMode VIDEO_DOLLY_ZOOM;
        public static final enum FlatCameraMode VIDEO_DRONIE;
        public static final enum FlatCameraMode VIDEO_HDR;
        public static final enum FlatCameraMode VIDEO_HELIX;
        public static final enum FlatCameraMode VIDEO_NORMAL;
        public static final enum FlatCameraMode VIDEO_ROCKET;
        private final int value;

        static {
            FlatCameraMode.SLOW_MOTION = new FlatCameraMode("SLOW_MOTION", 0, 0);
            FlatCameraMode.VIDEO_NORMAL = new FlatCameraMode("VIDEO_NORMAL", 1, 1);
            FlatCameraMode.PHOTO_TIME_LAPSE = new FlatCameraMode("PHOTO_TIME_LAPSE", 2, 2);
            FlatCameraMode.VIDEO_HDR = new FlatCameraMode("VIDEO_HDR", 3, 3);
            FlatCameraMode.PHOTO_AEB = new FlatCameraMode("PHOTO_AEB", 4, 4);
            FlatCameraMode.PHOTO_SINGLE = new FlatCameraMode("PHOTO_SINGLE", 5, 5);
            FlatCameraMode.PHOTO_BURST = new FlatCameraMode("PHOTO_BURST", 6, 6);
            FlatCameraMode.PHOTO_HDR = new FlatCameraMode("PHOTO_HDR", 7, 7);
            FlatCameraMode.PHOTO_INTERVAL = new FlatCameraMode("PHOTO_INTERVAL", 8, 8);
            FlatCameraMode.PHOTO_COUNTDOWN = new FlatCameraMode("PHOTO_COUNTDOWN", 9, 9);
            FlatCameraMode.PHOTO_HYPER_LAPSE = new FlatCameraMode("PHOTO_HYPER_LAPSE", 10, 10);
            FlatCameraMode.PHOTO_HYPER_LIGHT = new FlatCameraMode("PHOTO_HYPER_LIGHT", 11, 11);
            FlatCameraMode.PHOTO_PANORAMA = new FlatCameraMode("PHOTO_PANORAMA", 12, 12);
            FlatCameraMode.VIDEO_ASTEROID = new FlatCameraMode("VIDEO_ASTEROID", 13, 13);
            FlatCameraMode.PHOTO_EHDR = new FlatCameraMode("PHOTO_EHDR", 14, 14);
            FlatCameraMode.VIDEO_ROCKET = new FlatCameraMode("VIDEO_ROCKET", 15, 15);
            FlatCameraMode.VIDEO_DRONIE = new FlatCameraMode("VIDEO_DRONIE", 16, 16);
            FlatCameraMode.VIDEO_CIRCLE = new FlatCameraMode("VIDEO_CIRCLE", 17, 17);
            FlatCameraMode.VIDEO_HELIX = new FlatCameraMode("VIDEO_HELIX", 18, 18);
            FlatCameraMode.VIDEO_BOOMERANG = new FlatCameraMode("VIDEO_BOOMERANG", 19, 19);
            FlatCameraMode.VIDEO_DOLLY_ZOOM = new FlatCameraMode("VIDEO_DOLLY_ZOOM", 20, 20);
            FlatCameraMode.PHOTO_HIGH_RESOLUTION = new FlatCameraMode("PHOTO_HIGH_RESOLUTION", 21, 21);
            FlatCameraMode.PHOTO_SUPER_RESOLUTION = new FlatCameraMode("PHOTO_SUPER_RESOLUTION", 22, 22);
            FlatCameraMode.INTERNAL_AI_SPOT_CHECKING = new FlatCameraMode("INTERNAL_AI_SPOT_CHECKING", 23, 27);
            FlatCameraMode.UNKNOWN = new FlatCameraMode("UNKNOWN", 24, 0xFF);
            FlatCameraMode.$VALUES = new FlatCameraMode[]{FlatCameraMode.SLOW_MOTION, FlatCameraMode.VIDEO_NORMAL, FlatCameraMode.PHOTO_TIME_LAPSE, FlatCameraMode.VIDEO_HDR, FlatCameraMode.PHOTO_AEB, FlatCameraMode.PHOTO_SINGLE, FlatCameraMode.PHOTO_BURST, FlatCameraMode.PHOTO_HDR, FlatCameraMode.PHOTO_INTERVAL, FlatCameraMode.PHOTO_COUNTDOWN, FlatCameraMode.PHOTO_HYPER_LAPSE, FlatCameraMode.PHOTO_HYPER_LIGHT, FlatCameraMode.PHOTO_PANORAMA, FlatCameraMode.VIDEO_ASTEROID, FlatCameraMode.PHOTO_EHDR, FlatCameraMode.VIDEO_ROCKET, FlatCameraMode.VIDEO_DRONIE, FlatCameraMode.VIDEO_CIRCLE, FlatCameraMode.VIDEO_HELIX, FlatCameraMode.VIDEO_BOOMERANG, FlatCameraMode.VIDEO_DOLLY_ZOOM, FlatCameraMode.PHOTO_HIGH_RESOLUTION, FlatCameraMode.PHOTO_SUPER_RESOLUTION, FlatCameraMode.INTERNAL_AI_SPOT_CHECKING, FlatCameraMode.UNKNOWN};
        }

        private FlatCameraMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static FlatCameraMode find(int v) {
        }

        public int value() {
        }

        public static FlatCameraMode valueOf(String s) {
        }

        public static FlatCameraMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FocusMode extends Enum {
        private static final FocusMode[] $VALUES;
        public static final enum FocusMode AFC;
        public static final enum FocusMode AUTO;
        public static final enum FocusMode MANUAL;
        public static final enum FocusMode UNKNOWN;
        private final int value;

        static {
        }

        private FocusMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static FocusMode find(int v) {
        }

        public int value() {
        }

        public static FocusMode valueOf(String s) {
        }

        public static FocusMode[] values() {
            return (FocusMode[])FocusMode.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FocusStatus extends Enum {
        private static final FocusStatus[] $VALUES;
        public static final enum FocusStatus FAILED;
        public static final enum FocusStatus FOCUSING;
        public static final enum FocusStatus IDLE;
        public static final enum FocusStatus SUCCESSFUL;
        public static final enum FocusStatus UNKNOWN;
        private final int value;

        static {
            FocusStatus.IDLE = new FocusStatus("IDLE", 0, 0);
            FocusStatus.FOCUSING = new FocusStatus("FOCUSING", 1, 1);
            FocusStatus.SUCCESSFUL = new FocusStatus("SUCCESSFUL", 2, 2);
            FocusStatus.FAILED = new FocusStatus("FAILED", 3, 3);
            FocusStatus.UNKNOWN = new FocusStatus("UNKNOWN", 4, 0xFF);
            FocusStatus.$VALUES = new FocusStatus[]{FocusStatus.IDLE, FocusStatus.FOCUSING, FocusStatus.SUCCESSFUL, FocusStatus.FAILED, FocusStatus.UNKNOWN};
        }

        private FocusStatus(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static FocusStatus find(int v) {
        }

        public int value() {
        }

        public static FocusStatus valueOf(String s) {
        }

        public static FocusStatus[] values() {
        }
    }

    public static class GainModeTemperatureRange {
        public static class Builder {
            private float highGainMax;
            private float highGainMin;
            private float lowGainMax;
            private float lowGainMin;

            public GainModeTemperatureRange build() {
            }

            public Builder setHighGainMax(float f) {
            }

            public Builder setHighGainMin(float f) {
                this.highGainMin = f;
                return this;
            }

            public Builder setLowGainMax(float f) {
            }

            public Builder setLowGainMin(float f) {
                this.lowGainMin = f;
                return this;
            }
        }

        private float highGainMax;
        private float highGainMin;
        private float lowGainMax;
        private float lowGainMin;

        private GainModeTemperatureRange(float f, float f1, float f2, float f3) {
        }

        GainModeTemperatureRange(float f, float f1, float f2, float f3, dji.common.camera.SettingsDefinitions.1 settingsDefinitions$10) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public float getHighGainMax() {
        }

        public float getHighGainMin() {
        }

        public float getLowGainMax() {
        }

        public float getLowGainMin() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    public static class HybridZoomSpec {
        private final int focalLengthStep;
        private final int maxHybridFocalLength;
        private final int maxOpticalFocalLength;
        private final int minHybridFocalLength;

        public HybridZoomSpec(int v, int v1, int v2, int v3) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getFocalLengthStep() {
        }

        public int getMaxHybridFocalLength() {
        }

        public int getMaxOpticalFocalLength() {
        }

        public int getMinHybridFocalLength() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ISO extends Enum {
        private static final ISO[] $VALUES;
        public static final enum ISO AUTO;
        public static final enum ISO FIXED;
        public static final enum ISO ISO_100;
        public static final enum ISO ISO_12800;
        public static final enum ISO ISO_1600;
        public static final enum ISO ISO_200;
        public static final enum ISO ISO_25600;
        public static final enum ISO ISO_3200;
        public static final enum ISO ISO_400;
        public static final enum ISO ISO_50;
        public static final enum ISO ISO_6400;
        public static final enum ISO ISO_800;
        public static final enum ISO UNKNOWN;
        private final int value;

        static {
        }

        private ISO(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static ISO find(int v) {
        }

        public int value() {
        }

        public static ISO valueOf(String s) {
        }

        public static ISO[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LensType extends Enum {
        private static final LensType[] $VALUES;
        public static final enum LensType INFRARED_THERMAL;
        public static final enum LensType UNKNOWN;
        public static final enum LensType WIDE;
        public static final enum LensType ZOOM;
        private final int data;
        private static volatile LensType[] sValues;

        static {
        }

        private LensType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static LensType find(int v) {
        }

        public int value() {
        }

        public static LensType valueOf(String s) {
        }

        public static LensType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LogExportError extends Enum {
        private static final LogExportError[] $VALUES;
        public static final enum LogExportError DEFAULT;
        public static final enum LogExportError SDCARD_NOT_AVAILABLE;
        public static final enum LogExportError SDCARD_NOT_INSERT;
        public static final enum LogExportError UNKNOWN;
        private int value;

        static {
            LogExportError.DEFAULT = new LogExportError("DEFAULT", 0, 0);
            LogExportError.SDCARD_NOT_INSERT = new LogExportError("SDCARD_NOT_INSERT", 1, 1);
            LogExportError.SDCARD_NOT_AVAILABLE = new LogExportError("SDCARD_NOT_AVAILABLE", 2, 2);
            LogExportError.UNKNOWN = new LogExportError("UNKNOWN", 3, 0xFF);
            LogExportError.$VALUES = new LogExportError[]{LogExportError.DEFAULT, LogExportError.SDCARD_NOT_INSERT, LogExportError.SDCARD_NOT_AVAILABLE, LogExportError.UNKNOWN};
        }

        private LogExportError(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static LogExportError find(int v) {
        }

        public int value() {
        }

        public static LogExportError valueOf(String s) {
        }

        public static LogExportError[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LogExportStatus extends Enum {
        private static final LogExportStatus[] $VALUES;
        public static final enum LogExportStatus FAILED;
        public static final enum LogExportStatus IN_PROGRESS;
        public static final enum LogExportStatus SUCCESSFUL;
        public static final enum LogExportStatus UNKNOWN;
        private int value;

        static {
        }

        private LogExportStatus(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static LogExportStatus find(int v) {
        }

        public int value() {
        }

        public static LogExportStatus valueOf(String s) {
        }

        public static LogExportStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MeteringMode extends Enum {
        private static final MeteringMode[] $VALUES;
        public static final enum MeteringMode AVERAGE;
        public static final enum MeteringMode CENTER;
        public static final enum MeteringMode SPOT;
        public static final enum MeteringMode UNKNOWN;
        private final int value;

        static {
        }

        private MeteringMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static MeteringMode find(int v) {
        }

        public int value() {
        }

        public static MeteringMode valueOf(String s) {
        }

        public static MeteringMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MultispectralDisplayMode extends Enum {
        private static final MultispectralDisplayMode[] $VALUES;
        public static final enum MultispectralDisplayMode NDVI;
        public static final enum MultispectralDisplayMode RGB_ONLY;
        public static final enum MultispectralDisplayMode UNKNOWN;
        private int mValue;

        static {
        }

        private MultispectralDisplayMode(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public static MultispectralDisplayMode find(int v) {
        }

        public int value() {
        }

        public static MultispectralDisplayMode valueOf(String s) {
            return (MultispectralDisplayMode)Enum.valueOf(MultispectralDisplayMode.class, s);
        }

        public static MultispectralDisplayMode[] values() {
            return (MultispectralDisplayMode[])MultispectralDisplayMode.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NDFilterMode extends Enum {
        private static final NDFilterMode[] $VALUES;
        public static final enum NDFilterMode AUTO;
        public static final enum NDFilterMode OFF;
        public static final enum NDFilterMode ON;
        public static final enum NDFilterMode UNKNOWN;
        private final int value;

        static {
        }

        private NDFilterMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static NDFilterMode find(int v) {
        }

        public int value() {
        }

        public static NDFilterMode valueOf(String s) {
        }

        public static NDFilterMode[] values() {
        }
    }

    public static class OpticalZoomSpec {
        private final int focalLengthStep;
        private final int maxFocalLength;
        private final int minFocalLength;

        public OpticalZoomSpec(int v, int v1, int v2) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getFocalLengthStep() {
        }

        public int getMaxFocalLength() {
            return this.maxFocalLength;
        }

        public int getMinFocalLength() {
        }

        @Override
        public int hashCode() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Orientation extends Enum {
        private static final Orientation[] $VALUES;
        public static final enum Orientation LANDSCAPE;
        public static final enum Orientation PORTRAIT;
        public static final enum Orientation UNKNOWN;
        private final int value;

        static {
            Orientation.LANDSCAPE = new Orientation("LANDSCAPE", 0, 0);
            Orientation.PORTRAIT = new Orientation("PORTRAIT", 1, 1);
            Orientation.UNKNOWN = new Orientation("UNKNOWN", 2, 0xFF);
            Orientation.$VALUES = new Orientation[]{Orientation.LANDSCAPE, Orientation.PORTRAIT, Orientation.UNKNOWN};
        }

        private Orientation(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static Orientation find(int v) {
        }

        public int value() {
        }

        public static Orientation valueOf(String s) {
        }

        public static Orientation[] values() {
            return (Orientation[])Orientation.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PIPPosition extends Enum {
        private static final PIPPosition[] $VALUES;
        public static final enum PIPPosition ALIGN;
        public static final enum PIPPosition IR_BOTTOM_CENTER;
        public static final enum PIPPosition IR_BOTTOM_LEFT;
        public static final enum PIPPosition IR_BOTTOM_RIGHT;
        public static final enum PIPPosition IR_CENTER;
        public static final enum PIPPosition IR_CENTER_LEFT;
        public static final enum PIPPosition IR_CENTER_RIGHT;
        public static final enum PIPPosition IR_TOP_CENTER;
        public static final enum PIPPosition IR_TOP_LEFT;
        public static final enum PIPPosition IR_TOP_RIGHT;
        public static final enum PIPPosition OTHER;
        public static final enum PIPPosition SIDE_BY_SIDE;
        private int data;

        static {
        }

        private PIPPosition(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static PIPPosition find(int v) {
            PIPPosition settingsDefinitions$PIPPosition0 = PIPPosition.OTHER;
            for(int v1 = 0; v1 < PIPPosition.values().length; ++v1) {
                if(PIPPosition.values()[v1]._equals(v)) {
                    return PIPPosition.values()[v1];
                }
            }
            return settingsDefinitions$PIPPosition0;
        }

        public int value() {
            return this.data;
        }

        public static PIPPosition valueOf(String s) {
            return (PIPPosition)Enum.valueOf(PIPPosition.class, s);
        }

        public static PIPPosition[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PhotoAEBCount extends Enum {
        private static final PhotoAEBCount[] $VALUES;
        public static final enum PhotoAEBCount AEB_COUNT_3;
        public static final enum PhotoAEBCount AEB_COUNT_5;
        public static final enum PhotoAEBCount AEB_COUNT_7;
        public static final enum PhotoAEBCount UNKNOWN;
        private final int value;

        static {
            PhotoAEBCount.AEB_COUNT_3 = new PhotoAEBCount("AEB_COUNT_3", 0, 3);
            PhotoAEBCount.AEB_COUNT_5 = new PhotoAEBCount("AEB_COUNT_5", 1, 5);
            PhotoAEBCount.AEB_COUNT_7 = new PhotoAEBCount("AEB_COUNT_7", 2, 7);
            PhotoAEBCount.UNKNOWN = new PhotoAEBCount("UNKNOWN", 3, 0xFF);
            PhotoAEBCount.$VALUES = new PhotoAEBCount[]{PhotoAEBCount.AEB_COUNT_3, PhotoAEBCount.AEB_COUNT_5, PhotoAEBCount.AEB_COUNT_7, PhotoAEBCount.UNKNOWN};
        }

        private PhotoAEBCount(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static PhotoAEBCount find(int v) {
        }

        public int value() {
        }

        public static PhotoAEBCount valueOf(String s) {
            return (PhotoAEBCount)Enum.valueOf(PhotoAEBCount.class, s);
        }

        public static PhotoAEBCount[] values() {
            return (PhotoAEBCount[])PhotoAEBCount.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PhotoAspectRatio extends Enum {
        private static final PhotoAspectRatio[] $VALUES;
        public static final enum PhotoAspectRatio RATIO_16_9;
        public static final enum PhotoAspectRatio RATIO_18_9;
        public static final enum PhotoAspectRatio RATIO_1_1;
        public static final enum PhotoAspectRatio RATIO_3_2;
        public static final enum PhotoAspectRatio RATIO_4_3;
        public static final enum PhotoAspectRatio RATIO_5_4;
        public static final enum PhotoAspectRatio UNKNOWN;
        private final int cmdValue;
        private final int ordinalValue;

        static {
        }

        private PhotoAspectRatio(String s, int v, int v1, int v2) {
        }

        private boolean _equals(int v) {
            return this.cmdValue == v;
        }

        public static PhotoAspectRatio find(int v) {
            PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0 = PhotoAspectRatio.UNKNOWN;
            for(int v1 = 0; v1 < PhotoAspectRatio.values().length; ++v1) {
                if(PhotoAspectRatio.values()[v1]._equals(v)) {
                    return PhotoAspectRatio.values()[v1];
                }
            }
            return settingsDefinitions$PhotoAspectRatio0;
        }

        public int value() {
        }

        public static PhotoAspectRatio valueOf(String s) {
            return (PhotoAspectRatio)Enum.valueOf(PhotoAspectRatio.class, s);
        }

        public static PhotoAspectRatio[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PhotoBurstCount extends Enum {
        private static final PhotoBurstCount[] $VALUES;
        public static final enum PhotoBurstCount BURST_COUNT_10;
        public static final enum PhotoBurstCount BURST_COUNT_14;
        public static final enum PhotoBurstCount BURST_COUNT_2;
        public static final enum PhotoBurstCount BURST_COUNT_3;
        public static final enum PhotoBurstCount BURST_COUNT_5;
        public static final enum PhotoBurstCount BURST_COUNT_7;
        public static final enum PhotoBurstCount CONTINUOUS;
        public static final enum PhotoBurstCount UNKNOWN;
        private final int value;

        static {
        }

        private PhotoBurstCount(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        public static PhotoBurstCount find(int v) {
        }

        public int value() {
        }

        public static PhotoBurstCount valueOf(String s) {
        }

        public static PhotoBurstCount[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PhotoFileFormat extends Enum {
        private static final PhotoFileFormat[] $VALUES;
        public static final enum PhotoFileFormat JPEG;
        public static final enum PhotoFileFormat RADIOMETRIC_JPEG;
        public static final enum PhotoFileFormat RADIOMETRIC_JPEG_HIGH;
        public static final enum PhotoFileFormat RADIOMETRIC_JPEG_LOW;
        public static final enum PhotoFileFormat RAW;
        public static final enum PhotoFileFormat RAW_AND_JPEG;
        public static final enum PhotoFileFormat TIFF_14_BIT;
        public static final enum PhotoFileFormat TIFF_14_BIT_LINEAR_HIGH_TEMP_RESOLUTION;
        public static final enum PhotoFileFormat TIFF_14_BIT_LINEAR_LOW_TEMP_RESOLUTION;
        public static final enum PhotoFileFormat TIFF_8_BIT;
        public static final enum PhotoFileFormat UNKNOWN;
        private final int value;

        static {
        }

        private PhotoFileFormat(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static PhotoFileFormat find(int v) {
        }

        public int value() {
        }

        public static PhotoFileFormat valueOf(String s) {
        }

        public static PhotoFileFormat[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PhotoPanoramaMode extends Enum {
        private static final PhotoPanoramaMode[] $VALUES;
        public static final enum PhotoPanoramaMode PANORAMA_MODE_180;
        public static final enum PhotoPanoramaMode PANORAMA_MODE_1X3;
        public static final enum PhotoPanoramaMode PANORAMA_MODE_3X1;
        public static final enum PhotoPanoramaMode PANORAMA_MODE_3X3;
        public static final enum PhotoPanoramaMode PANORAMA_MODE_SPHERE;
        public static final enum PhotoPanoramaMode PANORAMA_MODE_SUPER_RESOLUTION;
        public static final enum PhotoPanoramaMode UNKNOWN;
        private final int value;

        static {
        }

        private PhotoPanoramaMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static PhotoPanoramaMode find(int v) {
            PhotoPanoramaMode settingsDefinitions$PhotoPanoramaMode0 = PhotoPanoramaMode.UNKNOWN;
            for(int v1 = 0; v1 < PhotoPanoramaMode.values().length; ++v1) {
                if(PhotoPanoramaMode.values()[v1]._equals(v)) {
                    return PhotoPanoramaMode.values()[v1];
                }
            }
            return settingsDefinitions$PhotoPanoramaMode0;
        }

        public int value() {
        }

        public static PhotoPanoramaMode valueOf(String s) {
        }

        public static PhotoPanoramaMode[] values() {
        }
    }

    public static class PhotoTimeIntervalSettings {
        private final int captureCount;
        private final int timeIntervalInSeconds;

        public PhotoTimeIntervalSettings(int v, int v1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getCaptureCount() {
        }

        public int getTimeIntervalInSeconds() {
        }

        @Override
        public int hashCode() {
            return this.captureCount * 0x1F + this.timeIntervalInSeconds;
        }

        @Override
        public String toString() {
            return this.captureCount + "," + this.timeIntervalInSeconds;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PhotoTimeLapseFileFormat extends Enum {
        private static final PhotoTimeLapseFileFormat[] $VALUES;
        public static final enum PhotoTimeLapseFileFormat JPEG_AND_VIDEO;
        public static final enum PhotoTimeLapseFileFormat UNKNOWN;
        public static final enum PhotoTimeLapseFileFormat VIDEO;
        private final int value;

        static {
        }

        private PhotoTimeLapseFileFormat(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static PhotoTimeLapseFileFormat find(int v) {
        }

        public int value() {
        }

        public static PhotoTimeLapseFileFormat valueOf(String s) {
        }

        public static PhotoTimeLapseFileFormat[] values() {
            return (PhotoTimeLapseFileFormat[])PhotoTimeLapseFileFormat.$VALUES.clone();
        }
    }

    public static class PictureStylePreset {
        public static final class dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder {
            private int contrast;
            private int saturation;
            private int sharpness;

            static int access$000(dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder settingsDefinitions$PictureStylePreset$Builder0) {
            }

            static int access$100(dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder settingsDefinitions$PictureStylePreset$Builder0) {
            }

            static int access$200(dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder settingsDefinitions$PictureStylePreset$Builder0) {
            }

            public PictureStylePreset build() {
            }

            public dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder contrast(int v) {
            }

            public dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder saturation(int v) {
            }

            public dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder sharpness(int v) {
            }
        }

        private final int contrast;
        private final int saturation;
        private final int sharpness;

        private PictureStylePreset(dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder settingsDefinitions$PictureStylePreset$Builder0) {
            this.saturation = dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder.access$000(settingsDefinitions$PictureStylePreset$Builder0);
            this.sharpness = dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder.access$100(settingsDefinitions$PictureStylePreset$Builder0);
            this.contrast = dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder.access$200(settingsDefinitions$PictureStylePreset$Builder0);
        }

        PictureStylePreset(dji.common.camera.SettingsDefinitions.PictureStylePreset.Builder settingsDefinitions$PictureStylePreset$Builder0, dji.common.camera.SettingsDefinitions.1 settingsDefinitions$10) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getContrast() {
        }

        public int getSaturation() {
        }

        public int getSharpness() {
            return this.sharpness;
        }

        @Override
        public int hashCode() {
        }

        public PictureStylePresetType presetType() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PictureStylePresetType extends Enum {
        private static final PictureStylePresetType[] $VALUES;
        public static final enum PictureStylePresetType CUSTOM;
        public static final enum PictureStylePresetType LANDSCAPE;
        public static final enum PictureStylePresetType SOFT;
        public static final enum PictureStylePresetType STANDARD;
        public static final enum PictureStylePresetType UNKNOWN;
        private int value;

        static {
        }

        private PictureStylePresetType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static PictureStylePresetType find(int v) {
            PictureStylePresetType settingsDefinitions$PictureStylePresetType0 = PictureStylePresetType.UNKNOWN;
            for(int v1 = 0; v1 < PictureStylePresetType.values().length; ++v1) {
                if(PictureStylePresetType.values()[v1]._equals(v)) {
                    return PictureStylePresetType.values()[v1];
                }
            }
            return settingsDefinitions$PictureStylePresetType0;
        }

        public int value() {
            return this.value;
        }

        public static PictureStylePresetType valueOf(String s) {
        }

        public static PictureStylePresetType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlaybackDeletionState extends Enum {
        private static final PlaybackDeletionState[] $VALUES;
        public static final enum PlaybackDeletionState DELETING;
        public static final enum PlaybackDeletionState FAILED;
        public static final enum PlaybackDeletionState NONE;
        public static final enum PlaybackDeletionState SUCCESSFUL;
        public static final enum PlaybackDeletionState UNKNOWN;
        private final int value;

        static {
        }

        private PlaybackDeletionState(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static PlaybackDeletionState find(int v) {
        }

        public int value() {
        }

        public static PlaybackDeletionState valueOf(String s) {
        }

        public static PlaybackDeletionState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlaybackMode extends Enum {
        private static final PlaybackMode[] $VALUES;
        public static final enum PlaybackMode MEDIA_FILE_DOWNLOAD;
        public static final enum PlaybackMode MULTIPLE_FILES_EDIT;
        public static final enum PlaybackMode MULTIPLE_MEDIA_FILE_PREVIEW;
        public static final enum PlaybackMode SINGLE_PHOTO_PREVIEW;
        public static final enum PlaybackMode SINGLE_VIDEO_PLAYBACK_PAUSED;
        public static final enum PlaybackMode SINGLE_VIDEO_PLAYBACK_START;
        public static final enum PlaybackMode UNKNOWN;
        private final int value;

        static {
        }

        private PlaybackMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static PlaybackMode find(int v) {
        }

        public int value() {
        }

        public static PlaybackMode valueOf(String s) {
            return (PlaybackMode)Enum.valueOf(PlaybackMode.class, s);
        }

        public static PlaybackMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SDCardOperationState extends Enum {
        private static final SDCardOperationState[] $VALUES;
        public static final enum SDCardOperationState BUSY;
        public static final enum SDCardOperationState FORMATTING;
        public static final enum SDCardOperationState FORMAT_NEEDED;
        public static final enum SDCardOperationState FORMAT_RECOMMENDED;
        public static final enum SDCardOperationState FULL;
        public static final enum SDCardOperationState INITIALIZING;
        public static final enum SDCardOperationState INVALID;
        public static final enum SDCardOperationState INVALID_FILE_SYSTEM;
        public static final enum SDCardOperationState NORMAL;
        public static final enum SDCardOperationState NOT_INSERTED;
        public static final enum SDCardOperationState NO_REMAIN_FILE_INDICES;
        public static final enum SDCardOperationState READ_ONLY;
        public static final enum SDCardOperationState RECOVERING_FILES;
        public static final enum SDCardOperationState SLOW;
        public static final enum SDCardOperationState UNKNOWN;
        public static final enum SDCardOperationState UNKNOWN_ERROR;
        public static final enum SDCardOperationState USB_CONNECTED;
        public static final enum SDCardOperationState WRITING_SLOWLY;
        private int data;

        static {
        }

        private SDCardOperationState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static SDCardOperationState find(int v) {
            SDCardOperationState settingsDefinitions$SDCardOperationState0 = SDCardOperationState.UNKNOWN;
            for(int v1 = 0; v1 < SDCardOperationState.values().length; ++v1) {
                if(SDCardOperationState.values()[v1]._equals(v)) {
                    return SDCardOperationState.values()[v1];
                }
            }
            return settingsDefinitions$SDCardOperationState0;
        }

        public int value() {
        }

        public static SDCardOperationState valueOf(String s) {
        }

        public static SDCardOperationState[] values() {
        }
    }

    public static class SSDClipFileName {
        private final int clipID;
        private String equipmentLabel;
        private final int reelID;

        public SSDClipFileName(String s, int v, int v1) {
            this.equipmentLabel = s.toUpperCase();
            this.reelID = v;
            this.clipID = v1;
        }

        @Override
        public boolean equals(Object object0) {
        }

        public int getClipID() {
        }

        public String getEquipmentLabel() {
        }

        public int getReelID() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SSDColor extends Enum {
        private static final SSDColor[] $VALUES;
        public static final enum SSDColor CINE_LIKE;
        public static final enum SSDColor DLOG;
        public static final enum SSDColor RAW_COLOR;
        public static final enum SSDColor REC709;
        public static final enum SSDColor STANDARD;
        public static final enum SSDColor UNKNOWN;
        private final int value;

        static {
            SSDColor.STANDARD = new SSDColor("STANDARD", 0, 0);
            SSDColor.DLOG = new SSDColor("DLOG", 1, 1);
            SSDColor.REC709 = new SSDColor("REC709", 2, 2);
            SSDColor.CINE_LIKE = new SSDColor("CINE_LIKE", 3, 3);
            SSDColor.RAW_COLOR = new SSDColor("RAW_COLOR", 4, 0xFE);
            SSDColor.UNKNOWN = new SSDColor("UNKNOWN", 5, 0xFF);
            SSDColor.$VALUES = new SSDColor[]{SSDColor.STANDARD, SSDColor.DLOG, SSDColor.REC709, SSDColor.CINE_LIKE, SSDColor.RAW_COLOR, SSDColor.UNKNOWN};
        }

        private SSDColor(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static SSDColor find(int v) {
        }

        public int value() {
        }

        public static SSDColor valueOf(String s) {
        }

        public static SSDColor[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SSDLegacyColor extends Enum {
        private static final SSDLegacyColor[] $VALUES;
        public static final enum SSDLegacyColor D_CINELIKE;
        public static final enum SSDLegacyColor D_COLOR_1;
        public static final enum SSDLegacyColor D_COLOR_3;
        public static final enum SSDLegacyColor D_Color_2;
        public static final enum SSDLegacyColor D_LOG;
        public static final enum SSDLegacyColor NONE;
        public static final enum SSDLegacyColor UNKNOWN;
        private final int value;

        static {
            SSDLegacyColor.NONE = new SSDLegacyColor("NONE", 0, 0);
            SSDLegacyColor.D_CINELIKE = new SSDLegacyColor("D_CINELIKE", 1, 44);
            SSDLegacyColor.D_LOG = new SSDLegacyColor("D_LOG", 2, 45);
            SSDLegacyColor.D_COLOR_1 = new SSDLegacyColor("D_COLOR_1", 3, 46);
            SSDLegacyColor.D_Color_2 = new SSDLegacyColor("D_Color_2", 4, 0x2F);
            SSDLegacyColor.D_COLOR_3 = new SSDLegacyColor("D_COLOR_3", 5, 0x30);
            SSDLegacyColor.UNKNOWN = new SSDLegacyColor("UNKNOWN", 6, 0xFF);
            SSDLegacyColor.$VALUES = new SSDLegacyColor[]{SSDLegacyColor.NONE, SSDLegacyColor.D_CINELIKE, SSDLegacyColor.D_LOG, SSDLegacyColor.D_COLOR_1, SSDLegacyColor.D_Color_2, SSDLegacyColor.D_COLOR_3, SSDLegacyColor.UNKNOWN};
        }

        private SSDLegacyColor(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static SSDLegacyColor find(int v) {
        }

        public int value() {
        }

        public static SSDLegacyColor valueOf(String s) {
        }

        public static SSDLegacyColor[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SensorCleaningState extends Enum {
        private static final SensorCleaningState[] $VALUES;
        public static final enum SensorCleaningState CLEANING;
        public static final enum SensorCleaningState FINISHING;
        public static final enum SensorCleaningState IDLE;
        public static final enum SensorCleaningState INITIATING;
        public static final enum SensorCleaningState READY;
        public static final enum SensorCleaningState UNKNOWN;
        public static final enum SensorCleaningState WAITING_FOR_LENS_REMOUNT;
        public static final enum SensorCleaningState WAITING_FOR_LENS_REMOVAL;
        private final int value;

        static {
        }

        private SensorCleaningState(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static SensorCleaningState find(int v) {
        }

        public int value() {
        }

        public static SensorCleaningState valueOf(String s) {
        }

        public static SensorCleaningState[] values() {
        }
    }

    public static enum ShootPhotoMode {
        SINGLE(0, TYPE.SINGLE),
        HDR(1, TYPE.HDR),
        BURST(2, TYPE.BURST),
        AEB(3, TYPE.AEB),
        INTERVAL(4, TYPE.TIME),
        TIME_LAPSE(5, TYPE.TIME),
        PANORAMA(6, TYPE.APP_FULLVIEW),
        RAW_BURST(7, TYPE.RAWBURST),
        SHALLOW_FOCUS(8, TYPE.BOKEH),
        EHDR(9, TYPE.HDR_PLUS),
        HYPER_LIGHT(10, TYPE.HYPER_NIGHT),
        HYPER_LAPSE(11, TYPE.HYPER_LAPSE),
        SUPER_RESOLUTION(13, TYPE.SUPER_RESOLUTION),
        UNKNOWN(0xFF, TYPE.OTHER);

        private final TYPE type;
        private final int value;

        private ShootPhotoMode(int v1, TYPE dataCameraSetPhoto$TYPE0) {
            this.value = v1;
            this.type = dataCameraSetPhoto$TYPE0;
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static ShootPhotoMode find(int v) {
            ShootPhotoMode settingsDefinitions$ShootPhotoMode0 = ShootPhotoMode.INTERVAL;
            for(int v1 = 0; v1 < ShootPhotoMode.values().length; ++v1) {
                if(ShootPhotoMode.values()[v1]._equals(v)) {
                    return ShootPhotoMode.values()[v1];
                }
            }
            return settingsDefinitions$ShootPhotoMode0;
        }

        public static ShootPhotoMode find(TYPE dataCameraSetPhoto$TYPE0) {
            if(dataCameraSetPhoto$TYPE0 == null) {
                return ShootPhotoMode.SINGLE;
            }
            ShootPhotoMode settingsDefinitions$ShootPhotoMode0 = ShootPhotoMode.SINGLE;
            for(int v = 0; v < ShootPhotoMode.values().length; ++v) {
                if(ShootPhotoMode.values()[v].getInternalTypeValue() == dataCameraSetPhoto$TYPE0.value()) {
                    return ShootPhotoMode.values()[v];
                }
            }
            return settingsDefinitions$ShootPhotoMode0;
        }

        public int getInternalTypeValue() {
            return this.type == null ? -1 : this.type.value();
        }

        public int value() {
            return this.value;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ShutterSpeed extends Enum {
        private static final ShutterSpeed[] $VALUES;
        public static final enum ShutterSpeed SHUTTER_SPEED_1;
        public static final enum ShutterSpeed SHUTTER_SPEED_10;
        public static final enum ShutterSpeed SHUTTER_SPEED_13;
        public static final enum ShutterSpeed SHUTTER_SPEED_15;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_10;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_100;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_1000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_10000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_120;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_125;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_1250;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_12800;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_12_DOT_5;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_15;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_1500;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_160;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_1600;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_16000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_180;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_1_DOT_25;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_1_DOT_67;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_2;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_20;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_200;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_2000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_20000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_240;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_25;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_250;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_2500;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_2_DOT_5;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_3;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_30;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_3000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_320;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_3200;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_350;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_4;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_40;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_400;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_4000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_5;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_50;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_500;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_5000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_60;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_6000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_640;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_6400;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_6_DOT_25;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_725;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_8;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_80;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_800;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_8000;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_90;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_DOT_3;
        public static final enum ShutterSpeed SHUTTER_SPEED_1_DOT_6;
        public static final enum ShutterSpeed SHUTTER_SPEED_2;
        public static final enum ShutterSpeed SHUTTER_SPEED_20;
        public static final enum ShutterSpeed SHUTTER_SPEED_25;
        public static final enum ShutterSpeed SHUTTER_SPEED_2_DOT_5;
        public static final enum ShutterSpeed SHUTTER_SPEED_3;
        public static final enum ShutterSpeed SHUTTER_SPEED_30;
        public static final enum ShutterSpeed SHUTTER_SPEED_3_DOT_2;
        public static final enum ShutterSpeed SHUTTER_SPEED_4;
        public static final enum ShutterSpeed SHUTTER_SPEED_5;
        public static final enum ShutterSpeed SHUTTER_SPEED_6;
        public static final enum ShutterSpeed SHUTTER_SPEED_7;
        public static final enum ShutterSpeed SHUTTER_SPEED_8;
        public static final enum ShutterSpeed SHUTTER_SPEED_9;
        public static final enum ShutterSpeed UNKNOWN;
        private final float shutterSpeed;

        static {
        }

        private ShutterSpeed(String s, int v, float f) {
            super(s, v);
            this.shutterSpeed = f;
        }

        public static ShutterSpeed find(float f) {
        }

        public float value() {
        }

        public static ShutterSpeed valueOf(String s) {
        }

        public static ShutterSpeed[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SpectrumBand extends Enum {
        private static final SpectrumBand[] $VALUES;
        public static final enum SpectrumBand BLUE;
        public static final enum SpectrumBand GREEN;
        public static final enum SpectrumBand NEAR_INFRARED;
        public static final enum SpectrumBand RED;
        public static final enum SpectrumBand RED_EDGE;
        public static final enum SpectrumBand UNKNOWN;
        private int band;

        static {
        }

        private SpectrumBand(String s, int v, int v1) {
            super(s, v);
            this.band = v1;
        }

        public static SpectrumBand find(int v) {
        }

        public int value() {
        }

        public static SpectrumBand valueOf(String s) {
        }

        public static SpectrumBand[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StorageLocation extends Enum {
        private static final StorageLocation[] $VALUES;
        public static final enum StorageLocation INTERNAL_STORAGE;
        public static final enum StorageLocation SDCARD;
        public static final enum StorageLocation UNKNOWN;
        private int value;

        static {
        }

        private StorageLocation(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static StorageLocation find(int v) {
        }

        public int value() {
        }

        public static StorageLocation valueOf(String s) {
        }

        public static StorageLocation[] values() {
            return (StorageLocation[])StorageLocation.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StreamQuality extends Enum {
        private static final StreamQuality[] $VALUES;
        public static final enum StreamQuality HIGH_QUALITY;
        public static final enum StreamQuality NORMAL;

        static {
            StreamQuality.NORMAL = new StreamQuality("NORMAL", 0);
            StreamQuality.HIGH_QUALITY = new StreamQuality("HIGH_QUALITY", 1);
            StreamQuality.$VALUES = new StreamQuality[]{StreamQuality.NORMAL, StreamQuality.HIGH_QUALITY};
        }

        private StreamQuality(String s, int v) {
        }

        public static StreamQuality valueOf(String s) {
            return (StreamQuality)Enum.valueOf(StreamQuality.class, s);
        }

        public static StreamQuality[] values() {
            return (StreamQuality[])StreamQuality.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SuperResolutionStatus extends Enum {
        private static final SuperResolutionStatus[] $VALUES;
        public static final enum SuperResolutionStatus EXIT_GIMBAL_ABNORMAL_MOVE;
        public static final enum SuperResolutionStatus EXIT_GIMBAL_BLOCK;
        public static final enum SuperResolutionStatus EXIT_OUT_OF_STORAGE;
        public static final enum SuperResolutionStatus EXIT_SHOOT_FAIL;
        public static final enum SuperResolutionStatus FINISH;
        public static final enum SuperResolutionStatus IN_PROGRESS;
        public static final enum SuperResolutionStatus SELECTING;
        public static final enum SuperResolutionStatus TIP_GIMBAL_OUT_OF_RANGE;
        public static final enum SuperResolutionStatus TIP_OUT_OF_ZOOM;
        public static final enum SuperResolutionStatus UNKNOWN;
        private int value;

        static {
        }

        private SuperResolutionStatus(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static SuperResolutionStatus find(int v) {
        }

        public int value() {
        }

        public static SuperResolutionStatus valueOf(String s) {
        }

        public static SuperResolutionStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TapZoomState extends Enum {
        private static final TapZoomState[] $VALUES;
        public static final enum TapZoomState IDLE;
        public static final enum TapZoomState ZOOM_IN;
        public static final enum TapZoomState ZOOM_LIMITED;
        public static final enum TapZoomState ZOOM_OUT;
        private final int value;

        static {
        }

        private TapZoomState(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static TapZoomState find(int v) {
        }

        public int value() {
            return this.value;
        }

        public static TapZoomState valueOf(String s) {
            return (TapZoomState)Enum.valueOf(TapZoomState.class, s);
        }

        public static TapZoomState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TemperatureUnit extends Enum {
        private static final TemperatureUnit[] $VALUES;
        public static final enum TemperatureUnit CELSIUS;
        public static final enum TemperatureUnit FAHRENHEIT;
        public static final enum TemperatureUnit OTHER;
        private int data;

        static {
        }

        private TemperatureUnit(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TemperatureUnit find(int v) {
        }

        public int value() {
        }

        public static TemperatureUnit valueOf(String s) {
            return (TemperatureUnit)Enum.valueOf(TemperatureUnit.class, s);
        }

        public static TemperatureUnit[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalCustomExternalSceneSettingsProfile extends Enum {
        private static final ThermalCustomExternalSceneSettingsProfile[] $VALUES;
        public static final enum ThermalCustomExternalSceneSettingsProfile PROFILE_1;
        public static final enum ThermalCustomExternalSceneSettingsProfile PROFILE_2;
        public static final enum ThermalCustomExternalSceneSettingsProfile PROFILE_3;
        public static final enum ThermalCustomExternalSceneSettingsProfile UNKNOWN;
        private final int value;

        static {
        }

        private ThermalCustomExternalSceneSettingsProfile(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static ThermalCustomExternalSceneSettingsProfile find(int v) {
        }

        public int value() {
        }

        public static ThermalCustomExternalSceneSettingsProfile valueOf(String s) {
        }

        public static ThermalCustomExternalSceneSettingsProfile[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalDigitalZoomFactor extends Enum {
        private static final ThermalDigitalZoomFactor[] $VALUES;
        public static final enum ThermalDigitalZoomFactor UNKNOWN;
        public static final enum ThermalDigitalZoomFactor X_1;
        public static final enum ThermalDigitalZoomFactor X_16;
        public static final enum ThermalDigitalZoomFactor X_2;
        public static final enum ThermalDigitalZoomFactor X_4;
        public static final enum ThermalDigitalZoomFactor X_8;
        private final int value;

        static {
            ThermalDigitalZoomFactor.X_1 = new ThermalDigitalZoomFactor("X_1", 0, 0);
            ThermalDigitalZoomFactor.X_2 = new ThermalDigitalZoomFactor("X_2", 1, 1);
            ThermalDigitalZoomFactor.X_4 = new ThermalDigitalZoomFactor("X_4", 2, 2);
            ThermalDigitalZoomFactor.X_8 = new ThermalDigitalZoomFactor("X_8", 3, 3);
            ThermalDigitalZoomFactor.X_16 = new ThermalDigitalZoomFactor("X_16", 4, 4);
            ThermalDigitalZoomFactor.UNKNOWN = new ThermalDigitalZoomFactor("UNKNOWN", 5, 0xFF);
            ThermalDigitalZoomFactor.$VALUES = new ThermalDigitalZoomFactor[]{ThermalDigitalZoomFactor.X_1, ThermalDigitalZoomFactor.X_2, ThermalDigitalZoomFactor.X_4, ThermalDigitalZoomFactor.X_8, ThermalDigitalZoomFactor.X_16, ThermalDigitalZoomFactor.UNKNOWN};
        }

        private ThermalDigitalZoomFactor(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public int value() {
        }

        public static ThermalDigitalZoomFactor valueOf(String s) {
        }

        public static ThermalDigitalZoomFactor[] values() {
            return (ThermalDigitalZoomFactor[])ThermalDigitalZoomFactor.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalFFCMode extends Enum {
        private static final ThermalFFCMode[] $VALUES;
        public static final enum ThermalFFCMode AUTO;
        public static final enum ThermalFFCMode MANUAL;
        public static final enum ThermalFFCMode UNKNOWN;
        private final int value;

        static {
        }

        private ThermalFFCMode(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        public static ThermalFFCMode find(int v) {
        }

        public int value() {
        }

        public static ThermalFFCMode valueOf(String s) {
        }

        public static ThermalFFCMode[] values() {
            return (ThermalFFCMode[])ThermalFFCMode.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalFrameRateUpperBound extends Enum {
        private static final ThermalFrameRateUpperBound[] $VALUES;
        public static final enum ThermalFrameRateUpperBound UNKNOWN;
        public static final enum ThermalFrameRateUpperBound UPPER_BOUND_30_HZ;
        public static final enum ThermalFrameRateUpperBound UPPER_BOUND_8_DOT_3_HZ;
        private final int value;

        static {
        }

        private ThermalFrameRateUpperBound(String s, int v, int v1) {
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
            return (ThermalFrameRateUpperBound[])ThermalFrameRateUpperBound.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalGainMode extends Enum {
        private static final ThermalGainMode[] $VALUES;
        public static final enum ThermalGainMode AUTO;
        public static final enum ThermalGainMode HIGH;
        public static final enum ThermalGainMode LOW;
        public static final enum ThermalGainMode UNKNOWN;
        private final int value;

        static {
        }

        private ThermalGainMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static ThermalGainMode find(int v) {
        }

        public int value() {
        }

        public static ThermalGainMode valueOf(String s) {
        }

        public static ThermalGainMode[] values() {
            return (ThermalGainMode[])ThermalGainMode.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalIsothermUnit extends Enum {
        private static final ThermalIsothermUnit[] $VALUES;
        public static final enum ThermalIsothermUnit CELSIUS;
        public static final enum ThermalIsothermUnit PERCENTAGE;
        public static final enum ThermalIsothermUnit UNKNOWN;
        private final int value;

        static {
        }

        private ThermalIsothermUnit(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        public static ThermalIsothermUnit find(int v) {
            ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0 = ThermalIsothermUnit.UNKNOWN;
            for(int v1 = 0; v1 < ThermalIsothermUnit.values().length; ++v1) {
                if(ThermalIsothermUnit.values()[v1]._equals(v)) {
                    return ThermalIsothermUnit.values()[v1];
                }
            }
            return settingsDefinitions$ThermalIsothermUnit0;
        }

        public int value() {
        }

        public static ThermalIsothermUnit valueOf(String s) {
        }

        public static ThermalIsothermUnit[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalLensFocalLength extends Enum {
        private static final ThermalLensFocalLength[] $VALUES;
        public static final enum ThermalLensFocalLength LENGTH_13_MM;
        public static final enum ThermalLensFocalLength LENGTH_19_MM;
        public static final enum ThermalLensFocalLength LENGTH_25_MM;
        public static final enum ThermalLensFocalLength LENGTH_50_MM;
        public static final enum ThermalLensFocalLength LENGTH_6_DOT_8_MM;
        public static final enum ThermalLensFocalLength LENGTH_7_DOT_5_MM;
        public static final enum ThermalLensFocalLength LENGTH_9_MM;
        public static final enum ThermalLensFocalLength UNKNOWN;
        private final int value;

        static {
            ThermalLensFocalLength.LENGTH_6_DOT_8_MM = new ThermalLensFocalLength("LENGTH_6_DOT_8_MM", 0, 0);
            ThermalLensFocalLength.LENGTH_7_DOT_5_MM = new ThermalLensFocalLength("LENGTH_7_DOT_5_MM", 1, 1);
            ThermalLensFocalLength.LENGTH_9_MM = new ThermalLensFocalLength("LENGTH_9_MM", 2, 2);
            ThermalLensFocalLength.LENGTH_13_MM = new ThermalLensFocalLength("LENGTH_13_MM", 3, 3);
            ThermalLensFocalLength.LENGTH_19_MM = new ThermalLensFocalLength("LENGTH_19_MM", 4, 4);
            ThermalLensFocalLength.LENGTH_25_MM = new ThermalLensFocalLength("LENGTH_25_MM", 5, 5);
            ThermalLensFocalLength.LENGTH_50_MM = new ThermalLensFocalLength("LENGTH_50_MM", 6, 6);
            ThermalLensFocalLength.UNKNOWN = new ThermalLensFocalLength("UNKNOWN", 7, 0xFF);
            ThermalLensFocalLength.$VALUES = new ThermalLensFocalLength[]{ThermalLensFocalLength.LENGTH_6_DOT_8_MM, ThermalLensFocalLength.LENGTH_7_DOT_5_MM, ThermalLensFocalLength.LENGTH_9_MM, ThermalLensFocalLength.LENGTH_13_MM, ThermalLensFocalLength.LENGTH_19_MM, ThermalLensFocalLength.LENGTH_25_MM, ThermalLensFocalLength.LENGTH_50_MM, ThermalLensFocalLength.UNKNOWN};
        }

        private ThermalLensFocalLength(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public int value() {
        }

        public static ThermalLensFocalLength valueOf(String s) {
        }

        public static ThermalLensFocalLength[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalPalette extends Enum {
        private static final ThermalPalette[] $VALUES;
        public static final enum ThermalPalette ARCTIC;
        public static final enum ThermalPalette BLACK_HOT;
        public static final enum ThermalPalette COLD_SPOT;
        public static final enum ThermalPalette COLOR_1;
        public static final enum ThermalPalette COLOR_2;
        public static final enum ThermalPalette FUSION;
        public static final enum ThermalPalette GLOWBOW;
        public static final enum ThermalPalette GRAY;
        public static final enum ThermalPalette GREEN_HOT;
        public static final enum ThermalPalette HOT_METAL;
        public static final enum ThermalPalette HOT_SPOT;
        public static final enum ThermalPalette ICE_FIRE;
        public static final enum ThermalPalette IRONBOW_1;
        public static final enum ThermalPalette IRONBOW_2;
        public static final enum ThermalPalette RAIN;
        public static final enum ThermalPalette RAINBOW;
        public static final enum ThermalPalette RAINBOW2;
        public static final enum ThermalPalette RED_HOT;
        public static final enum ThermalPalette SEPIA;
        public static final enum ThermalPalette UNKNOWN;
        public static final enum ThermalPalette WHITE_HOT;
        private final int innerValue;
        private final int value;

        static {
        }

        private ThermalPalette(String s, int v, int v1, int v2) {
        }

        private boolean _equals(int v) {
        }

        private boolean _innerEquals(int v) {
            return this.innerValue == v;
        }

        public static ThermalPalette find(int v) {
            ThermalPalette settingsDefinitions$ThermalPalette0 = ThermalPalette.UNKNOWN;
            for(int v1 = 0; v1 < ThermalPalette.values().length; ++v1) {
                if(ThermalPalette.values()[v1]._equals(v)) {
                    return ThermalPalette.values()[v1];
                }
            }
            return settingsDefinitions$ThermalPalette0;
        }

        public int getInnerValue() {
            return this.innerValue;
        }

        public static ThermalPalette innerFind(int v) {
        }

        public int value() {
        }

        public static ThermalPalette valueOf(String s) {
        }

        public static ThermalPalette[] values() {
            return (ThermalPalette[])ThermalPalette.$VALUES.clone();
        }
    }

    public static class ThermalProfile {
        public static final class dji.common.camera.SettingsDefinitions.ThermalProfile.Builder {
            private ThermalLensFocalLength focalLength;
            private ThermalFrameRateUpperBound frameRateUpperBound;
            private ThermalResolution resolution;
            private ThermalVersion version;

            static ThermalResolution access$500(dji.common.camera.SettingsDefinitions.ThermalProfile.Builder settingsDefinitions$ThermalProfile$Builder0) {
                return settingsDefinitions$ThermalProfile$Builder0.resolution;
            }

            static ThermalFrameRateUpperBound access$600(dji.common.camera.SettingsDefinitions.ThermalProfile.Builder settingsDefinitions$ThermalProfile$Builder0) {
            }

            static ThermalLensFocalLength access$700(dji.common.camera.SettingsDefinitions.ThermalProfile.Builder settingsDefinitions$ThermalProfile$Builder0) {
                return settingsDefinitions$ThermalProfile$Builder0.focalLength;
            }

            static ThermalVersion access$800(dji.common.camera.SettingsDefinitions.ThermalProfile.Builder settingsDefinitions$ThermalProfile$Builder0) {
            }

            public ThermalProfile build() {
            }

            public dji.common.camera.SettingsDefinitions.ThermalProfile.Builder focalLength(ThermalLensFocalLength settingsDefinitions$ThermalLensFocalLength0) {
            }

            public dji.common.camera.SettingsDefinitions.ThermalProfile.Builder frameRateUpperBound(ThermalFrameRateUpperBound settingsDefinitions$ThermalFrameRateUpperBound0) {
                this.frameRateUpperBound = settingsDefinitions$ThermalFrameRateUpperBound0;
                return this;
            }

            public dji.common.camera.SettingsDefinitions.ThermalProfile.Builder resolution(ThermalResolution settingsDefinitions$ThermalResolution0) {
            }

            public dji.common.camera.SettingsDefinitions.ThermalProfile.Builder version(ThermalVersion thermalVersion0) {
            }
        }

        private final ThermalLensFocalLength focalLength;
        private final ThermalFrameRateUpperBound frameRateUpperBound;
        private final ThermalResolution resolution;
        private final ThermalVersion version;

        public ThermalProfile(dji.common.camera.SettingsDefinitions.ThermalProfile.Builder settingsDefinitions$ThermalProfile$Builder0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public ThermalLensFocalLength getFocalLength() {
        }

        public ThermalFrameRateUpperBound getFrameRateUpperBound() {
            return this.frameRateUpperBound;
        }

        public ThermalResolution getResolution() {
            return this.resolution;
        }

        public ThermalVersion getVersion() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalROI extends Enum {
        private static final ThermalROI[] $VALUES;
        public static final enum ThermalROI FULL;
        public static final enum ThermalROI SKY_EXCLUDED_33;
        public static final enum ThermalROI SKY_EXCLUDED_50;
        public static final enum ThermalROI UNKNOWN;
        private final int innerValue;
        private final int value;

        static {
        }

        private ThermalROI(String s, int v, int v1, int v2) {
        }

        private boolean _equals(int v) {
        }

        private boolean _innerEquals(int v) {
        }

        public static ThermalROI find(int v) {
        }

        public int getInnerValue() {
        }

        public static ThermalROI innerFind(int v) {
        }

        public int value() {
        }

        public static ThermalROI valueOf(String s) {
        }

        public static ThermalROI[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalResolution extends Enum {
        private static final ThermalResolution[] $VALUES;
        public static final enum ThermalResolution RESOLUTION_1024x768;
        public static final enum ThermalResolution RESOLUTION_336x256;
        public static final enum ThermalResolution RESOLUTION_384x288;
        public static final enum ThermalResolution RESOLUTION_640x512;
        public static final enum ThermalResolution UNKNOWN;
        private final int value;

        static {
        }

        private ThermalResolution(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public int value() {
        }

        public static ThermalResolution valueOf(String s) {
            return (ThermalResolution)Enum.valueOf(ThermalResolution.class, s);
        }

        public static ThermalResolution[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermalScene extends Enum {
        private static final ThermalScene[] $VALUES;
        public static final enum ThermalScene DEFAULT;
        public static final enum ThermalScene INDOOR;
        public static final enum ThermalScene INSPECTION;
        public static final enum ThermalScene LINEAR;
        public static final enum ThermalScene MANUAL;
        public static final enum ThermalScene OUTDOOR;
        public static final enum ThermalScene PROFILE_1;
        public static final enum ThermalScene PROFILE_2;
        public static final enum ThermalScene PROFILE_3;
        public static final enum ThermalScene SEA_SKY;
        public static final enum ThermalScene UNKNOWN;
        private final int innerValue;
        private final int value;

        static {
        }

        private ThermalScene(String s, int v, int v1, int v2) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        private boolean _innerEquals(int v) {
        }

        public static ThermalScene find(int v) {
        }

        public int getInnerValue() {
            return this.innerValue;
        }

        public static ThermalScene innerFind(int v) {
        }

        public int value() {
            return this.value;
        }

        public static ThermalScene valueOf(String s) {
        }

        public static ThermalScene[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoFileCompressionStandard extends Enum {
        private static final VideoFileCompressionStandard[] $VALUES;
        public static final enum VideoFileCompressionStandard H264;
        public static final enum VideoFileCompressionStandard H265;
        public static final enum VideoFileCompressionStandard Unknown;
        private final int ordinalValue;
        private final int value;

        static {
        }

        private VideoFileCompressionStandard(String s, int v, int v1, int v2) {
        }

        private boolean _equals(int v) {
        }

        public static VideoFileCompressionStandard find(int v) {
        }

        public int value() {
        }

        public static VideoFileCompressionStandard valueOf(String s) {
        }

        public static VideoFileCompressionStandard[] values() {
            return (VideoFileCompressionStandard[])VideoFileCompressionStandard.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoFileFormat extends Enum {
        private static final VideoFileFormat[] $VALUES;
        public static final enum VideoFileFormat MOV;
        public static final enum VideoFileFormat MP4;
        public static final enum VideoFileFormat SEQ;
        public static final enum VideoFileFormat TIFF_SEQ;
        public static final enum VideoFileFormat UNKNOWN;
        private final int value;

        static {
        }

        private VideoFileFormat(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static VideoFileFormat find(int v) {
        }

        public int value() {
        }

        public static VideoFileFormat valueOf(String s) {
        }

        public static VideoFileFormat[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoFov extends Enum {
        private static final VideoFov[] $VALUES;
        public static final enum VideoFov DEFAULT;
        public static final enum VideoFov MIDDLE;
        public static final enum VideoFov NARROW;
        public static final enum VideoFov UNKNOWN;
        public static final enum VideoFov WIDE;
        private final int value;

        static {
            VideoFov.DEFAULT = new VideoFov("DEFAULT", 0, 0);
            VideoFov.MIDDLE = new VideoFov("MIDDLE", 1, 1);
            VideoFov.NARROW = new VideoFov("NARROW", 2, 2);
            VideoFov.WIDE = new VideoFov("WIDE", 3, 3);
            VideoFov.UNKNOWN = new VideoFov("UNKNOWN", 4, 0xFF);
            VideoFov.$VALUES = new VideoFov[]{VideoFov.DEFAULT, VideoFov.MIDDLE, VideoFov.NARROW, VideoFov.WIDE, VideoFov.UNKNOWN};
        }

        private VideoFov(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static VideoFov find(int v) {
            VideoFov settingsDefinitions$VideoFov0 = VideoFov.UNKNOWN;
            for(int v1 = 0; v1 < VideoFov.values().length; ++v1) {
                if(VideoFov.values()[v1]._equals(v)) {
                    return VideoFov.values()[v1];
                }
            }
            return settingsDefinitions$VideoFov0;
        }

        public int value() {
        }

        public static VideoFov valueOf(String s) {
        }

        public static VideoFov[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoFrameRate extends Enum {
        private static final VideoFrameRate[] $VALUES;
        public static final enum VideoFrameRate FRAME_RATE_100_FPS;
        public static final enum VideoFrameRate FRAME_RATE_120_FPS;
        public static final enum VideoFrameRate FRAME_RATE_23_DOT_976_FPS;
        public static final enum VideoFrameRate FRAME_RATE_240_FPS;
        public static final enum VideoFrameRate FRAME_RATE_24_FPS;
        public static final enum VideoFrameRate FRAME_RATE_25_FPS;
        public static final enum VideoFrameRate FRAME_RATE_29_DOT_970_FPS;
        public static final enum VideoFrameRate FRAME_RATE_30_FPS;
        public static final enum VideoFrameRate FRAME_RATE_47_DOT_950_FPS;
        public static final enum VideoFrameRate FRAME_RATE_48_FPS;
        public static final enum VideoFrameRate FRAME_RATE_50_FPS;
        public static final enum VideoFrameRate FRAME_RATE_59_DOT_940_FPS;
        public static final enum VideoFrameRate FRAME_RATE_60_FPS;
        public static final enum VideoFrameRate FRAME_RATE_7_DOT_5_FPS;
        public static final enum VideoFrameRate FRAME_RATE_8_DOT_7_FPS;
        public static final enum VideoFrameRate FRAME_RATE_90_FPS;
        public static final enum VideoFrameRate FRAME_RATE_96_FPS;
        public static final enum VideoFrameRate UNKNOWN;
        private final int cmdValue;
        private final int value;

        static {
        }

        private VideoFrameRate(String s, int v, int v1, int v2) {
        }

        private boolean _equals(int v) {
        }

        public int cmdValue() {
            return this.cmdValue;
        }

        private boolean cmdValueEquals(int v) {
        }

        public static VideoFrameRate find(int v) {
        }

        public static VideoFrameRate findFrameRateWithCmdValue(int v) {
        }

        public int value() {
        }

        public static VideoFrameRate valueOf(String s) {
            return (VideoFrameRate)Enum.valueOf(VideoFrameRate.class, s);
        }

        public static VideoFrameRate[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoResolution extends Enum {
        private static final VideoResolution[] $VALUES;
        public static final enum VideoResolution NO_SSD_VIDEO;
        public static final enum VideoResolution RESOLUTION_1280x720;
        public static final enum VideoResolution RESOLUTION_1920x1080;
        public static final enum VideoResolution RESOLUTION_2048x1080;
        public static final enum VideoResolution RESOLUTION_2688x1512;
        public static final enum VideoResolution RESOLUTION_2704x1520;
        public static final enum VideoResolution RESOLUTION_2720x1530;
        public static final enum VideoResolution RESOLUTION_336x256;
        public static final enum VideoResolution RESOLUTION_3712x2088;
        public static final enum VideoResolution RESOLUTION_3840x1572;
        public static final enum VideoResolution RESOLUTION_3840x2160;
        public static final enum VideoResolution RESOLUTION_3944x2088;
        public static final enum VideoResolution RESOLUTION_4096x2160;
        public static final enum VideoResolution RESOLUTION_4608x2160;
        public static final enum VideoResolution RESOLUTION_4608x2592;
        public static final enum VideoResolution RESOLUTION_5280x2160;
        public static final enum VideoResolution RESOLUTION_5280x2972;
        public static final enum VideoResolution RESOLUTION_5760X3240;
        public static final enum VideoResolution RESOLUTION_6016X3200;
        public static final enum VideoResolution RESOLUTION_640x360;
        public static final enum VideoResolution RESOLUTION_640x480;
        public static final enum VideoResolution RESOLUTION_640x512;
        public static final enum VideoResolution RESOLUTION_720x576;
        public static final enum VideoResolution RESOLUTION_MAX;
        public static final enum VideoResolution UNKNOWN;
        private final int cmdValue;
        private final int ratio;
        private final int value;

        static {
        }

        private VideoResolution(String s, int v, int v1, int v2, int v3) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public int cmdValue() {
        }

        private boolean equalCmdValue(int v) {
        }

        public static VideoResolution find(int v) {
            VideoResolution settingsDefinitions$VideoResolution0 = VideoResolution.UNKNOWN;
            for(int v1 = 0; v1 < VideoResolution.values().length; ++v1) {
                if(VideoResolution.values()[v1]._equals(v)) {
                    return VideoResolution.values()[v1];
                }
            }
            return settingsDefinitions$VideoResolution0;
        }

        public static VideoResolution findWithCmdValue(int v) {
            VideoResolution settingsDefinitions$VideoResolution0 = VideoResolution.UNKNOWN;
            for(int v1 = 0; v1 < VideoResolution.values().length; ++v1) {
                if(VideoResolution.values()[v1].equalCmdValue(v)) {
                    return VideoResolution.values()[v1];
                }
            }
            return settingsDefinitions$VideoResolution0;
        }

        public int ratio() {
            return this.ratio;
        }

        public int value() {
        }

        public static VideoResolution valueOf(String s) {
            return (VideoResolution)Enum.valueOf(VideoResolution.class, s);
        }

        public static VideoResolution[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoStandard extends Enum {
        private static final VideoStandard[] $VALUES;
        public static final enum VideoStandard NTSC;
        public static final enum VideoStandard PAL;
        public static final enum VideoStandard UNKNOWN;
        private final int value;

        static {
        }

        private VideoStandard(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static VideoStandard find(int v) {
        }

        public int value() {
        }

        public static VideoStandard valueOf(String s) {
        }

        public static VideoStandard[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WhiteBalancePreset extends Enum {
        private static final WhiteBalancePreset[] $VALUES;
        public static final enum WhiteBalancePreset AUTO;
        public static final enum WhiteBalancePreset CLOUDY;
        public static final enum WhiteBalancePreset CUSTOM;
        public static final enum WhiteBalancePreset INDOOR_FLUORESCENT;
        public static final enum WhiteBalancePreset INDOOR_INCANDESCENT;
        public static final enum WhiteBalancePreset PRESET_NEUTRAL;
        public static final enum WhiteBalancePreset SUNNY;
        public static final enum WhiteBalancePreset UNKNOWN;
        public static final enum WhiteBalancePreset WATER_SURFACE;
        private final int value;

        static {
        }

        private WhiteBalancePreset(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static WhiteBalancePreset find(int v) {
            WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0 = WhiteBalancePreset.UNKNOWN;
            for(int v1 = 0; v1 < WhiteBalancePreset.values().length; ++v1) {
                if(WhiteBalancePreset.values()[v1]._equals(v)) {
                    return WhiteBalancePreset.values()[v1];
                }
            }
            return settingsDefinitions$WhiteBalancePreset0;
        }

        public int value() {
        }

        public static WhiteBalancePreset valueOf(String s) {
        }

        public static WhiteBalancePreset[] values() {
            return (WhiteBalancePreset[])WhiteBalancePreset.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ZoomDirection extends Enum {
        private static final ZoomDirection[] $VALUES;
        public static final enum ZoomDirection UNKNOWN;
        public static final enum ZoomDirection ZOOM_IN;
        public static final enum ZoomDirection ZOOM_OUT;
        private final int value;

        static {
        }

        private ZoomDirection(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static ZoomDirection find(int v) {
        }

        public int value() {
            return this.value;
        }

        public static ZoomDirection valueOf(String s) {
        }

        public static ZoomDirection[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ZoomSpeed extends Enum {
        private static final ZoomSpeed[] $VALUES;
        public static final enum ZoomSpeed FAST;
        public static final enum ZoomSpeed FASTEST;
        public static final enum ZoomSpeed MODERATELY_FAST;
        public static final enum ZoomSpeed MODERATELY_SLOW;
        public static final enum ZoomSpeed NORMAL;
        public static final enum ZoomSpeed SLOW;
        public static final enum ZoomSpeed SLOWEST;
        private final int value;

        static {
        }

        private ZoomSpeed(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public int value() {
        }

        public static ZoomSpeed valueOf(String s) {
        }

        public static ZoomSpeed[] values() {
        }
    }


    class dji.common.camera.SettingsDefinitions.1 {
    }

}

