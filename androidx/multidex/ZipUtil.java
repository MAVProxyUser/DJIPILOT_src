package androidx.multidex;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.ZipException;

final class ZipUtil {
    static class CentralDirectory {
        long offset;
        long size;

    }

    private static final int BUFFER_SIZE;
    private static final int ENDHDR;
    private static final int awl;

    static long Wwwwwwwwwwwwwwwwwwwwwwwww(File file0) throws IOException {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessFile randomAccessFile0, CentralDirectory zipUtil$CentralDirectory0) throws IOException {
    }

    static CentralDirectory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessFile randomAccessFile0) throws IOException, ZipException {
        long v = randomAccessFile0.length() - 22L;
        long v1 = 0L;
        if(v >= 0L) {
            if(v - 0x10000L >= 0L) {
                v1 = v - 0x10000L;
            }
            do {
                randomAccessFile0.seek(v);
                if(randomAccessFile0.readInt() == 0x504B0506) {
                    randomAccessFile0.skipBytes(2);
                    randomAccessFile0.skipBytes(2);
                    randomAccessFile0.skipBytes(2);
                    randomAccessFile0.skipBytes(2);
                    CentralDirectory zipUtil$CentralDirectory0 = new CentralDirectory();
                    zipUtil$CentralDirectory0.size = ((long)Integer.reverseBytes(randomAccessFile0.readInt())) & 0xFFFFFFFFL;
                    zipUtil$CentralDirectory0.offset = ((long)Integer.reverseBytes(randomAccessFile0.readInt())) & 0xFFFFFFFFL;
                    return zipUtil$CentralDirectory0;
                }
                --v;
            }
            while(v >= v1);
            throw new ZipException("End Of Central Directory signature not found");
        }
        throw new ZipException("File too short to be a zip file: " + randomAccessFile0.length());
    }
}

