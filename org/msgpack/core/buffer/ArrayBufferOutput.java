package org.msgpack.core.buffer;

import java.util.Iterator;
import java.util.List;

public class ArrayBufferOutput implements MessageBufferOutput {
    private int bufferSize;
    private MessageBuffer lastBuffer;
    private List list;

    public ArrayBufferOutput() {
    }

    public ArrayBufferOutput(int v) {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public void add(byte[] arr_b, int v, int v1) {
        MessageBuffer messageBuffer0 = MessageBuffer.wrap(arr_b, v, v1);
        this.list.add(messageBuffer0);
    }

    public void clear() {
    }

    @Override
    public void close() {
    }

    @Override
    public void flush() {
    }

    public int getSize() {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public MessageBuffer next(int v) {
    }

    public List toBufferList() {
    }

    public byte[] toByteArray() {
        byte[] arr_b = new byte[this.getSize()];
        Iterator iterator0 = this.list.iterator();
        for(int v = 0; iterator0.hasNext(); v += ((MessageBuffer)object0).size()) {
            Object object0 = iterator0.next();
            ((MessageBuffer)object0).getBytes(0, arr_b, v, ((MessageBuffer)object0).size());
        }
        return arr_b;
    }

    public MessageBuffer toMessageBuffer() {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public void write(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.msgpack.core.buffer.MessageBufferOutput
    public void writeBuffer(int v) {
    }
}

