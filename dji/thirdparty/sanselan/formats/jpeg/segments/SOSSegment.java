package dji.thirdparty.sanselan.formats.jpeg.segments;

import dji.thirdparty.sanselan.ImageReadException;
import java.io.IOException;
import java.io.InputStream;

public class SOSSegment extends Segment {
    public SOSSegment(int v, int v1, InputStream inputStream0) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.formats.jpeg.segments.Segment
    public String getDescription() {
        return "SOS (" + this.getSegmentType() + ")";
    }
}

