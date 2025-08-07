package dji.thirdparty.sanselan.formats.tiff;

public class TiffHeader extends TiffElement {
    public final int byteOrder;
    public final int offsetToFirstIFD;
    public final int tiffVersion;

    public TiffHeader(int v, int v1, int v2) {
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.TiffElement
    public String getElementDescription(boolean z) {
    }
}

