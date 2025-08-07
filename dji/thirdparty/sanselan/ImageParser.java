package dji.thirdparty.sanselan;

import dji.thirdparty.sanselan.common.BinaryFileParser;
import dji.thirdparty.sanselan.common.IImageMetadata;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import dji.thirdparty.sanselan.common.byteSources.ByteSourceArray;
import dji.thirdparty.sanselan.common.byteSources.ByteSourceFile;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

public abstract class ImageParser extends BinaryFileParser implements SanselanConstants {
    protected final boolean canAcceptExtension(File file0) {
    }

    protected final boolean canAcceptExtension(String s) {
    }

    public boolean canAcceptType(ImageFormat imageFormat0) {
    }

    public final String dumpImageFile(ByteSource byteSource0) throws ImageReadException, IOException {
    }

    public final String dumpImageFile(File file0) throws ImageReadException, IOException {
    }

    public final String dumpImageFile(byte[] arr_b) throws ImageReadException, IOException {
    }

    public boolean dumpImageFile(PrintWriter printWriter0, ByteSource byteSource0) throws ImageReadException, IOException {
    }

    public abstract boolean embedICCProfile(File arg1, File arg2, byte[] arg3);

    protected abstract String[] getAcceptedExtensions();

    protected abstract ImageFormat[] getAcceptedTypes();

    public static final ImageParser[] getAllImageParsers() {
    }

    public abstract String getDefaultExtension();

    public FormatCompliance getFormatCompliance(ByteSource byteSource0) throws ImageReadException, IOException {
    }

    public final FormatCompliance getFormatCompliance(File file0) throws ImageReadException, IOException {
        return this.canAcceptExtension(file0) ? this.getFormatCompliance(new ByteSourceFile(file0)) : null;
    }

    public final FormatCompliance getFormatCompliance(byte[] arr_b) throws ImageReadException, IOException {
        return this.getFormatCompliance(new ByteSourceArray(arr_b));
    }

    public abstract byte[] getICCProfileBytes(ByteSource arg1, Map arg2) throws ImageReadException, IOException;

    public final byte[] getICCProfileBytes(File file0) throws ImageReadException, IOException {
        return this.getICCProfileBytes(file0, null);
    }

    public final byte[] getICCProfileBytes(File file0, Map map0) throws ImageReadException, IOException {
    }

    public final byte[] getICCProfileBytes(byte[] arr_b) throws ImageReadException, IOException {
    }

    public final byte[] getICCProfileBytes(byte[] arr_b, Map map0) throws ImageReadException, IOException {
    }

    public final ImageInfo getImageInfo(ByteSource byteSource0) throws ImageReadException, IOException {
    }

    public abstract ImageInfo getImageInfo(ByteSource arg1, Map arg2) throws ImageReadException, IOException;

    public final ImageInfo getImageInfo(File file0, Map map0) throws ImageReadException, IOException {
    }

    public final ImageInfo getImageInfo(byte[] arr_b, Map map0) throws ImageReadException, IOException {
        return this.getImageInfo(new ByteSourceArray(arr_b), map0);
    }

    public final IImageMetadata getMetadata(ByteSource byteSource0) throws ImageReadException, IOException {
    }

    public abstract IImageMetadata getMetadata(ByteSource arg1, Map arg2) throws ImageReadException, IOException;

    public final IImageMetadata getMetadata(File file0) throws ImageReadException, IOException {
    }

    public final IImageMetadata getMetadata(File file0, Map map0) throws ImageReadException, IOException {
    }

    public final IImageMetadata getMetadata(byte[] arr_b, Map map0) throws ImageReadException, IOException {
    }

    public abstract String getName();

    public abstract String getXmpXml(ByteSource arg1, Map arg2) throws ImageReadException, IOException;

    public static final boolean isStrict(Map map0) {
    }
}

