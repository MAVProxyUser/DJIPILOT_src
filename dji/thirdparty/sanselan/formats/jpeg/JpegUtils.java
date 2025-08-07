package dji.thirdparty.sanselan.formats.jpeg;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.ImageWriteException;
import dji.thirdparty.sanselan.common.BinaryFileParser;
import dji.thirdparty.sanselan.common.byteSources.ByteSource;
import dji.thirdparty.sanselan.util.Debug;
import java.io.IOException;
import java.io.InputStream;

public class JpegUtils extends BinaryFileParser implements JpegConstants {
    public interface Visitor {
        boolean beginSOS();

        void visitSOS(int arg1, byte[] arg2, byte[] arg3);

        boolean visitSOS(int arg1, byte[] arg2, InputStream arg3);

        boolean visitSegment(int arg1, byte[] arg2, int arg3, byte[] arg4, byte[] arg5) throws ImageReadException, IOException;
    }

    public JpegUtils() {
        this.setByteOrder(77);
    }

    public void dumpJFIF(ByteSource byteSource0) throws ImageReadException, IOException, ImageWriteException {

        class dji.thirdparty.sanselan.formats.jpeg.JpegUtils.1 implements Visitor {
            dji.thirdparty.sanselan.formats.jpeg.JpegUtils.1(JpegUtils jpegUtils0) {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean beginSOS() {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public void visitSOS(int v, byte[] arr_b, byte[] arr_b1) {
                Debug.debug(("SOS marker.  " + arr_b1.length + " bytes of image data."));
                Debug.debug("");
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean visitSOS(int v, byte[] arr_b, InputStream inputStream0) {
            }

            @Override  // dji.thirdparty.sanselan.formats.jpeg.JpegUtils$Visitor
            public boolean visitSegment(int v, byte[] arr_b, int v1, byte[] arr_b1, byte[] arr_b2) {
            }
        }

    }

    public static String getMarkerName(int v) {
    }

    public void traverseJFIF(ByteSource byteSource0, Visitor jpegUtils$Visitor0) throws ImageReadException, IOException {
    }
}

