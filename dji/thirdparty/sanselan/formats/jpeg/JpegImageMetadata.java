package dji.thirdparty.sanselan.formats.jpeg;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.common.IImageMetadata;
import dji.thirdparty.sanselan.formats.tiff.TiffField;
import dji.thirdparty.sanselan.formats.tiff.TiffImageMetadata.Item;
import dji.thirdparty.sanselan.formats.tiff.TiffImageMetadata;
import dji.thirdparty.sanselan.formats.tiff.constants.TagInfo;
import java.io.IOException;
import java.util.ArrayList;

public class JpegImageMetadata implements IImageMetadata {
    private final TiffImageMetadata exif;
    private static final String newline;

    static {
    }

    public JpegImageMetadata(Object object0, TiffImageMetadata tiffImageMetadata0) {
    }

    public void dump() {
    }

    public TiffField findEXIFValue(TagInfo tagInfo0) {
        ArrayList arrayList0 = this.getItems();
        for(int v = 0; v < arrayList0.size(); ++v) {
            Object object0 = arrayList0.get(v);
            if((object0 instanceof Item)) {
                TiffField tiffField0 = ((Item)object0).getTiffField();
                if(tiffField0.tag == tagInfo0.tag) {
                    return tiffField0;
                }
            }
        }
        return null;
    }

    public Object getEXIFThumbnail() throws ImageReadException, IOException {
    }

    public TiffImageMetadata getExif() {
    }

    @Override  // dji.thirdparty.sanselan.common.IImageMetadata
    public ArrayList getItems() {
    }

    @Override
    public String toString() {
    }

    @Override  // dji.thirdparty.sanselan.common.IImageMetadata
    public String toString(String s) {
        if(s == null) {
            s = "";
        }
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append(s);
        if(this.exif == null) {
            stringBuffer0.append("No Exif metadata.");
        }
        else {
            stringBuffer0.append("Exif metadata:");
            stringBuffer0.append(JpegImageMetadata.newline);
            stringBuffer0.append(this.exif.toString("\t"));
        }
        stringBuffer0.append(JpegImageMetadata.newline);
        stringBuffer0.append(s);
        stringBuffer0.append("No Photoshop (IPTC) metadata.");
        return stringBuffer0.toString();
    }
}

