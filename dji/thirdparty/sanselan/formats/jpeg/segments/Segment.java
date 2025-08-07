package dji.thirdparty.sanselan.formats.jpeg.segments;

import dji.thirdparty.sanselan.common.BinaryFileParser;
import java.io.PrintWriter;

public abstract class Segment extends BinaryFileParser {
    public final int length;
    public final int marker;

    public Segment(int v, int v1) {
    }

    public void dump(PrintWriter printWriter0) {
    }

    public abstract String getDescription();

    public String getSegmentType() {
    }

    @Override
    public String toString() {
    }
}

