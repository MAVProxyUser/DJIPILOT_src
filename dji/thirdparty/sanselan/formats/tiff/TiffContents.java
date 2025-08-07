package dji.thirdparty.sanselan.formats.tiff;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.formats.tiff.constants.TagInfo;
import java.util.ArrayList;

public class TiffContents {
    public final ArrayList directories;
    public final TiffHeader header;

    public TiffContents(TiffHeader tiffHeader0, ArrayList arrayList0) {
    }

    public void dissect(boolean z) throws ImageReadException {
    }

    public TiffField findField(TagInfo tagInfo0) throws ImageReadException {
        for(int v = 0; v < this.directories.size(); ++v) {
            TiffField tiffField0 = ((TiffDirectory)this.directories.get(v)).findField(tagInfo0);
            if(tiffField0 != null) {
                return tiffField0;
            }
        }
        return null;
    }

    public ArrayList getElements() throws ImageReadException {
    }
}

