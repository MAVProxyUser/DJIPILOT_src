package dji.thirdparty.sanselan.formats.tiff.write;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.BinaryOutputStream;
import dji.thirdparty.sanselan.formats.tiff.constants.TagInfo;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;
import dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType;
import java.io.IOException;

public class TiffOutputField implements TiffConstants {
    private byte[] bytes;
    public final int count;
    public final FieldType fieldType;
    private static final String newline;
    private final Value separateValueItem;
    private int sortHint;
    public final int tag;
    public final TagInfo tagInfo;

    static {
    }

    public TiffOutputField(int v, TagInfo tagInfo0, FieldType fieldType0, int v1, byte[] arr_b) {
    }

    public TiffOutputField(TagInfo tagInfo0, FieldType fieldType0, int v, byte[] arr_b) {
    }

    public static TiffOutputField create(TagInfo tagInfo0, int v, Number number0) throws ImageWriteException {
    }

    public static TiffOutputField create(TagInfo tagInfo0, int v, String s) throws ImageWriteException {
    }

    public static TiffOutputField create(TagInfo tagInfo0, int v, Number[] arr_number) throws ImageWriteException {
    }

    protected static final TiffOutputField createOffsetField(TagInfo tagInfo0, int v) throws ImageWriteException {
        return new TiffOutputField(tagInfo0, TiffOutputField.FIELD_TYPE_LONG, 1, TiffOutputField.FIELD_TYPE_LONG.writeData(new int[]{0}, v));
    }

    protected TiffOutputItem getSeperateValue() {
    }

    public int getSortHint() {
    }

    protected boolean isLocalValue() {
    }

    protected void setData(byte[] arr_b) throws ImageWriteException {
    }

    public void setSortHint(int v) {
    }

    @Override
    public String toString() {
        return this.toString(null);
    }

    public String toString(String s) {
    }

    protected void writeField(BinaryOutputStream binaryOutputStream0) throws IOException, ImageWriteException {
        binaryOutputStream0.write2Bytes(this.tag);
        binaryOutputStream0.write2Bytes(this.fieldType.type);
        binaryOutputStream0.write4Bytes(this.count);
        if(!this.isLocalValue()) {
            goto label_16;
        }
        if(this.separateValueItem != null) {
            throw new ImageWriteException("Unexpected separate value item.");
        }
        byte[] arr_b = this.bytes;
        if(arr_b.length > 4) {
            throw new ImageWriteException("Local value has invalid length: " + this.bytes.length);
        }
        binaryOutputStream0.writeByteArray(arr_b);
        int v = 4 - this.bytes.length;
        int v1 = 0;
        while(v1 < v) {
            binaryOutputStream0.write(0);
            ++v1;
            continue;
        label_16:
            Value tiffOutputItem$Value0 = this.separateValueItem;
            if(tiffOutputItem$Value0 == null) {
                throw new ImageWriteException("Missing separate value item.");
            }
            binaryOutputStream0.write4Bytes(tiffOutputItem$Value0.getOffset());
            return;
        }
    }
}

