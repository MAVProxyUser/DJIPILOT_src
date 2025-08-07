package kotlin.io;

import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.Intrinsics;

final class ExposingBufferByteArrayOutputStream extends ByteArrayOutputStream {
    public ExposingBufferByteArrayOutputStream(int v) {
    }

    public final byte[] getBuffer() {
        byte[] arr_b = this.buf;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_b, "buf");
        return arr_b;
    }
}

