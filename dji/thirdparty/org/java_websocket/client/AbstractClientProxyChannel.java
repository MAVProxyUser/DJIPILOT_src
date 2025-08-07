package dji.thirdparty.org.java_websocket.client;

import dji.thirdparty.org.java_websocket.AbstractWrappedByteChannel;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

public abstract class AbstractClientProxyChannel extends AbstractWrappedByteChannel {
    protected final ByteBuffer proxyHandshake;

    public AbstractClientProxyChannel(ByteChannel byteChannel0) {
    }

    public abstract String buildHandShake();

    @Override  // dji.thirdparty.org.java_websocket.AbstractWrappedByteChannel
    public int write(ByteBuffer byteBuffer0) throws IOException {
    }
}

