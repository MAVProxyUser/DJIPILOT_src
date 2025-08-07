package dji.thirdparty.sanselan.formats.tiff;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import dji.thirdparty.sanselan.formats.tiff.constants.TagInfo;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;
import java.io.IOException;
import java.util.ArrayList;

public class TiffDirectory extends TiffElement implements TiffConstants {
    public final class ImageDataElement extends TiffElement {
        public ImageDataElement(TiffDirectory tiffDirectory0, int v, int v1) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffElement
        public String getElementDescription(boolean z) {
        }
    }

    public final ArrayList entries;
    private JpegImageData jpegImageData;
    public final int nextDirectoryOffset;
    public final int type;

    public TiffDirectory(int v, ArrayList arrayList0, int v1, int v2) {
    }

    public static final String description(int v) {
    }

    public String description() {
    }

    public void dump() {
    }

    protected void fillInValues(ByteSource byteSource0) throws ImageReadException, IOException {
    }

    public TiffField findField(TagInfo tagInfo0) throws ImageReadException {
    }

    public TiffField findField(TagInfo tagInfo0, boolean z) throws ImageReadException {
    }

    public ArrayList getDirectoryEntrys() {
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.TiffElement
    public String getElementDescription(boolean z) {
        if(!z) {
            return "TIFF Directory (" + this.description() + ")";
        }
        int v = this.offset + 2;
        StringBuffer stringBuffer0 = new StringBuffer();
        for(int v1 = 0; v1 < this.entries.size(); ++v1) {
            TiffField tiffField0 = (TiffField)this.entries.get(v1);
            stringBuffer0.append("\t");
            stringBuffer0.append("[" + v + "]: ");
            stringBuffer0.append(tiffField0.tagInfo.name);
            stringBuffer0.append(" (" + tiffField0.tag + ", 0x" + Integer.toHexString(tiffField0.tag) + ")");
            stringBuffer0.append(", " + tiffField0.fieldType.name);
            stringBuffer0.append(", " + tiffField0.fieldType.getRawBytes(tiffField0).length);
            stringBuffer0.append(": " + tiffField0.getValueDescription());
            stringBuffer0.append("\n");
            v += 12;
        }
        return stringBuffer0.toString();
    }

    public JpegImageData getJpegImageData() {
        return this.jpegImageData;
    }

    public ImageDataElement getJpegRawImageDataElement() throws ImageReadException {
    }

    private ArrayList getRawImageDataElements(TiffField tiffField0, TiffField tiffField1) throws ImageReadException {
    }

    public ArrayList getTiffRawImageDataElements() throws ImageReadException {
    }

    public boolean hasJpegImageData() throws ImageReadException {
    }

    public boolean hasTiffImageData() throws ImageReadException {
    }

    public boolean imageDataInStrips() throws ImageReadException {
    }

    public void setJpegImageData(JpegImageData jpegImageData0) {
        this.jpegImageData = jpegImageData0;
    }
}

