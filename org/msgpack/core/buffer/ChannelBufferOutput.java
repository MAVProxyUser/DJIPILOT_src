package org.msgpack.core.buffer;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class ChannelBufferOutput implements MessageBufferOutput {
    private MessageBuffer buffer;
    private WritableByteChannel channel;

    public ChannelBufferOutput(WritableByteChannel writableByteChannel0) {
    }

    public ChannelBufferOutput(WritableByteChannel writableByteChannel0, int v) {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public void add(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public void flush() throws IOException {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public MessageBuffer next(int v) throws IOException {
    }

    public WritableByteChannel reset(WritableByteChannel writableByteChannel0) throws IOException {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public void write(byte[] arr_b, int v, int v1) throws IOException {
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(arr_b, v, v1);
        while(byteBuffer0.hasRemaining()) {
            this.channel.write(byteBuffer0);
        }
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public void writeBuffer(int v) throws IOException {
    }
}

