package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.Buffer;

final class FileOperator {
    private final FileChannel fileChannel;

    FileOperator(FileChannel fileChannel0) {
        this.fileChannel = fileChannel0;
    }

    public void read(long v, Buffer buffer0, long v1) throws IOException {
        if(v1 >= 0L) {
            while(v1 > 0L) {
                long v2 = this.fileChannel.transferTo(v, v1, buffer0);
                v += v2;
                v1 -= v2;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public void write(long v, Buffer buffer0, long v1) throws IOException {
    }
}

