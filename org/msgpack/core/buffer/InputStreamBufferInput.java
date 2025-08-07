package org.msgpack.core.buffer;

import java.io.IOException;
import java.io.InputStream;

public class InputStreamBufferInput implements MessageBufferInput {
    private final byte[] buffer;
    private InputStream in;

    public InputStreamBufferInput(InputStream inputStream0) {
    }

    public InputStreamBufferInput(InputStream inputStream0, int v) {
    }

    @Override
    public void close() throws IOException {
    }

    public static MessageBufferInput newBufferInput(InputStream inputStream0) {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferInput
    public MessageBuffer next() throws IOException {
    }

    public InputStream reset(InputStream inputStream0) throws IOException {
    }
}

