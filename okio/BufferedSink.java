package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

public interface BufferedSink extends WritableByteChannel, Sink {
    Buffer buffer();

    BufferedSink emit() throws IOException;

    BufferedSink emitCompleteSegments() throws IOException;

    @Override  // okio.Sink
    void flush() throws IOException;

    OutputStream outputStream();

    BufferedSink write(ByteString arg1) throws IOException;

    BufferedSink write(Source arg1, long arg2) throws IOException;

    BufferedSink write(byte[] arg1) throws IOException;

    BufferedSink write(byte[] arg1, int arg2, int arg3) throws IOException;

    long writeAll(Source arg1) throws IOException;

    BufferedSink writeByte(int arg1) throws IOException;

    BufferedSink writeDecimalLong(long arg1) throws IOException;

    BufferedSink writeHexadecimalUnsignedLong(long arg1) throws IOException;

    BufferedSink writeInt(int arg1) throws IOException;

    BufferedSink writeIntLe(int arg1) throws IOException;

    BufferedSink writeLong(long arg1) throws IOException;

    BufferedSink writeLongLe(long arg1) throws IOException;

    BufferedSink writeShort(int arg1) throws IOException;

    BufferedSink writeShortLe(int arg1) throws IOException;

    BufferedSink writeString(String arg1, int arg2, int arg3, Charset arg4) throws IOException;

    BufferedSink writeString(String arg1, Charset arg2) throws IOException;

    BufferedSink writeUtf8(String arg1) throws IOException;

    BufferedSink writeUtf8(String arg1, int arg2, int arg3) throws IOException;

    BufferedSink writeUtf8CodePoint(int arg1) throws IOException;
}

