package dji.thirdparty.sanselan.formats.tiff.constants;

import dji.thirdparty.sanselan.SanselanConstants;
import dji.thirdparty.sanselan.common.BinaryConstants;

public interface TiffConstants extends SanselanConstants, BinaryConstants, AllTagConstants, TiffDirectoryConstants, TiffFieldTypeConstants {
    public static final int DEFAULT_TIFF_BYTE_ORDER;
    public static final int TIFF_COMPRESSION_CCITT_1D;
    public static final int TIFF_COMPRESSION_CCITT_GROUP_3;
    public static final int TIFF_COMPRESSION_CCITT_GROUP_4;
    public static final int TIFF_COMPRESSION_JPEG;
    public static final int TIFF_COMPRESSION_LZW;
    public static final int TIFF_COMPRESSION_PACKBITS;
    public static final int TIFF_COMPRESSION_UNCOMPRESSED;
    public static final int TIFF_COMPRESSION_UNCOMPRESSED_1;
    public static final int TIFF_COMPRESSION_UNCOMPRESSED_2;
    public static final int TIFF_DIRECTORY_FOOTER_LENGTH;
    public static final int TIFF_DIRECTORY_HEADER_LENGTH;
    public static final int TIFF_ENTRY_LENGTH;
    public static final int TIFF_ENTRY_MAX_VALUE_LENGTH;
    public static final int TIFF_HEADER_SIZE;

}

