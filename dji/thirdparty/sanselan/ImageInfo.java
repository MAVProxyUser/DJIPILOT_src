package dji.thirdparty.sanselan;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;

public class ImageInfo {
    public static final int COLOR_TYPE_BW;
    public static final int COLOR_TYPE_CMYK;
    public static final int COLOR_TYPE_GRAYSCALE;
    public static final int COLOR_TYPE_OTHER;
    public static final int COLOR_TYPE_RGB;
    public static final int COLOR_TYPE_UNKNOWN;
    public static final String COMPRESSION_ALGORITHM_CCITT_1D;
    public static final String COMPRESSION_ALGORITHM_CCITT_GROUP_3;
    public static final String COMPRESSION_ALGORITHM_CCITT_GROUP_4;
    public static final String COMPRESSION_ALGORITHM_JPEG;
    public static final String COMPRESSION_ALGORITHM_LZW;
    public static final String COMPRESSION_ALGORITHM_NONE;
    public static final String COMPRESSION_ALGORITHM_PACKBITS;
    public static final String COMPRESSION_ALGORITHM_PNG_FILTER;
    public static final String COMPRESSION_ALGORITHM_PSD;
    public static final String COMPRESSION_ALGORITHM_RLE;
    public static final String COMPRESSION_ALGORITHM_UNKNOWN;
    private final int bitsPerPixel;
    private final int colorType;
    private final ArrayList comments;
    private final String compressionAlgorithm;
    private final ImageFormat format;
    private final String formatDetails;
    private final String formatName;
    private final int height;
    private final boolean isProgressive;
    private final boolean isTransparent;
    private final String mimeType;
    private final int numberOfImages;
    private final int physicalHeightDpi;
    private final float physicalHeightInch;
    private final int physicalWidthDpi;
    private final float physicalWidthInch;
    private final boolean usesPalette;
    private final int width;

    public ImageInfo(String s, int v, ArrayList arrayList0, ImageFormat imageFormat0, String s1, int v1, String s2, int v2, int v3, float f, int v4, float f1, int v5, boolean z, boolean z1, boolean z2, int v6, String s3) {
        this.formatDetails = s;
        this.bitsPerPixel = v;
        this.comments = arrayList0;
        this.format = imageFormat0;
        this.formatName = s1;
        this.height = v1;
        this.mimeType = s2;
        this.numberOfImages = v2;
        this.physicalHeightDpi = v3;
        this.physicalHeightInch = f;
        this.physicalWidthDpi = v4;
        this.physicalWidthInch = f1;
        this.width = v5;
        this.isProgressive = z;
        this.isTransparent = z1;
        this.usesPalette = z2;
        this.colorType = v6;
        this.compressionAlgorithm = s3;
    }

    public void dump() {
    }

    public int getBitsPerPixel() {
    }

    public int getColorType() {
    }

    public String getColorTypeDescription() {
        int v = this.colorType;
        if(v != -2) {
            switch(v) {
                case -1: {
                    return "Other";
                }
                case 0: {
                    return "Black and White";
                }
                case 1: {
                    return "Grayscale";
                }
                case 2: {
                    return "RGB";
                }
                case 3: {
                    return "CMYK";
                }
                default: {
                    return "Unknown";
                }
            }
            return "CMYK";
        }
        return "Unknown";
    }

    public ArrayList getComments() {
        return new ArrayList(this.comments);
    }

    public ImageFormat getFormat() {
    }

    public String getFormatName() {
    }

    public int getHeight() {
    }

    public boolean getIsProgressive() {
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public int getNumberOfImages() {
    }

    public int getPhysicalHeightDpi() {
    }

    public float getPhysicalHeightInch() {
        return this.physicalHeightInch;
    }

    public int getPhysicalWidthDpi() {
    }

    public float getPhysicalWidthInch() {
    }

    public int getWidth() {
    }

    @Override
    public String toString() {
        try {
            StringWriter stringWriter0 = new StringWriter();
            PrintWriter printWriter0 = new PrintWriter(stringWriter0);
            this.toString(printWriter0, "");
            printWriter0.flush();
            return stringWriter0.toString();
        }
        catch(Exception unused_ex) {
            return "Image Data: Error";
        }
    }

    public void toString(PrintWriter printWriter0, String s) throws ImageReadException, IOException {
    }
}

