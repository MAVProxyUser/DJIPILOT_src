package dji.thirdparty.sanselan.formats.jpeg.segments;

import dji.thirdparty.sanselan.ImageReadException;
import java.io.IOException;
import java.io.InputStream;

public class App2Segment extends APPNSegment implements Comparable {
    public final int cur_marker;
    public final byte[] icc_bytes;
    public final int num_markers;

    public App2Segment(int v, int v1, InputStream inputStream0) throws ImageReadException, IOException {
    }

    public App2Segment(int v, byte[] arr_b) throws ImageReadException, IOException {
    }

    @Override
    public int compareTo(Object object0) {
    }
}

