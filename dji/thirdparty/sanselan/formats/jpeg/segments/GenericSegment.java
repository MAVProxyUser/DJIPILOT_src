package dji.thirdparty.sanselan.formats.jpeg.segments;

import dji.thirdparty.sanselan.ImageReadException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public abstract class GenericSegment extends Segment {
    public final byte[] bytes;

    public GenericSegment(int v, int v1, InputStream inputStream0) throws ImageReadException, IOException {
    }

    public GenericSegment(int v, byte[] arr_b) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.formats.jpeg.segments.Segment
    public void dump(PrintWriter printWriter0) {
    }

    public void dump(PrintWriter printWriter0, int v) {
        for(int v1 = 0; v1 < 50; ++v1) {
            int v2 = v1 + v;
            if(v2 >= this.bytes.length) {
                return;
            }
            this.debugNumber(printWriter0, "\t" + v2, ((int)this.bytes[v2]));
        }
    }
}

