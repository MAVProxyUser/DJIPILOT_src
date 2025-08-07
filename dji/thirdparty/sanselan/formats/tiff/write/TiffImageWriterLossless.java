package dji.thirdparty.sanselan.formats.tiff.write;

import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.BinaryOutputStream;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import dji.thirdparty.sanselan.common.byteSources.ByteSourceArray;
import dji.thirdparty.sanselan.formats.tiff.TiffElement;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Comparator;
import java.util.List;

public class TiffImageWriterLossless extends TiffImageWriterBase {
    static class BufferOutputStream extends OutputStream {
        private final byte[] buffer;
        private int index;

        public BufferOutputStream(byte[] arr_b, int v) {
        }

        @Override
        public void write(int v) throws IOException {
            int v1 = this.index;
            byte[] arr_b = this.buffer;
            if(v1 < arr_b.length) {
                this.index = v1 + 1;
                arr_b[v1] = (byte)v;
                return;
            }
            throw new IOException("Buffer overflow.");
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    private static final Comparator ELEMENT_SIZE_COMPARATOR;
    private static final Comparator ITEM_SIZE_COMPARATOR;
    private final byte[] exifBytes;

    static {
    }

    public TiffImageWriterLossless(int v, byte[] arr_b) {
        super(v);
        this.exifBytes = arr_b;
    }

    public TiffImageWriterLossless(byte[] arr_b) {
        this.exifBytes = arr_b;
    }

    private List analyzeOldTiff() throws ImageWriteException, IOException {
    }

    private void dumpElements(ByteSource byteSource0, List list0) throws IOException {
    }

    private void dumpElements(List list0) throws IOException {
        this.dumpElements(new ByteSourceArray(this.exifBytes), list0);
    }

    private int updateOffsetsStep(List list0, List list1) throws IOException, ImageWriteException {
    }

    @Override  // dji.thirdparty.sanselan.formats.tiff.write.TiffImageWriterBase
    public void write(OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws IOException, ImageWriteException {
    }

    private void writeStep(OutputStream outputStream0, TiffOutputSet tiffOutputSet0, List list0, List list1, int v) throws IOException, ImageWriteException {
        TiffOutputDirectory tiffOutputDirectory0 = tiffOutputSet0.getRootDirectory();
        byte[] arr_b = new byte[v];
        System.arraycopy(this.exifBytes, 0, arr_b, 0, Math.min(this.exifBytes.length, arr_b.length));
        this.writeImageFileHeader(new BinaryOutputStream(new BufferOutputStream(arr_b, 0), this.byteOrder), tiffOutputDirectory0.getOffset());
        for(int v2 = 0; v2 < list0.size(); ++v2) {
            TiffElement tiffElement0 = (TiffElement)list0.get(v2);
            for(int v3 = 0; v3 < tiffElement0.length; ++v3) {
                int v4 = tiffElement0.offset + v3;
                if(v4 < arr_b.length) {
                    arr_b[v4] = 0;
                }
            }
        }
        for(int v1 = 0; v1 < list1.size(); ++v1) {
            TiffOutputItem tiffOutputItem0 = (TiffOutputItem)list1.get(v1);
            tiffOutputItem0.writeItem(new BinaryOutputStream(new BufferOutputStream(arr_b, tiffOutputItem0.getOffset()), this.byteOrder));
        }
        outputStream0.write(arr_b);
    }

    final class dji.thirdparty.sanselan.formats.tiff.write.TiffImageWriterLossless.1 implements Comparator {
        dji.thirdparty.sanselan.formats.tiff.write.TiffImageWriterLossless.1() {
            super();
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }


    final class dji.thirdparty.sanselan.formats.tiff.write.TiffImageWriterLossless.2 implements Comparator {
        @Override
        public int compare(Object object0, Object object1) {
        }
    }

}

