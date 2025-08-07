package dji.midware.ar.min3d.parser;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class LittleEndianDataInputStream extends InputStream implements DataInput {
    private InputStream in;
    private DataInputStream jZm;
    private byte[] jZn;

    public LittleEndianDataInputStream(InputStream inputStream0) {
        this.in = inputStream0;
        this.jZm = new DataInputStream(inputStream0);
        this.jZn = new byte[8];
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public final void close() throws IOException {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public final int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public final boolean readBoolean() throws IOException {
    }

    @Override
    public final byte readByte() throws IOException {
        return this.jZm.readByte();
    }

    @Override
    public final char readChar() throws IOException {
        this.jZm.readFully(this.jZn, 0, 2);
        return (char)(this.jZn[0] & 0xFF | (this.jZn[1] & 0xFF) << 8);
    }

    @Override
    public final double readDouble() throws IOException {
    }

    @Override
    public final float readFloat() throws IOException {
    }

    @Override
    public final void readFully(byte[] arr_b) throws IOException {
    }

    @Override
    public final void readFully(byte[] arr_b, int v, int v1) throws IOException {
        this.jZm.readFully(arr_b, v, v1);
    }

    @Override
    public final int readInt() throws IOException {
        this.jZm.readFully(this.jZn, 0, 4);
        return this.jZn[0] & 0xFF | (this.jZn[3] << 24 | (this.jZn[2] & 0xFF) << 16 | (this.jZn[1] & 0xFF) << 8);
    }

    @Override
    public final String readLine() throws IOException {
    }

    @Override
    public final long readLong() throws IOException {
    }

    @Override
    public final short readShort() throws IOException {
    }

    public String readString(int v) throws IOException {
    }

    @Override
    public final String readUTF() throws IOException {
    }

    @Override
    public final int readUnsignedByte() throws IOException {
    }

    @Override
    public final int readUnsignedShort() throws IOException {
    }

    @Override
    public final int skipBytes(int v) throws IOException {
    }
}

