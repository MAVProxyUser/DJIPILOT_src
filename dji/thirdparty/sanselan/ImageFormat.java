package dji.thirdparty.sanselan;

public class ImageFormat {
    public static final ImageFormat IMAGE_FORMAT_BMP;
    public static final ImageFormat IMAGE_FORMAT_GIF;
    public static final ImageFormat IMAGE_FORMAT_ICO;
    public static final ImageFormat IMAGE_FORMAT_JBIG2;
    public static final ImageFormat IMAGE_FORMAT_JPEG;
    public static final ImageFormat IMAGE_FORMAT_PBM;
    public static final ImageFormat IMAGE_FORMAT_PGM;
    public static final ImageFormat IMAGE_FORMAT_PNG;
    public static final ImageFormat IMAGE_FORMAT_PNM;
    public static final ImageFormat IMAGE_FORMAT_PPM;
    public static final ImageFormat IMAGE_FORMAT_PSD;
    public static final ImageFormat IMAGE_FORMAT_TGA;
    public static final ImageFormat IMAGE_FORMAT_TIFF;
    public static final ImageFormat IMAGE_FORMAT_UNKNOWN;
    public final boolean actual;
    public final String extension;
    public final String name;

    static {
        ImageFormat.IMAGE_FORMAT_UNKNOWN = new ImageFormat("UNKNOWN", false);
        ImageFormat.IMAGE_FORMAT_PNG = new ImageFormat("PNG");
        ImageFormat.IMAGE_FORMAT_GIF = new ImageFormat("GIF");
        ImageFormat.IMAGE_FORMAT_ICO = new ImageFormat("ICO");
        ImageFormat.IMAGE_FORMAT_TIFF = new ImageFormat("TIFF");
        ImageFormat.IMAGE_FORMAT_JPEG = new ImageFormat("JPEG");
        ImageFormat.IMAGE_FORMAT_BMP = new ImageFormat("BMP");
        ImageFormat.IMAGE_FORMAT_PSD = new ImageFormat("PSD");
        ImageFormat.IMAGE_FORMAT_PBM = new ImageFormat("PBM");
        ImageFormat.IMAGE_FORMAT_PGM = new ImageFormat("PGM");
        ImageFormat.IMAGE_FORMAT_PPM = new ImageFormat("PPM");
        ImageFormat.IMAGE_FORMAT_PNM = new ImageFormat("PNM");
        ImageFormat.IMAGE_FORMAT_TGA = new ImageFormat("TGA");
        ImageFormat.IMAGE_FORMAT_JBIG2 = new ImageFormat("JBig2");
    }

    private ImageFormat(String s) {
    }

    private ImageFormat(String s, boolean z) {
        this.name = s;
        this.extension = s;
        this.actual = z;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static final ImageFormat[] getAllFormats() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

