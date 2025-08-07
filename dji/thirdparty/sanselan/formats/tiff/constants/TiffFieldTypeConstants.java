package dji.thirdparty.sanselan.formats.tiff.constants;

import dji.thirdparty.sanselan.SanselanConstants;
import dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType;
import dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldTypeASCII;
import dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldTypeByte;
import dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldTypeLong;
import dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldTypeRational;
import dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldTypeShort;

public interface TiffFieldTypeConstants extends SanselanConstants {
    public static final FieldType[] FIELD_TYPES;
    public static final FieldType[] FIELD_TYPE_ANY;
    public static final FieldTypeASCII FIELD_TYPE_ASCII;
    public static final FieldTypeByte FIELD_TYPE_BYTE;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_ANY;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_ASCII;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_BYTE;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_BYTE_OR_SHORT;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_LONG;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_LONG_OR_SHORT;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_RATIONAL;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_SHORT;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_SHORT_OR_LONG;
    public static final FieldType[] FIELD_TYPE_DESCRIPTION_UNKNOWN;
    public static final FieldType FIELD_TYPE_DOUBLE;
    public static final FieldType FIELD_TYPE_FLOAT;
    public static final FieldTypeLong FIELD_TYPE_LONG;
    public static final FieldType FIELD_TYPE_LONG2;
    public static final FieldTypeRational FIELD_TYPE_RATIONAL;
    public static final FieldType FIELD_TYPE_SBYTE;
    public static final FieldTypeShort FIELD_TYPE_SHORT;
    public static final FieldType FIELD_TYPE_SLONG;
    public static final FieldType FIELD_TYPE_SRATIONAL;
    public static final FieldType FIELD_TYPE_SSHORT;
    public static final FieldType FIELD_TYPE_UNDEFINED;
    public static final FieldType FIELD_TYPE_UNKNOWN;

    static {
    }
}

