package dji.thirdparty.sanselan.formats.tiff;

import java.util.Comparator;

public abstract class TiffElement {
    public static abstract class DataElement extends TiffElement {
        public final byte[] data;

        public DataElement(int v, int v1, byte[] arr_b) {
        }
    }

    public static final class Stub extends TiffElement {
        public Stub(int v, int v1) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.TiffElement
        public String getElementDescription(boolean z) {
            return "Element, offset: " + this.offset + ", length: " + this.length + ", last: " + (this.offset + this.length) + "";
        }
    }

    public static final Comparator COMPARATOR;
    public final int length;
    public final int offset;

    static {
    }

    public TiffElement(int v, int v1) {
    }

    public String getElementDescription() {
    }

    public abstract String getElementDescription(boolean arg1);

    final class dji.thirdparty.sanselan.formats.tiff.TiffElement.1 implements Comparator {
        @Override
        public int compare(Object object0, Object object1) {
        }
    }

}

