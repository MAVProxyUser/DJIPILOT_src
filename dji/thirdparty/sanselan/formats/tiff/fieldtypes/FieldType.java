package dji.thirdparty.sanselan.formats.tiff.fieldtypes;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.BinaryFileFunctions;
import dji.thirdparty.sanselan.formats.tiff.TiffField;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;

public abstract class FieldType extends BinaryFileFunctions implements TiffConstants {
    public final int length;
    public final String name;
    public final int type;

    public FieldType(int v, int v1, String s) {
    }

    public int getBytesLength(TiffField tiffField0) throws ImageReadException {
    }

    public String getDisplayValue(TiffField tiffField0) throws ImageReadException {
    }

    public final byte[] getRawBytes(TiffField tiffField0) {
    }

    public abstract Object getSimpleValue(TiffField arg1) throws ImageReadException;

    public static final byte[] getStubLocalValue() {
    }

    public final byte[] getStubValue(int v) {
        return new byte[v * this.length];
    }

    public boolean isLocalValue(TiffField tiffField0) {
        return this.length > 0 && this.length * tiffField0.length <= 4;
    }

    @Override
    public String toString() {
    }

    public abstract byte[] writeData(Object arg1, int arg2) throws ImageWriteException;
}

