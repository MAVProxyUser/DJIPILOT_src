package dji.common.payload;

public class PayloadFileInfo {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FileType extends Enum {
        private static final FileType[] $VALUES;
        public static final enum FileType AUDIO;
        public static final enum FileType BOKEH;
        public static final enum FileType DNG;
        public static final enum FileType JPG;
        public static final enum FileType MOV;
        public static final enum FileType MP4;
        public static final enum FileType PANO;
        public static final enum FileType SEQ;
        public static final enum FileType TIF;
        public static final enum FileType TIFF_SEQ;
        public static final enum FileType UNDEFINED;
        private int data;

        static {
            FileType.JPG = new FileType("JPG", 0, 0);
            FileType.DNG = new FileType("DNG", 1, 1);
            FileType.MOV = new FileType("MOV", 2, 2);
            FileType.MP4 = new FileType("MP4", 3, 3);
            FileType.PANO = new FileType("PANO", 4, 4);
            FileType.TIF = new FileType("TIF", 5, 5);
            FileType.BOKEH = new FileType("BOKEH", 6, 6);
            FileType.SEQ = new FileType("SEQ", 7, 8);
            FileType.TIFF_SEQ = new FileType("TIFF_SEQ", 8, 9);
            FileType.AUDIO = new FileType("AUDIO", 9, 10);
            FileType.UNDEFINED = new FileType("UNDEFINED", 10, 100);
            FileType.$VALUES = new FileType[]{FileType.JPG, FileType.DNG, FileType.MOV, FileType.MP4, FileType.PANO, FileType.TIF, FileType.BOKEH, FileType.SEQ, FileType.TIFF_SEQ, FileType.AUDIO, FileType.UNDEFINED};
        }

        private FileType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FileType find(int v) {
        }

        public int value() {
        }

        public static FileType valueOf(String s) {
        }

        public static FileType[] values() {
        }
    }

    public int fileIndex;
    public String fileName;
    public FileType fileType;
    public byte[] md5;

    public PayloadFileInfo(int v, String s, FileType payloadFileInfo$FileType0, byte[] arr_b) {
    }
}

