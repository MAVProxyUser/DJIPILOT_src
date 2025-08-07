package dji.thirdparty.sanselan.formats.tiff.fieldtypes;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.formats.tiff.TiffField;
import dji.thirdparty.sanselan.util.Debug;

public class FieldTypeShort extends FieldType {
    public FieldTypeShort(int v, String s) {
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public Object getSimpleValue(TiffField tiffField0) throws ImageReadException {
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public byte[] writeData(Object object0, int v) throws ImageWriteException {
        if((object0 instanceof Integer)) {
            return this.convertShortArrayToByteArray(new int[]{((int)(((Integer)object0)))}, v);
        }
        if((object0 instanceof int[])) {
            return this.convertShortArrayToByteArray(((int[])object0), v);
        }
        if((object0 instanceof Integer[])) {
            int[] arr_v = new int[((Integer[])object0).length];
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                arr_v[v1] = (int)((Integer[])object0)[v1];
            }
            return this.convertShortArrayToByteArray(arr_v, v);
        }
        throw new ImageWriteException("Invalid data: " + object0 + " (" + Debug.getType(object0) + ")");
    }
}

