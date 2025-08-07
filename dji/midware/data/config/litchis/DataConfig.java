package dji.midware.data.config.litchis;

public class DataConfig {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdId extends Enum {
        public static final enum CmdId File;
        public static final enum CmdId List;
        public static final enum CmdId Num;
        public static final enum CmdId Stream;
        public static final enum CmdId UNDEFINED;
        private int data;
        private static final CmdId[] kel;

        static {
        }

        private CmdId(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CmdId find(int v) {
        }

        public int value() {
        }

        public static CmdId valueOf(String s) {
            return (CmdId)Enum.valueOf(CmdId.class, s);
        }

        public static CmdId[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdType extends Enum {
        public static final enum CmdType ABORT;
        public static final enum CmdType ACK;
        public static final enum CmdType DATA;
        public static final enum CmdType DEL;
        public static final enum CmdType PAUSE;
        public static final enum CmdType PUSH;
        public static final enum CmdType REQUEST;
        public static final enum CmdType RESUME;
        public static final enum CmdType UNDEFINED;
        private int data;
        private static final CmdType[] ken;

        static {
            CmdType.REQUEST = new CmdType("REQUEST", 0, 0);
            CmdType.DATA = new CmdType("DATA", 1, 1);
            CmdType.ACK = new CmdType("ACK", 2, 2);
            CmdType.PUSH = new CmdType("PUSH", 3, 3);
            CmdType.ABORT = new CmdType("ABORT", 4, 4);
            CmdType.DEL = new CmdType("DEL", 5, 5);
            CmdType.PAUSE = new CmdType("PAUSE", 6, 6);
            CmdType.RESUME = new CmdType("RESUME", 7, 7);
            CmdType.UNDEFINED = new CmdType("UNDEFINED", 8, 100);
            CmdType.ken = new CmdType[]{CmdType.REQUEST, CmdType.DATA, CmdType.ACK, CmdType.PUSH, CmdType.ABORT, CmdType.DEL, CmdType.PAUSE, CmdType.RESUME, CmdType.UNDEFINED};
        }

        private CmdType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static CmdType find(int v) {
        }

        public int value() {
        }

        public static CmdType valueOf(String s) {
        }

        public static CmdType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SubType extends Enum {
        public static final enum SubType BOKEH;
        public static final enum SubType BOKEH_SCR;
        public static final enum SubType BOKEH_THM;
        public static final enum SubType CLIP;
        public static final enum SubType EXIF;
        public static final enum SubType EXIF_NEW;
        public static final enum SubType JSON;
        public static final enum SubType MP4;
        public static final enum SubType ORG;
        public static final enum SubType PSDK_WIDGET;
        public static final enum SubType Pano;
        public static final enum SubType Pano_SCR;
        public static final enum SubType Pano_THM;
        public static final enum SubType SCR;
        public static final enum SubType SUPER_RES;
        public static final enum SubType SUPER_RES_SCR;
        public static final enum SubType SUPER_RES_THM;
        public static final enum SubType Stream;
        public static final enum SubType THM;
        public static final enum SubType TIMELAPSE;
        public static final enum SubType UNDEFINED;
        private int data;
        private static final SubType[] keo;

        static {
            SubType.ORG = new SubType("ORG", 0, 0);
            SubType.THM = new SubType("THM", 1, 1);
            SubType.SCR = new SubType("SCR", 2, 2);
            SubType.CLIP = new SubType("CLIP", 3, 3);
            SubType.Stream = new SubType("Stream", 4, 4);
            SubType.Pano = new SubType("Pano", 5, 5);
            SubType.Pano_SCR = new SubType("Pano_SCR", 6, 6);
            SubType.Pano_THM = new SubType("Pano_THM", 7, 7);
            SubType.TIMELAPSE = new SubType("TIMELAPSE", 8, 8);
            SubType.MP4 = new SubType("MP4", 9, 9);
            SubType.EXIF = new SubType("EXIF", 10, 10);
            SubType.EXIF_NEW = new SubType("EXIF_NEW", 11, 11);
            SubType.JSON = new SubType("JSON", 12, 13);
            SubType.PSDK_WIDGET = new SubType("PSDK_WIDGET", 13, 14);
            SubType.SUPER_RES = new SubType("SUPER_RES", 14, 0x5F);
            SubType.SUPER_RES_SCR = new SubType("SUPER_RES_SCR", 15, 0x60);
            SubType.SUPER_RES_THM = new SubType("SUPER_RES_THM", 16, 97);
            SubType.BOKEH = new SubType("BOKEH", 17, 97);
            SubType.BOKEH_THM = new SubType("BOKEH_THM", 18, 98);
            SubType.BOKEH_SCR = new SubType("BOKEH_SCR", 19, 99);
            SubType.UNDEFINED = new SubType("UNDEFINED", 20, 100);
            SubType.keo = new SubType[]{SubType.ORG, SubType.THM, SubType.SCR, SubType.CLIP, SubType.Stream, SubType.Pano, SubType.Pano_SCR, SubType.Pano_THM, SubType.TIMELAPSE, SubType.MP4, SubType.EXIF, SubType.EXIF_NEW, SubType.JSON, SubType.PSDK_WIDGET, SubType.SUPER_RES, SubType.SUPER_RES_SCR, SubType.SUPER_RES_THM, SubType.BOKEH, SubType.BOKEH_THM, SubType.BOKEH_SCR, SubType.UNDEFINED};
        }

        private SubType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static SubType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static SubType valueOf(String s) {
        }

        public static SubType[] values() {
        }
    }

    public static final int kea;

}

