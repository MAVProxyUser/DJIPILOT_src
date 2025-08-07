package dji.thirdparty.sanselan.formats.jpeg.segments;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.formats.jpeg.JpegConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class JFIFSegment extends Segment implements JpegConstants {
    public final int densityUnits;
    public final int jfifMajorVersion;
    public final int jfifMinorVersion;
    public final int thumbnailSize;
    public final int xDensity;
    public final int xThumbnail;
    public final int yDensity;
    public final int yThumbnail;

    public JFIFSegment(int v, int v1, InputStream inputStream0) throws ImageReadException, IOException {
        super(v, v1);
        byte[] arr_b = this.readBytes(inputStream0, JFIFSegment.JFIF0_SIGNATURE.length);
        if(!this.compareByteArrays(arr_b, JFIFSegment.JFIF0_SIGNATURE) && !this.compareByteArrays(arr_b, JFIFSegment.JFIF0_SIGNATURE_ALTERNATIVE)) {
            throw new ImageReadException("Not a Valid JPEG File: missing JFIF string");
        }
        this.jfifMajorVersion = this.readByte("JFIF_major_version", inputStream0, "Not a Valid JPEG File");
        this.jfifMinorVersion = this.readByte("JFIF_minor_version", inputStream0, "Not a Valid JPEG File");
        this.densityUnits = this.readByte("density_units", inputStream0, "Not a Valid JPEG File");
        this.xDensity = this.read2Bytes("x_density", inputStream0, "Not a Valid JPEG File");
        this.yDensity = this.read2Bytes("y_density", inputStream0, "Not a Valid JPEG File");
        this.xThumbnail = this.readByte("x_thumbnail", inputStream0, "Not a Valid JPEG File");
        this.yThumbnail = this.readByte("y_thumbnail", inputStream0, "Not a Valid JPEG File");
        this.thumbnailSize = this.xThumbnail * this.yThumbnail;
        int v2 = this.thumbnailSize;
        if(v2 > 0) {
            this.skipBytes(inputStream0, v2, "Not a Valid JPEG File: missing thumbnail");
        }
        if(this.getDebug()) {
            System.out.println("");
        }
    }

    public JFIFSegment(int v, byte[] arr_b) throws ImageReadException, IOException {
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
        this(v, arr_b.length, byteArrayInputStream0);
    }

    @Override  // dji.thirdparty.sanselan.formats.jpeg.segments.Segment
    public String getDescription() {
        return "JFIF (" + this.getSegmentType() + ")";
    }
}

