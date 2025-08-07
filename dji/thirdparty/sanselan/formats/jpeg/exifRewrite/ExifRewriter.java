package dji.thirdparty.sanselan.formats.jpeg.exifRewrite;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.BinaryFileParser;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import dji.thirdparty.sanselan.common.byteSources.ByteSourceFile;
import dji.thirdparty.sanselan.common.byteSources.ByteSourceInputStream;
import dji.thirdparty.sanselan.formats.jpeg.JpegConstants;
import dji.thirdparty.sanselan.formats.jpeg.JpegUtils.Visitor;
import dji.thirdparty.sanselan.formats.tiff.write.TiffImageWriterBase;
import dji.thirdparty.sanselan.formats.tiff.write.TiffImageWriterLossless;
import dji.thirdparty.sanselan.formats.tiff.write.TiffImageWriterLossy;
import dji.thirdparty.sanselan.formats.tiff.write.TiffOutputSet;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class ExifRewriter extends BinaryFileParser implements JpegConstants {
    public static class ExifOverflowException extends ImageWriteException {
        public ExifOverflowException(String s) {
        }
    }

    static abstract class JFIFPiece {
        private JFIFPiece() {
        }

        JFIFPiece(dji.thirdparty.sanselan.formats.jpeg.exifRewrite.ExifRewriter.1 exifRewriter$10) {
        }

        protected abstract void write(OutputStream arg1) throws IOException;
    }

    static class JFIFPieceImageData extends JFIFPiece {
        public final byte[] imageData;
        public final InputStream isImageData;
        public final byte[] markerBytes;

        public JFIFPieceImageData(byte[] arr_b, InputStream inputStream0) {
        }

        public JFIFPieceImageData(byte[] arr_b, byte[] arr_b1) {
        }

        @Override  // dji.thirdparty.sanselan.formats.jpeg.exifRewrite.ExifRewriter$JFIFPiece
        protected void write(OutputStream outputStream0) throws IOException {
        }
    }

    static class JFIFPieceSegment extends JFIFPiece {
        public final int marker;
        public final byte[] markerBytes;
        public final byte[] markerLengthBytes;
        public final byte[] segmentData;

        public JFIFPieceSegment(int v, byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
        }

        @Override  // dji.thirdparty.sanselan.formats.jpeg.exifRewrite.ExifRewriter$JFIFPiece
        protected void write(OutputStream outputStream0) throws IOException {
            outputStream0.write(this.markerBytes);
            outputStream0.write(this.markerLengthBytes);
            outputStream0.write(this.segmentData);
        }
    }

    static class JFIFPieceSegmentExif extends JFIFPieceSegment {
        public JFIFPieceSegmentExif(int v, byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
        }
    }

    static class JFIFPieces {
        public final List exifPieces;
        public final List pieces;

        public JFIFPieces(List list0, List list1) {
        }
    }

    public ExifRewriter() {
    }

    public ExifRewriter(int v) {
    }

    private JFIFPieces analyzeJFIF(ByteSource byteSource0) throws ImageReadException, IOException {

        class dji.thirdparty.sanselan.formats.jpeg.exifRewrite.ExifRewriter.1 implements Visitor {
            final List val$exifPieces;
            final ArrayList val$pieces;

            dji.thirdparty.sanselan.formats.jpeg.exifRewrite.ExifRewriter.1(ArrayList arrayList0, List list0) {
                ExifRewriter.this = exifRewriter0;
                this.val$pieces = arrayList0;
                this.val$exifPieces = list0;
                super();
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean beginSOS() {
                return true;
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public void visitSOS(int v, byte[] arr_b, byte[] arr_b1) {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean visitSOS(int v, byte[] arr_b, InputStream inputStream0) {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean visitSegment(int v, byte[] arr_b, int v1, byte[] arr_b1, byte[] arr_b2) throws ImageReadException, IOException {
                if(v != 0xFFE1) {
                    JFIFPieceSegment exifRewriter$JFIFPieceSegment0 = new JFIFPieceSegment(v, arr_b, arr_b1, arr_b2);
                    this.val$pieces.add(exifRewriter$JFIFPieceSegment0);
                    return true;
                }
                if(!BinaryFileParser.byteArrayHasPrefix(arr_b2, JpegConstants.EXIF_IDENTIFIER_CODE)) {
                    JFIFPieceSegment exifRewriter$JFIFPieceSegment1 = new JFIFPieceSegment(0xFFE1, arr_b, arr_b1, arr_b2);
                    this.val$pieces.add(exifRewriter$JFIFPieceSegment1);
                    return true;
                }
                JFIFPieceSegmentExif exifRewriter$JFIFPieceSegmentExif0 = new JFIFPieceSegmentExif(0xFFE1, arr_b, arr_b1, arr_b2);
                this.val$pieces.add(exifRewriter$JFIFPieceSegmentExif0);
                this.val$exifPieces.add(exifRewriter$JFIFPieceSegmentExif0);
                return true;
            }
        }

    }

    public void removeExifMetadata(ByteSource byteSource0, OutputStream outputStream0) throws ImageReadException, IOException, ImageWriteException {
    }

    public void removeExifMetadata(File file0, OutputStream outputStream0) throws ImageReadException, IOException, ImageWriteException {
        this.removeExifMetadata(new ByteSourceFile(file0), outputStream0);
    }

    public void removeExifMetadata(InputStream inputStream0, OutputStream outputStream0) throws ImageReadException, IOException, ImageWriteException {
        this.removeExifMetadata(new ByteSourceInputStream(inputStream0, null), outputStream0);
    }

    public void removeExifMetadata(byte[] arr_b, OutputStream outputStream0) throws ImageReadException, IOException, ImageWriteException {
    }

    public void updateExifMetadataLossless(ByteSource byteSource0, OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws ImageReadException, IOException, ImageWriteException {
        TiffImageWriterLossless tiffImageWriterLossless0;
        JFIFPieces exifRewriter$JFIFPieces0 = this.analyzeJFIF(byteSource0);
        List list0 = exifRewriter$JFIFPieces0.pieces;
        if(exifRewriter$JFIFPieces0.exifPieces.size() > 0) {
            byte[] arr_b = this.getByteArrayTail("trimmed exif bytes", ((JFIFPieceSegment)exifRewriter$JFIFPieces0.exifPieces.get(0)).segmentData, 6);
            tiffImageWriterLossless0 = new TiffImageWriterLossless(tiffOutputSet0.byteOrder, arr_b);
        }
        else {
            tiffImageWriterLossless0 = new TiffImageWriterLossy(tiffOutputSet0.byteOrder);
        }
        this.writeSegmentsReplacingExif(outputStream0, list0, this.writeExifSegment(tiffImageWriterLossless0, tiffOutputSet0, true));
    }

    public void updateExifMetadataLossless(File file0, OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws ImageReadException, IOException, ImageWriteException {
    }

    public void updateExifMetadataLossless(InputStream inputStream0, OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws ImageReadException, IOException, ImageWriteException {
    }

    public void updateExifMetadataLossless(byte[] arr_b, OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws ImageReadException, IOException, ImageWriteException {
    }

    public void updateExifMetadataLossy(ByteSource byteSource0, OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws ImageReadException, IOException, ImageWriteException {
    }

    public void updateExifMetadataLossy(File file0, OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws ImageReadException, IOException, ImageWriteException {
    }

    public void updateExifMetadataLossy(InputStream inputStream0, OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws ImageReadException, IOException, ImageWriteException {
        this.updateExifMetadataLossy(new ByteSourceInputStream(inputStream0, null), outputStream0, tiffOutputSet0);
    }

    public void updateExifMetadataLossy(byte[] arr_b, OutputStream outputStream0, TiffOutputSet tiffOutputSet0) throws ImageReadException, IOException, ImageWriteException {
    }

    private byte[] writeExifSegment(TiffImageWriterBase tiffImageWriterBase0, TiffOutputSet tiffOutputSet0, boolean z) throws IOException, ImageWriteException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        if(z) {
            byteArrayOutputStream0.write(ExifRewriter.EXIF_IDENTIFIER_CODE);
            byteArrayOutputStream0.write(0);
            byteArrayOutputStream0.write(0);
        }
        tiffImageWriterBase0.write(byteArrayOutputStream0, tiffOutputSet0);
        return byteArrayOutputStream0.toByteArray();
    }

    private void writeSegmentsReplacingExif(OutputStream outputStream0, List list0, byte[] arr_b) throws ImageWriteException, IOException {
    }
}

