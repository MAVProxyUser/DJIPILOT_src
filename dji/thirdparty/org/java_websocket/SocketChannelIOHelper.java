package dji.thirdparty.org.java_websocket;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

public class SocketChannelIOHelper {
    static final boolean $assertionsDisabled;

    static {
    }

    public static boolean batch(WebSocketImpl webSocketImpl0, ByteChannel byteChannel0) throws IOException {
        WrappedByteChannel wrappedByteChannel0;
        ByteBuffer byteBuffer0 = (ByteBuffer)webSocketImpl0.outQueue.peek();
        if(byteBuffer0 != null) {
            do {
                byteChannel0.write(byteBuffer0);
                if(byteBuffer0.remaining() > 0) {
                    return false;
                }
                webSocketImpl0.outQueue.poll();
                byteBuffer0 = (ByteBuffer)webSocketImpl0.outQueue.peek();
            }
            while(byteBuffer0 != null);
            wrappedByteChannel0 = null;
        }
        else if((byteChannel0 instanceof WrappedByteChannel)) {
            wrappedByteChannel0 = (WrappedByteChannel)byteChannel0;
            if(wrappedByteChannel0.isNeedWrite()) {
                wrappedByteChannel0.writeMore();
            }
        }
        else {
            wrappedByteChannel0 = null;
        }
        if((webSocketImpl0.outQueue.isEmpty()) && (webSocketImpl0.isFlushAndClose())) {
            synchronized(webSocketImpl0) {
                webSocketImpl0.closeConnection();
                return wrappedByteChannel0 == null || !((WrappedByteChannel)byteChannel0).isNeedWrite();
            }
        }
        return wrappedByteChannel0 == null || !((WrappedByteChannel)byteChannel0).isNeedWrite();
    }

    public static boolean read(ByteBuffer byteBuffer0, WebSocketImpl webSocketImpl0, ByteChannel byteChannel0) throws IOException {
    }

    public static boolean readMore(ByteBuffer byteBuffer0, WebSocketImpl webSocketImpl0, WrappedByteChannel wrappedByteChannel0) throws IOException {
    }

    public static void writeBlocking(WebSocketImpl webSocketImpl0, ByteChannel byteChannel0) throws InterruptedException, IOException {
    }
}

