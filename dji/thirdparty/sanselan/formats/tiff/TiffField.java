package dji.thirdparty.sanselan.formats.tiff;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import dji.thirdparty.sanselan.formats.tiff.constants.TagInfo;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;
import dji.thirdparty.sanselan.formats.tiff.fieldtypes.FieldType;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

public class TiffField implements TiffConstants {
    public final class OversizeValueElement extends TiffElement {
        public OversizeValueElement(TiffField tiffField0, int v, int v1) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffElement
        public String getElementDescription(boolean z) {
        }
    }

    private static final Map ALL_TAG_MAP;
    public static final String Attribute_Tag;
    private static final Map EXIF_TAG_MAP;
    private static final Map GPS_TAG_MAP;
    private static final Map TIFF_TAG_MAP;
    public final int byteOrder;
    public final int directoryType;
    public final FieldType fieldType;
    public final int length;
    public byte[] oversizeValue;
    private int sortHint;
    public final int tag;
    public final TagInfo tagInfo;
    public final int type;
    public final int valueOffset;
    public final byte[] valueOffsetBytes;

    static {
    }

    public TiffField(int v, int v1, int v2, int v3, int v4, byte[] arr_b, int v5) {
    }

    public void dump() {
    }

    public void dump(PrintWriter printWriter0) {
    }

    public void dump(PrintWriter printWriter0, String s) {
    }

    public void fillInValue(ByteSource byteSource0) throws ImageReadException, IOException {
    }

    public byte[] getByteArrayValue() throws ImageReadException {
    }

    public int getBytesLength() throws ImageReadException {
    }

    public String getDescriptionWithoutValue() {
    }

    public double[] getDoubleArrayValue() throws ImageReadException {
    }

    public double getDoubleValue() throws ImageReadException {
    }

    private static FieldType getFieldType(int v) {
    }

    public String getFieldTypeName() {
    }

    public int[] getIntArrayValue() throws ImageReadException {
    }

    public int getIntValue() throws ImageReadException {
        Object object0 = this.getValue();
        if(object0 != null) {
            return ((Number)object0).intValue();
        }
        throw new ImageReadException("Missing value: " + this.tagInfo.getDescription());
    }

    public int getIntValueOrArraySum() throws ImageReadException {
    }

    public TiffElement getOversizeValueElement() {
    }

    public int getSortHint() {
    }

    public String getStringValue() throws ImageReadException {
    }

    private static TagInfo getTag(int v, int v1) {
    }

    private static TagInfo getTag(int v, int v1, List list0) {
    }

    public String getTagName() {
    }

    public Object getValue() throws ImageReadException {
        return this.tagInfo.getValue(this);
    }

    private String getValueDescription(Object object0) {
    }

    public String getValueDescription() {
    }

    private int getValueLengthInBytes() {
    }

    public boolean isLocalValue() {
    }

    private static final Map makeTagMap(TagInfo[] arr_tagInfo, boolean z, String s) {
        Map map0 = new Hashtable();
        for(int v = 0; v < arr_tagInfo.length; ++v) {
            TagInfo tagInfo0 = arr_tagInfo[v];
            Integer integer0 = new Integer(tagInfo0.tag);
            List list0 = (List)map0.get(integer0);
            if(list0 == null) {
                list0 = new ArrayList();
                map0.put(integer0, list0);
            }
            list0.add(tagInfo0);
        }
        return map0;
    }

    public void setOversizeValue(byte[] arr_b) {
    }

    public void setSortHint(int v) {
    }

    @Override
    public String toString() {
    }
}

