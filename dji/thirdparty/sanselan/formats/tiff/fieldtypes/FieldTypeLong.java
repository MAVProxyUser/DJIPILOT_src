package dji.thirdparty.sanselan.formats.tiff.fieldtypes;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.formats.tiff.TiffField;

public class FieldTypeLong extends FieldType {
    public FieldTypeLong(int v, String s) {
        super(v, 4, s);
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public Object getSimpleValue(TiffField tiffField0) {
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public byte[] writeData(Object object0, int v) throws ImageWriteException {
    }
}

