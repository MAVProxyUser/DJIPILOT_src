package dji.thirdparty.sanselan.formats.tiff.constants;

public interface TiffDirectoryConstants {
    public static abstract class ExifDirectoryType {
        public static class Image extends ExifDirectoryType {
            public Image(int v, String s) {
            }

            @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TiffDirectoryConstants$ExifDirectoryType
            public boolean isImageDirectory() {
            }
        }

        public static class Special extends ExifDirectoryType {
            public Special(int v, String s) {
                super(v, s);
            }

            @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TiffDirectoryConstants$ExifDirectoryType
            public boolean isImageDirectory() {
                return false;
            }
        }

        public final int directoryType;
        public final String name;

        public ExifDirectoryType(int v, String s) {
            this.directoryType = v;
            this.name = s;
        }

        public abstract boolean isImageDirectory();
    }

    public static final int DIRECTORY_TYPE_DIR_0;
    public static final int DIRECTORY_TYPE_DIR_1;
    public static final int DIRECTORY_TYPE_DIR_2;
    public static final int DIRECTORY_TYPE_DIR_3;
    public static final int DIRECTORY_TYPE_DIR_4;
    public static final int DIRECTORY_TYPE_EXIF;
    public static final int DIRECTORY_TYPE_GPS;
    public static final int DIRECTORY_TYPE_INTEROPERABILITY;
    public static final int DIRECTORY_TYPE_MAKER_NOTES;
    public static final int DIRECTORY_TYPE_ROOT;
    public static final int DIRECTORY_TYPE_SUB;
    public static final int DIRECTORY_TYPE_SUB0;
    public static final int DIRECTORY_TYPE_SUB1;
    public static final int DIRECTORY_TYPE_SUB2;
    public static final int DIRECTORY_TYPE_THUMBNAIL;
    public static final int DIRECTORY_TYPE_UNKNOWN;
    public static final ExifDirectoryType[] EXIF_DIRECTORIES;
    public static final ExifDirectoryType EXIF_DIRECTORY_EXIF_IFD;
    public static final ExifDirectoryType EXIF_DIRECTORY_GPS;
    public static final ExifDirectoryType EXIF_DIRECTORY_IFD0;
    public static final ExifDirectoryType EXIF_DIRECTORY_IFD1;
    public static final ExifDirectoryType EXIF_DIRECTORY_IFD2;
    public static final ExifDirectoryType EXIF_DIRECTORY_IFD3;
    public static final ExifDirectoryType EXIF_DIRECTORY_INTEROP_IFD;
    public static final ExifDirectoryType EXIF_DIRECTORY_MAKER_NOTES;
    public static final ExifDirectoryType EXIF_DIRECTORY_SUB_IFD;
    public static final ExifDirectoryType EXIF_DIRECTORY_SUB_IFD1;
    public static final ExifDirectoryType EXIF_DIRECTORY_SUB_IFD2;
    public static final ExifDirectoryType EXIF_DIRECTORY_UNKNOWN;
    public static final ExifDirectoryType TIFF_DIRECTORY_IFD0;
    public static final ExifDirectoryType TIFF_DIRECTORY_IFD1;
    public static final ExifDirectoryType TIFF_DIRECTORY_IFD2;
    public static final ExifDirectoryType TIFF_DIRECTORY_IFD3;
    public static final ExifDirectoryType TIFF_DIRECTORY_ROOT;

    static {
        TiffDirectoryConstants.TIFF_DIRECTORY_IFD0 = new Image(0, "IFD0");
        TiffDirectoryConstants.EXIF_DIRECTORY_IFD0 = TiffDirectoryConstants.TIFF_DIRECTORY_IFD0;
        TiffDirectoryConstants.TIFF_DIRECTORY_ROOT = TiffDirectoryConstants.TIFF_DIRECTORY_IFD0;
        TiffDirectoryConstants.TIFF_DIRECTORY_IFD1 = new Image(1, "IFD1");
        TiffDirectoryConstants.EXIF_DIRECTORY_IFD1 = TiffDirectoryConstants.TIFF_DIRECTORY_IFD1;
        TiffDirectoryConstants.TIFF_DIRECTORY_IFD2 = new Image(2, "IFD2");
        TiffDirectoryConstants.EXIF_DIRECTORY_IFD2 = TiffDirectoryConstants.TIFF_DIRECTORY_IFD2;
        TiffDirectoryConstants.TIFF_DIRECTORY_IFD3 = new Image(3, "IFD3");
        TiffDirectoryConstants.EXIF_DIRECTORY_IFD3 = TiffDirectoryConstants.TIFF_DIRECTORY_IFD3;
        TiffDirectoryConstants.EXIF_DIRECTORY_SUB_IFD = TiffDirectoryConstants.TIFF_DIRECTORY_IFD1;
        TiffDirectoryConstants.EXIF_DIRECTORY_SUB_IFD1 = TiffDirectoryConstants.TIFF_DIRECTORY_IFD2;
        TiffDirectoryConstants.EXIF_DIRECTORY_SUB_IFD2 = TiffDirectoryConstants.TIFF_DIRECTORY_IFD3;
        TiffDirectoryConstants.EXIF_DIRECTORY_INTEROP_IFD = new Special(-4, "Interop IFD");
        TiffDirectoryConstants.EXIF_DIRECTORY_MAKER_NOTES = new Special(-5, "Maker Notes");
        TiffDirectoryConstants.EXIF_DIRECTORY_EXIF_IFD = new Special(-2, "Exif IFD");
        TiffDirectoryConstants.EXIF_DIRECTORY_GPS = new Special(-3, "GPS IFD");
        TiffDirectoryConstants.EXIF_DIRECTORY_UNKNOWN = null;
        TiffDirectoryConstants.EXIF_DIRECTORIES = new ExifDirectoryType[]{TiffDirectoryConstants.TIFF_DIRECTORY_ROOT, TiffDirectoryConstants.EXIF_DIRECTORY_EXIF_IFD, TiffDirectoryConstants.TIFF_DIRECTORY_IFD0, TiffDirectoryConstants.EXIF_DIRECTORY_IFD0, TiffDirectoryConstants.TIFF_DIRECTORY_IFD1, TiffDirectoryConstants.EXIF_DIRECTORY_IFD1, TiffDirectoryConstants.TIFF_DIRECTORY_IFD2, TiffDirectoryConstants.EXIF_DIRECTORY_IFD2, TiffDirectoryConstants.EXIF_DIRECTORY_INTEROP_IFD, TiffDirectoryConstants.EXIF_DIRECTORY_MAKER_NOTES, TiffDirectoryConstants.EXIF_DIRECTORY_SUB_IFD, TiffDirectoryConstants.EXIF_DIRECTORY_SUB_IFD1, TiffDirectoryConstants.EXIF_DIRECTORY_SUB_IFD2, TiffDirectoryConstants.EXIF_DIRECTORY_GPS};
    }
}

