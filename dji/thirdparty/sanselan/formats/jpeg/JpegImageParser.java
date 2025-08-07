package dji.thirdparty.sanselan.formats.jpeg;

import dji.thirdparty.sanselan.ImageFormat;
import dji.thirdparty.sanselan.ImageInfo;
import dji.thirdparty.sanselan.ImageParser;
import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.common.IImageMetadata;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import dji.thirdparty.sanselan.formats.jpeg.segments.GenericSegment;
import dji.thirdparty.sanselan.formats.tiff.TiffImageMetadata;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffTagConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JpegImageParser extends ImageParser implements JpegConstants, TiffTagConstants {
    public static final String[] AcceptedExtensions;
    private static final String DEFAULT_EXTENSION;
    public static final boolean permissive;

    static {
    }

    static boolean access$000(JpegImageParser jpegImageParser0, int v, int[] arr_v) {
    }

    private byte[] assembleSegments(ArrayList arrayList0) throws ImageReadException, IOException {
    }

    private byte[] assembleSegments(ArrayList arrayList0, boolean z) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public boolean dumpImageFile(PrintWriter printWriter0, ByteSource byteSource0) throws ImageReadException, IOException {
    }

    private void dumpSegments(ArrayList arrayList0) {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public boolean embedICCProfile(File file0, File file1, byte[] arr_b) {
    }

    public byte[] embedICCProfile(byte[] arr_b, byte[] arr_b1) {
    }

    private ArrayList filterAPP1Segments(ArrayList arrayList0) {
    }

    private ArrayList filterSegments(ArrayList arrayList0, List list0) {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public String[] getAcceptedExtensions() {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public ImageFormat[] getAcceptedTypes() {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public String getDefaultExtension() {
    }

    public TiffImageMetadata getExifMetadata(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }

    public byte[] getExifRawData(ByteSource byteSource0) throws ImageReadException, IOException {
        ArrayList arrayList0 = this.readSegments(byteSource0, new int[]{0xFFE1}, false);
        if(arrayList0 != null && arrayList0.size() >= 1) {
            ArrayList arrayList1 = this.filterAPP1Segments(arrayList0);
            if(this.debug) {
                System.out.println("exif_segments.size: " + arrayList1.size());
            }
            if(arrayList1.size() < 1) {
                return null;
            }
            if(arrayList1.size() <= 1) {
                return this.getByteArrayTail("trimmed exif bytes", ((GenericSegment)arrayList1.get(0)).bytes, 6);
            }
            throw new ImageReadException("Sanselan currently can\'t parse EXIF metadata split across multiple APP1 segments.  Please send this image to the Sanselan project.");
        }
        return null;
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public byte[] getICCProfileBytes(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public ImageInfo getImageInfo(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }

    public int[] getImageSize(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public IImageMetadata getMetadata(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
        TiffImageMetadata tiffImageMetadata0 = this.getExifMetadata(byteSource0, map0);
        return tiffImageMetadata0 == null ? null : new JpegImageMetadata(null, tiffImageMetadata0);
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public String getName() {
    }

    public Object getPhotoshopMetadata(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public String getXmpXml(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }

    public boolean hasExifSegment(ByteSource byteSource0) throws ImageReadException, IOException {

        class dji.thirdparty.sanselan.formats.jpeg.JpegImageParser.2 implements Visitor {
            final boolean[] val$result;

            dji.thirdparty.sanselan.formats.jpeg.JpegImageParser.2(JpegImageParser jpegImageParser0, boolean[] arr_z) {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean beginSOS() {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public void visitSOS(int v, byte[] arr_b, byte[] arr_b1) {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean visitSOS(int v, byte[] arr_b, InputStream inputStream0) {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean visitSegment(int v, byte[] arr_b, int v1, byte[] arr_b1, byte[] arr_b2) throws ImageReadException, IOException {
            }
        }

    }

    public boolean hasIptcSegment(ByteSource byteSource0) throws ImageReadException, IOException {
    }

    public boolean hasXmpSegment(ByteSource byteSource0) throws ImageReadException, IOException {
    }

    public static boolean isExifAPP1Segment(GenericSegment genericSegment0) {
    }

    private boolean keepMarker(int v, int[] arr_v) {
    }

    public ArrayList readSegments(ByteSource byteSource0, int[] arr_v, boolean z) throws ImageReadException, IOException {
    }

    public ArrayList readSegments(ByteSource byteSource0, int[] arr_v, boolean z, boolean z1) throws ImageReadException, IOException {

        class dji.thirdparty.sanselan.formats.jpeg.JpegImageParser.1 implements Visitor {
            final int[] val$markers;
            final ArrayList val$result;
            final boolean val$returnAfterFirst;

            dji.thirdparty.sanselan.formats.jpeg.JpegImageParser.1(JpegImageParser jpegImageParser0, int[] arr_v, ArrayList arrayList0, boolean z) {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean beginSOS() {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public void visitSOS(int v, byte[] arr_b, byte[] arr_b1) {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean visitSOS(int v, byte[] arr_b, InputStream inputStream0) {
                return false;
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean visitSegment(int v, byte[] arr_b, int v1, byte[] arr_b1, byte[] arr_b2) throws ImageReadException, IOException {
            }
        }

    }
}

