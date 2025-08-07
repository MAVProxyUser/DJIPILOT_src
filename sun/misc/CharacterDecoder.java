package sun.misc;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.nio.ByteBuffer;

public abstract class CharacterDecoder {
    public byte[] EF(String s) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new ByteArrayInputStream(new byte[s.length()]), byteArrayOutputStream0);
        return byteArrayOutputStream0.toByteArray();
    }

    public ByteBuffer EG(String s) throws IOException {
        return ByteBuffer.wrap(this.EF(s));
    }

    public ByteBuffer Kkkkkkkkkkkkkkkkkkkkkk(InputStream inputStream0) throws IOException {
    }

    public byte[] Kkkkkkkkkkkkkkkkkkkkkkk(InputStream inputStream0) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, byteArrayOutputStream0);
        return byteArrayOutputStream0.toByteArray();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PushbackInputStream pushbackInputStream0, OutputStream outputStream0) throws IOException {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PushbackInputStream pushbackInputStream0, OutputStream outputStream0) throws IOException {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PushbackInputStream pushbackInputStream0, OutputStream outputStream0) throws IOException {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PushbackInputStream pushbackInputStream0, OutputStream outputStream0) throws IOException {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PushbackInputStream pushbackInputStream0, OutputStream outputStream0, int v) throws IOException {
    }

    protected abstract int ewJ();

    protected abstract int ewK();

    protected int readFully(InputStream inputStream0, byte[] arr_b, int v, int v1) throws IOException {
    }
}

