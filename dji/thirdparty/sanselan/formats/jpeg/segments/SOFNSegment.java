package dji.thirdparty.sanselan.formats.jpeg.segments;

import dji.thirdparty.sanselan.ImageReadException;
import java.io.IOException;
import java.io.InputStream;

public class SOFNSegment extends Segment {
    public final int height;
    public final int numberOfComponents;
    public final int precision;
    public final int width;

    public SOFNSegment(int v, int v1, InputStream inputStream0) throws ImageReadException, IOException {
    }

    public SOFNSegment(int v, byte[] arr_b) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.formats.jpeg.segments.Segment
    public String getDescription() {
        return "SOFN (SOF" + (this.marker - 0xFFC0) + ") (" + this.getSegmentType() + ")";
    }
}

