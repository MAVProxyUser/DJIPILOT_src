package dji.thirdparty.okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.Buffer;

final class FileOperator {
    private final FileChannel fileChannel;

    FileOperator(FileChannel fileChannel0) {
    }

    public void read(long v, Buffer buffer0, long v1) throws IOException {
    }

    public void write(long v, Buffer buffer0, long v1) throws IOException {
        if(v1 >= 0L && v1 <= buffer0.size()) {
            long v2 = v;
            for(long v3 = v1; v3 > 0L; v3 -= v4) {
                long v4 = this.fileChannel.transferFrom(buffer0, v2, v3);
                v2 += v4;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}

