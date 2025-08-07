package org.msgpack.core.buffer;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

public interface MessageBufferOutput extends Closeable, Flushable {
    void add(byte[] arg1, int arg2, int arg3) throws IOException;

    MessageBuffer next(int arg1) throws IOException;

    void write(byte[] arg1, int arg2, int arg3) throws IOException;

    void writeBuffer(int arg1) throws IOException;
}

