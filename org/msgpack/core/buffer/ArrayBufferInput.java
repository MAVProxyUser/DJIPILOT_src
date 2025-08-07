package org.msgpack.core.buffer;

import java.io.IOException;
import org.msgpack.core.Preconditions;

public class ArrayBufferInput implements MessageBufferInput {
    private MessageBuffer buffer;
    private boolean isEmpty;

    public ArrayBufferInput(MessageBuffer messageBuffer0) {
    }

    public ArrayBufferInput(byte[] arr_b) {
    }

    public ArrayBufferInput(byte[] arr_b, int v, int v1) {
        this(MessageBuffer.wrap(((byte[])Preconditions.checkNotNull(arr_b, "input array is null")), v, v1));
    }

    @Override
    public void close() throws IOException {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferInput
    public MessageBuffer next() throws IOException {
    }

    public MessageBuffer reset(MessageBuffer messageBuffer0) {
    }

    public void reset(byte[] arr_b) {
    }

    public void reset(byte[] arr_b, int v, int v1) {
    }
}

