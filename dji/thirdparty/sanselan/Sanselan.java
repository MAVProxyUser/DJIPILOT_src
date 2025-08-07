package dji.thirdparty.sanselan;

import dji.thirdparty.sanselan.common.IImageMetadata;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public abstract class Sanselan implements SanselanConstants {
    private static final ImageParser getImageParser(ByteSource byteSource0) throws ImageReadException, IOException {
    }

    private static IImageMetadata getMetadata(ByteSource byteSource0, Map map0) throws ImageReadException, IOException {
        return Sanselan.getImageParser(byteSource0).getMetadata(byteSource0, map0);
    }

    public static IImageMetadata getMetadata(File file0) throws ImageReadException, IOException {
    }

    public static IImageMetadata getMetadata(File file0, Map map0) throws ImageReadException, IOException {
    }

    public static IImageMetadata getMetadata(InputStream inputStream0, String s) throws ImageReadException, IOException {
    }

    public static IImageMetadata getMetadata(InputStream inputStream0, String s, Map map0) throws ImageReadException, IOException {
    }

    public static IImageMetadata getMetadata(byte[] arr_b) throws ImageReadException, IOException {
        return Sanselan.getMetadata(arr_b, null);
    }

    public static IImageMetadata getMetadata(byte[] arr_b, Map map0) throws ImageReadException, IOException {
    }

    public static ImageFormat guessFormat(ByteSource byteSource0) throws ImageReadException, IOException {
    }
}

