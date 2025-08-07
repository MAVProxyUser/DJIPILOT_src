package dji.thirdparty.sanselan.formats.tiff;

import dji.thirdparty.sanselan.FormatCompliance;
import dji.thirdparty.sanselan.ImageFormat;
import dji.thirdparty.sanselan.ImageInfo;
import dji.thirdparty.sanselan.ImageParser;
import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.common.IImageMetadata;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import dji.thirdparty.sanselan.formats.tiff.constants.TiffConstants;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TiffImageParser extends ImageParser implements TiffConstants {
    private static final String[] ACCEPTED_EXTENSIONS;
    private static final String DEFAULT_EXTENSION;

    static {
        TiffImageParser.ACCEPTED_EXTENSIONS = new String[]{".tif", ".tiff"};
    }

    public List collectRawImageData(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public boolean dumpImageFile(PrintWriter printWriter0, ByteSource byteSource0) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public boolean embedICCProfile(File file0, File file1, byte[] arr_b) {
        return false;
    }

    public byte[] embedICCProfile(byte[] arr_b, byte[] arr_b1) {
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

    @Override  // dji.thirdparty.sanselan.ImageParser
    public FormatCompliance getFormatCompliance(ByteSource byteSource0) throws ImageReadException, IOException {
        FormatCompliance formatCompliance0 = FormatCompliance.getDefault();
        new TiffReader(TiffImageParser.isStrict(null)).readContents(byteSource0, null, formatCompliance0);
        return formatCompliance0;
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public byte[] getICCProfileBytes(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public ImageInfo getImageInfo(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
        float f5;
        float f4;
        int v5;
        int v4;
        float f2;
        int v3;
        FormatCompliance formatCompliance0 = FormatCompliance.getDefault();
        TiffContents tiffContents0 = new TiffReader(TiffImageParser.isStrict(map0)).readDirectories(byteSource0, false, formatCompliance0);
        TiffDirectory tiffDirectory0 = (TiffDirectory)tiffContents0.directories.get(0);
        TiffField tiffField0 = tiffDirectory0.findField(TiffImageParser.TIFF_TAG_IMAGE_WIDTH, true);
        TiffField tiffField1 = tiffDirectory0.findField(TiffImageParser.TIFF_TAG_IMAGE_LENGTH, true);
        if(tiffField0 != null && tiffField1 != null) {
            int v = tiffField1.getIntValue();
            int v1 = tiffField0.getIntValue();
            TiffField tiffField2 = tiffDirectory0.findField(TiffImageParser.TIFF_TAG_RESOLUTION_UNIT);
            int v2 = tiffField2 == null || tiffField2.getValue() == null ? 2 : tiffField2.getIntValue();
            double f = -1.0;
            switch(v2) {
                case 1: {
                    break;
                }
                case 2: {
                    f = 1.0;
                    break;
                }
                default: {
                    if(v2 == 3) {
                        f = 0.0254;
                    }
                }
            }
            TiffField tiffField3 = tiffDirectory0.findField(TiffImageParser.TIFF_TAG_XRESOLUTION);
            TiffField tiffField4 = tiffDirectory0.findField(TiffImageParser.TIFF_TAG_YRESOLUTION);
            if((f > 0.0)) {
                if(tiffField3 != null && tiffField3.getValue() != null) {
                    double f1 = tiffField3.getDoubleValue();
                    v3 = (int)(f1 / f);
                    f2 = (float)(((double)v1) / (f1 * f));
                }
                else {
                    v3 = -1;
                    f2 = -1.0f;
                }
                if(tiffField4 != null && tiffField4.getValue() != null) {
                    double f3 = tiffField4.getDoubleValue();
                    v4 = v3;
                    v5 = (int)(f3 / f);
                    f4 = (float)(((double)v) / (f3 * f));
                    f5 = f2;
                }
                else {
                    v4 = v3;
                    f5 = f2;
                    v5 = -1;
                    f4 = -1.0f;
                }
            }
            else {
                v5 = -1;
                f4 = -1.0f;
                v4 = -1;
                f5 = -1.0f;
            }
            TiffField tiffField5 = tiffDirectory0.findField(TiffImageParser.TIFF_TAG_BITS_PER_SAMPLE);
            int v6 = tiffField5 == null || tiffField5.getValue() == null ? -1 : tiffField5.getIntValueOrArraySum();
            ArrayList arrayList0 = new ArrayList();
            ArrayList arrayList1 = tiffDirectory0.entries;
            for(int v7 = 0; v7 < arrayList1.size(); ++v7) {
                arrayList0.add(((TiffField)arrayList1.get(v7)).toString());
            }
            ImageFormat imageFormat0 = ImageFormat.IMAGE_FORMAT_TIFF;
            int v8 = tiffContents0.directories.size();
            String s = "Tiff v." + tiffContents0.header.tiffVersion;
            boolean z = tiffDirectory0.findField(TiffImageParser.TIFF_TAG_COLOR_MAP) != null;
            switch(tiffDirectory0.findField(TiffImageParser.TIFF_TAG_COMPRESSION).getIntValue()) {
                case 2: {
                    return new ImageInfo(s, v6, arrayList0, imageFormat0, "TIFF Tag-based Image File Format", v, "image/tiff", v8, v5, f4, v4, f5, v1, false, false, z, 2, "CCITT 1D");
                }
                case 3: {
                    return new ImageInfo(s, v6, arrayList0, imageFormat0, "TIFF Tag-based Image File Format", v, "image/tiff", v8, v5, f4, v4, f5, v1, false, false, z, 2, "CCITT Group 3 1-Dimensional Modified Huffman run-length encoding.");
                }
                case 4: {
                    return new ImageInfo(s, v6, arrayList0, imageFormat0, "TIFF Tag-based Image File Format", v, "image/tiff", v8, v5, f4, v4, f5, v1, false, false, z, 2, "CCITT Group 4");
                }
                case 5: {
                    return new ImageInfo(s, v6, arrayList0, imageFormat0, "TIFF Tag-based Image File Format", v, "image/tiff", v8, v5, f4, v4, f5, v1, false, false, z, 2, "LZW");
                }
                case 6: {
                    return new ImageInfo(s, v6, arrayList0, imageFormat0, "TIFF Tag-based Image File Format", v, "image/tiff", v8, v5, f4, v4, f5, v1, false, false, z, 2, "JPEG");
                }
                case 1: 
                case 0x8003: {
                    return new ImageInfo(s, v6, arrayList0, imageFormat0, "TIFF Tag-based Image File Format", v, "image/tiff", v8, v5, f4, v4, f5, v1, false, false, z, 2, "None");
                }
                case 0x8005: {
                    break;
                }
                default: {
                    return new ImageInfo(s, v6, arrayList0, imageFormat0, "TIFF Tag-based Image File Format", v, "image/tiff", v8, v5, f4, v4, f5, v1, false, false, z, 2, "Unknown");
                }
            }
            return new ImageInfo(s, v6, arrayList0, imageFormat0, "TIFF Tag-based Image File Format", v, "image/tiff", v8, v5, f4, v4, f5, v1, false, false, z, 2, "PackBits");
        }
        throw new ImageReadException("TIFF image missing size info.");
    }

    public int[] getImageSize(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public IImageMetadata getMetadata(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
        FormatCompliance formatCompliance0 = FormatCompliance.getDefault();
        TiffContents tiffContents0 = new TiffReader(TiffImageParser.isStrict(map0)).readContents(byteSource0, map0, formatCompliance0);
        ArrayList arrayList0 = tiffContents0.directories;
        IImageMetadata iImageMetadata0 = new TiffImageMetadata(tiffContents0);
        for(int v = 0; v < arrayList0.size(); ++v) {
            TiffDirectory tiffDirectory0 = (TiffDirectory)arrayList0.get(v);
            Directory tiffImageMetadata$Directory0 = new Directory(tiffDirectory0);
            ArrayList arrayList1 = tiffDirectory0.getDirectoryEntrys();
            for(int v1 = 0; v1 < arrayList1.size(); ++v1) {
                tiffImageMetadata$Directory0.add(((TiffField)arrayList1.get(v1)));
            }
            ((TiffImageMetadata)iImageMetadata0).add(tiffImageMetadata$Directory0);
        }
        return iImageMetadata0;
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public String getName() {
    }

    @Override  // dji.thirdparty.sanselan.ImageParser
    public String getXmpXml(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
    }
}

