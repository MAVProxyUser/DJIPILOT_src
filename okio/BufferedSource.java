package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

public interface BufferedSource extends ReadableByteChannel, Source {
    Buffer buffer();

    boolean exhausted() throws IOException;

    Buffer getBuffer();

    long indexOf(byte arg1) throws IOException;

    long indexOf(byte arg1, long arg2) throws IOException;

    long indexOf(byte arg1, long arg2, long arg3) throws IOException;

    long indexOf(ByteString arg1) throws IOException;

    long indexOf(ByteString arg1, long arg2) throws IOException;

    long indexOfElement(ByteString arg1) throws IOException;

    long indexOfElement(ByteString arg1, long arg2) throws IOException;

    InputStream inputStream();

    BufferedSource peek();

    boolean rangeEquals(long arg1, ByteString arg2) throws IOException;

    boolean rangeEquals(long arg1, ByteString arg2, int arg3, int arg4) throws IOException;

    int read(byte[] arg1) throws IOException;

    int read(byte[] arg1, int arg2, int arg3) throws IOException;

    long readAll(Sink arg1) throws IOException;

    byte readByte() throws IOException;

    byte[] readByteArray() throws IOException;

    byte[] readByteArray(long arg1) throws IOException;

    ByteString readByteString() throws IOException;

    ByteString readByteString(long arg1) throws IOException;

    long readDecimalLong() throws IOException;

    void readFully(Buffer arg1, long arg2) throws IOException;

    void readFully(byte[] arg1) throws IOException;

    long readHexadecimalUnsignedLong() throws IOException;

    int readInt() throws IOException;

    int readIntLe() throws IOException;

    long readLong() throws IOException;

    long readLongLe() throws IOException;

    short readShort() throws IOException;

    short readShortLe() throws IOException;

    String readString(long arg1, Charset arg2) throws IOException;

    String readString(Charset arg1) throws IOException;

    String readUtf8() throws IOException;

    String readUtf8(long arg1) throws IOException;

    int readUtf8CodePoint() throws IOException;

    String readUtf8Line() throws IOException;

    String readUtf8LineStrict() throws IOException;

    String readUtf8LineStrict(long arg1) throws IOException;

    boolean request(long arg1) throws IOException;

    void require(long arg1) throws IOException;

    int select(Options arg1) throws IOException;

    void skip(long arg1) throws IOException;
}

