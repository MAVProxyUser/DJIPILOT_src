package org.msgpack.core.buffer;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

public class ChannelBufferInput implements MessageBufferInput {
    private final MessageBuffer buffer;
    private ReadableByteChannel channel;

    public ChannelBufferInput(ReadableByteChannel readableByteChannel0) {
        this(readableByteChannel0, 0x2000);
    }

    public ChannelBufferInput(ReadableByteChannel readableByteChannel0, int v) {
    }

    @Override
    public void close() throws IOException {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferInput
    public MessageBuffer next() throws IOException {
        ByteBuffer byteBuffer0 = this.buffer.sliceAsByteBuffer();
        while(byteBuffer0.remaining() > 0 && this.channel.read(byteBuffer0) != -1) {
        }
        byteBuffer0.flip();
        return byteBuffer0.remaining() == 0 ? null : this.buffer.slice(0, byteBuffer0.limit());
    }

    public ReadableByteChannel reset(ReadableByteChannel readableByteChannel0) throws IOException {
    }
}

