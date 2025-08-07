package dji.thirdparty.sanselan.formats.tiff.constants;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.formats.tiff.TiffField;
import dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType;
import java.text.DateFormat;

public class TagInfo implements TiffDirectoryConstants, TiffFieldTypeConstants {
    public static class Date extends TagInfo {
        private static final DateFormat DATE_FORMAT_1;
        private static final DateFormat DATE_FORMAT_2;

        static {
        }

        public Date(String s, int v, FieldType fieldType0, int v1) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public byte[] encodeValue(FieldType fieldType0, Object object0, int v) throws ImageWriteException {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public Object getValue(TiffField tiffField0) throws ImageReadException {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public boolean isDate() {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public String toString() {
        }
    }

    public static class Offset extends TagInfo {
        public Offset(String s, int v, FieldType fieldType0, int v1) {
        }

        public Offset(String s, int v, FieldType fieldType0, int v1, ExifDirectoryType tiffDirectoryConstants$ExifDirectoryType0) {
        }

        public Offset(String s, int v, FieldType[] arr_fieldType, int v1, ExifDirectoryType tiffDirectoryConstants$ExifDirectoryType0) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public boolean isOffset() {
        }
    }

    public static final class Text extends TagInfo {
        static final class TextEncoding {
            public final String encodingName;
            public final byte[] prefix;

            public TextEncoding(byte[] arr_b, String s) {
            }
        }

        private static final TextEncoding[] TEXT_ENCODINGS;
        private static final TextEncoding TEXT_ENCODING_ASCII;
        private static final TextEncoding TEXT_ENCODING_JIS;
        private static final TextEncoding TEXT_ENCODING_UNDEFINED;
        private static final TextEncoding TEXT_ENCODING_UNICODE;

        static {
        }

        public Text(String s, int v, FieldType fieldType0, int v1, ExifDirectoryType tiffDirectoryConstants$ExifDirectoryType0) {
        }

        public Text(String s, int v, FieldType[] arr_fieldType, int v1, ExifDirectoryType tiffDirectoryConstants$ExifDirectoryType0) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public byte[] encodeValue(FieldType fieldType0, Object object0, int v) throws ImageWriteException {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public Object getValue(TiffField tiffField0) throws ImageReadException {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public boolean isText() {
        }
    }

    public static final class Unknown extends TagInfo {
        public Unknown(String s, int v, FieldType[] arr_fieldType, int v1, ExifDirectoryType tiffDirectoryConstants$ExifDirectoryType0) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public byte[] encodeValue(FieldType fieldType0, Object object0, int v) throws ImageWriteException {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public Object getValue(TiffField tiffField0) throws ImageReadException {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.constants.TagInfo
        public boolean isUnknown() {
        }
    }

    protected static final int LENGTH_UNKNOWN;
    public final FieldType[] dataTypes;
    public final ExifDirectoryType directoryType;
    public final int length;
    public final String name;
    public final int tag;

    public TagInfo(String s, int v, FieldType fieldType0) {
        this(s, v, fieldType0, -1, TagInfo.EXIF_DIRECTORY_UNKNOWN);
    }

    public TagInfo(String s, int v, FieldType fieldType0, int v1) {
    }

    public TagInfo(String s, int v, FieldType fieldType0, int v1, ExifDirectoryType tiffDirectoryConstants$ExifDirectoryType0) {
    }

    public TagInfo(String s, int v, FieldType fieldType0, String s1) {
    }

    public TagInfo(String s, int v, FieldType[] arr_fieldType, int v1, ExifDirectoryType tiffDirectoryConstants$ExifDirectoryType0) {
    }

    public TagInfo(String s, int v, FieldType[] arr_fieldType, int v1, String s1) {
    }

    public TagInfo(String s, int v, FieldType[] arr_fieldType, String s1) {
    }

    public byte[] encodeValue(FieldType fieldType0, Object object0, int v) throws ImageWriteException {
    }

    public String getDescription() {
    }

    public Object getValue(TiffField tiffField0) throws ImageReadException {
        return tiffField0.fieldType.getSimpleValue(tiffField0);
    }

    public boolean isDate() {
    }

    public boolean isOffset() {
    }

    public boolean isText() {
    }

    public boolean isUnknown() {
    }

    @Override
    public String toString() {
        return "[TagInfo. tag: " + this.tag + " (0x" + Integer.toHexString(this.tag) + ", name: " + this.name + "]";
    }
}

