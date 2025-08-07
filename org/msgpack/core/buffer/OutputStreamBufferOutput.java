package org.msgpack.core.buffer;

import java.io.IOException;
import java.io.OutputStream;

public class OutputStreamBufferOutput implements MessageBufferOutput {
    private MessageBuffer buffer;
    private OutputStream out;

    public OutputStreamBufferOutput(OutputStream outputStream0) {
    }

    public OutputStreamBufferOutput(OutputStream outputStream0, int v) {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public void add(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public MessageBuffer next(int v) throws IOException {
    }

    public OutputStream reset(OutputStream outputStream0) throws IOException {
        OutputStream outputStream1 = this.out;
        this.out = outputStream0;
        return outputStream1;
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public void writeBuffer(int v) throws IOException {
    }
}

