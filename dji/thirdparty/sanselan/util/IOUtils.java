package dji.thirdparty.sanselan.util;

import dji.thirdparty.sanselan.SanselanConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;

public class IOUtils implements SanselanConstants {
    public static final boolean copyFileNio(File file0, File file1) throws IOException {
        FileChannel fileChannel2;
        FileChannel fileChannel1;
        FileChannel fileChannel0 = null;
        try {
            fileChannel1 = new FileInputStream(file0).getChannel();
        }
        catch(Throwable throwable0) {
            fileChannel2 = null;
            goto label_28;
        }
        try {
            fileChannel2 = new FileOutputStream(file1).getChannel();
        }
        catch(Throwable throwable1) {
            fileChannel0 = fileChannel1;
            throwable0 = throwable1;
            fileChannel2 = null;
            goto label_28;
        }
        try {
            long v = fileChannel1.size();
            for(long v1 = 0L; v1 < v; v1 += fileChannel1.transferTo(v1, 0x1000000L, fileChannel2)) {
            }
            fileChannel1.close();
        }
        catch(Throwable throwable2) {
            fileChannel0 = fileChannel1;
            throwable0 = throwable2;
            goto label_28;
        }
        try {
            fileChannel2.close();
            return true;
        }
        catch(Throwable throwable0) {
        }
    label_28:
        if(fileChannel0 != null) {
            try {
                fileChannel0.close();
            }
            catch(IOException iOException0) {
                Debug.debug(iOException0);
            }
        }
        if(fileChannel2 != null) {
            try {
                fileChannel2.close();
            }
            catch(IOException iOException1) {
                Debug.debug(iOException1);
            }
        }
        throw throwable0;
    }

    public static void copyStreamToStream(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    public static void copyStreamToStream(InputStream inputStream0, OutputStream outputStream0, boolean z) throws IOException {
    }

    public static byte[] getFileBytes(File file0) throws IOException {
    }

    public static byte[] getInputStreamBytes(InputStream inputStream0) throws IOException {
    }

    public static void putInputStreamToFile(InputStream inputStream0, File file0) throws IOException {
    }

    public static void writeToFile(byte[] arr_b, File file0) throws IOException {
    }
}

