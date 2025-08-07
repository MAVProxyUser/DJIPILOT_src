package dji.thirdparty.sanselan.formats.tiff.fieldtypes;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.formats.tiff.TiffField;

public class FieldTypeUnknown extends FieldType {
    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public Object getSimpleValue(TiffField tiffField0) {
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public byte[] writeData(Object object0, int v) throws ImageWriteException {
    }
}

