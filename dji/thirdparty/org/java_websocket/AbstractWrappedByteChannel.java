package dji.thirdparty.org.java_websocket;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import javax.net.ssl.SSLException;

public class AbstractWrappedByteChannel implements WrappedByteChannel {
    private final ByteChannel channel;

    public AbstractWrappedByteChannel(WrappedByteChannel wrappedByteChannel0) {
    }

    public AbstractWrappedByteChannel(ByteChannel byteChannel0) {
        this.channel = byteChannel0;
    }

    @Override
    public void close() throws IOException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WrappedByteChannel
    public boolean isBlocking() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WrappedByteChannel
    public boolean isNeedRead() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WrappedByteChannel
    public boolean isNeedWrite() {
    }

    @Override
    public boolean isOpen() {
    }

    @Override
    public int read(ByteBuffer byteBuffer0) throws IOException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WrappedByteChannel
    public int readMore(ByteBuffer byteBuffer0) throws SSLException {
    }

    @Override
    public int write(ByteBuffer byteBuffer0) throws IOException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WrappedByteChannel
    public void writeMore() throws IOException {
        ByteChannel byteChannel0 = this.channel;
        if((byteChannel0 instanceof WrappedByteChannel)) {
            ((WrappedByteChannel)byteChannel0).writeMore();
        }
    }
}

