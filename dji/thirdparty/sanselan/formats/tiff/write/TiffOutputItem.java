package dji.thirdparty.sanselan.formats.tiff.write;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.BinaryOutputStream;
import dji.thirdparty.sanselan.formats.tiff.constants.AllTagConstants;
import java.io.IOException;

abstract class TiffOutputItem implements AllTagConstants {
    public static class Value extends TiffOutputItem {
        private final byte[] bytes;
        private final String name;

        public Value(String s, byte[] arr_b) {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.write.TiffOutputItem
        public String getItemDescription() {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.write.TiffOutputItem
        public int getItemLength() {
        }

        public void updateValue(byte[] arr_b) throws ImageWriteException {
        }

        @Override  // dji.thirdparty.sanselan.formats.tiff.write.TiffOutputItem
        public void writeItem(BinaryOutputStream binaryOutputStream0) throws IOException, ImageWriteException {
        }
    }

    public static final int UNDEFINED_VALUE;
    private int offset;

    TiffOutputItem() {
        this.offset = -1;
    }

    public abstract String getItemDescription();

    public abstract int getItemLength();

    protected int getOffset() {
    }

    protected void setOffset(int v) {
    }

    public abstract void writeItem(BinaryOutputStream arg1) throws IOException, ImageWriteException;
}

