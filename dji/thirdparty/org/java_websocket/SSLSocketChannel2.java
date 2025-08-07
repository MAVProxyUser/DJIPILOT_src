package dji.thirdparty.org.java_websocket;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult.Status;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

public class SSLSocketChannel2 implements WrappedByteChannel, ByteChannel {
    static final boolean $assertionsDisabled;
    protected static ByteBuffer emptybuffer;
    protected SSLEngineResult engineResult;
    private SSLEngineResult.Status engineStatus;
    protected ExecutorService exec;
    protected ByteBuffer inCrypt;
    protected ByteBuffer inData;
    protected ByteBuffer outCrypt;
    protected SelectionKey selectionKey;
    protected SocketChannel socketChannel;
    protected SSLEngine sslEngine;
    protected List tasks;

    static {
    }

    public SSLSocketChannel2(SocketChannel socketChannel0, SSLEngine sSLEngine0, ExecutorService executorService0, SelectionKey selectionKey0) throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    public SelectableChannel configureBlocking(boolean z) throws IOException {
    }

    public boolean connect(SocketAddress socketAddress0) throws IOException {
        return this.socketChannel.connect(socketAddress0);
    }

    protected void consumeDelegatedTasks() {
        while(true) {
            Runnable runnable0 = this.sslEngine.getDelegatedTask();
            if(runnable0 == null) {
                return;
            }
            this.tasks.add(this.exec.submit(runnable0));
        }
    }

    private void consumeFutureUninterruptible(Future future0) {
    }

    protected void createBuffers(SSLSession sSLSession0) {
    }

    public boolean finishConnect() throws IOException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WrappedByteChannel
    public boolean isBlocking() {
    }

    public boolean isConnected() {
    }

    private boolean isHandShakeComplete() {
    }

    public boolean isInboundDone() {
        return this.sslEngine.isInboundDone();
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

    private void processHandshake() throws IOException {
    }

    @Override
    public int read(ByteBuffer byteBuffer0) throws IOException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WrappedByteChannel
    public int readMore(ByteBuffer byteBuffer0) throws SSLException {
    }

    private int readRemaining(ByteBuffer byteBuffer0) throws SSLException {
    }

    public Socket socket() {
    }

    private int transfereTo(ByteBuffer byteBuffer0, ByteBuffer byteBuffer1) {
    }

    private ByteBuffer unwrap() throws SSLException {
    }

    private ByteBuffer wrap(ByteBuffer byteBuffer0) throws SSLException {
    }

    @Override
    public int write(ByteBuffer byteBuffer0) throws IOException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WrappedByteChannel
    public void writeMore() throws IOException {
    }
}

