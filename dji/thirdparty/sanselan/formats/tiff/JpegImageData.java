package dji.thirdparty.sanselan.formats.tiff;

public class JpegImageData extends DataElement {
    public JpegImageData(int v, int v1, byte[] arr_b) {
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.TiffElement
    public String getElementDescription(boolean z) {
        return "Jpeg image data: " + this.data.length + " bytes";
    }
}

