package dji.thirdparty.sanselan.formats.tiff.fieldtypes;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.formats.tiff.TiffField;

public class FieldTypeByte extends FieldType {
    public FieldTypeByte(int v, String s) {
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public Object getSimpleValue(TiffField tiffField0) {
        return tiffField0.length == 1 ? new Byte(tiffField0.valueOffsetBytes[0]) : this.getRawBytes(tiffField0);
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public byte[] writeData(Object object0, int v) throws ImageWriteException {
    }
}

