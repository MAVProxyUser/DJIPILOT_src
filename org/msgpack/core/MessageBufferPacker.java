package org.msgpack.core;

import java.io.IOException;
import java.util.List;
import org.msgpack.core.buffer.ArrayBufferOutput;
import org.msgpack.core.buffer.MessageBuffer;
import org.msgpack.core.buffer.MessageBufferOutput;

public class MessageBufferPacker extends MessagePacker {
    protected MessageBufferPacker(PackerConfig messagePack$PackerConfig0) {
    }

    protected MessageBufferPacker(ArrayBufferOutput arrayBufferOutput0, PackerConfig messagePack$PackerConfig0) {
    }

    public void clear() {
    }

    private ArrayBufferOutput getArrayBufferOut() {
    }

    @Override  // org.msgpack.core.MessagePacker
    public MessageBufferOutput reset(MessageBufferOutput messageBufferOutput0) throws IOException {
    }

    public List toBufferList() {
        try {
            this.flush();
            return this.getArrayBufferOut().toBufferList();
        }
        catch(IOException iOException0) {
            throw new RuntimeException(iOException0);
        }
    }

    public byte[] toByteArray() {
    }

    public MessageBuffer toMessageBuffer() {
        try {
            this.flush();
            return this.getArrayBufferOut().toMessageBuffer();
        }
        catch(IOException iOException0) {
            throw new RuntimeException(iOException0);
        }
    }
}

