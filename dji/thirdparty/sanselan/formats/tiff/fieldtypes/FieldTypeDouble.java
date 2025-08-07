package dji.thirdparty.sanselan.formats.tiff.fieldtypes;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.formats.tiff.TiffField;
import dji.thirdparty.sanselan.util.Debug;

public class FieldTypeDouble extends FieldType {
    public FieldTypeDouble() {
        super(12, 8, "Double");
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public Object getSimpleValue(TiffField tiffField0) {
        return "?";
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType
    public byte[] writeData(Object object0, int v) throws ImageWriteException {
        if((object0 instanceof Double)) {
            return this.convertDoubleToByteArray(((Double)object0).doubleValue(), v);
        }
        if((object0 instanceof double[])) {
            return this.convertDoubleArrayToByteArray(((double[])object0), v);
        }
        if((object0 instanceof Double[])) {
            double[] arr_f = new double[((Double[])object0).length];
            for(int v1 = 0; v1 < arr_f.length; ++v1) {
                arr_f[v1] = (double)((Double[])object0)[v1];
            }
            return this.convertDoubleArrayToByteArray(arr_f, v);
        }
        throw new ImageWriteException("Invalid data: " + object0 + " (" + Debug.getType(object0) + ")");
    }
}

