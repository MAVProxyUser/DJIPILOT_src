package dji.thirdparty.sanselan.formats.jpeg.segments;

import dji.thirdparty.sanselan.ImageReadException;
import java.io.IOException;
import java.io.InputStream;

public class UnknownSegment extends GenericSegment {
    public UnknownSegment(int v, int v1, InputStream inputStream0) throws ImageReadException, IOException {
    }

    public UnknownSegment(int v, byte[] arr_b) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.formats.jpeg.segments.Segment
    public String getDescription() {
    }
}

