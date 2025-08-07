package okio;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public class ByteString implements Serializable, Comparable {
    public static final ByteString EMPTY;
    static final char[] HEX_DIGITS;
    final byte[] data;
    transient int hashCode;
    private static final long serialVersionUID;
    transient String utf8;

    static {
    }

    ByteString(byte[] arr_b) {
        this.data = arr_b;
    }

    public ByteBuffer asByteBuffer() {
    }

    public String base64() {
    }

    public String base64Url() {
        return Base64.encodeUrl(this.data);
    }

    static int codePointIndexToCharIndex(String s, int v) {
        int v1 = s.length();
        int v3 = 0;
        for(int v2 = 0; v2 < v1; v2 += Character.charCount(v4)) {
            if(v3 == v) {
                return v2;
            }
            int v4 = s.codePointAt(v2);
            if(Character.isISOControl(v4)) {
                switch(v4) {
                    case 10: 
                    case 13: {
                        break;
                    }
                    default: {
                        return -1;
                    }
                }
            }
            if(v4 == 0xFFFD) {
                return -1;
            }
            ++v3;
        }
        return s.length();
    }

    @Override
    public int compareTo(Object object0) {
    }

    public int compareTo(ByteString byteString0) {
    }

    public static ByteString decodeBase64(String s) {
    }

    public static ByteString decodeHex(String s) {
        if(s != null) {
            if(s.length() % 2 == 0) {
                byte[] arr_b = new byte[s.length() / 2];
                for(int v = 0; v < arr_b.length; ++v) {
                    arr_b[v] = (byte)((ByteString.decodeHexDigit(s.charAt(v * 2)) << 4) + ByteString.decodeHexDigit(s.charAt(v * 2 + 1)));
                }
                return ByteString.of(arr_b);
            }
            throw new IllegalArgumentException("Unexpected hex string: " + s);
        }
        throw new IllegalArgumentException("hex == null");
    }

    private static int decodeHexDigit(char c) {
    }

    private ByteString digest(String s) {
    }

    public static ByteString encodeString(String s, Charset charset0) {
    }

    public static ByteString encodeUtf8(String s) {
    }

    public final boolean endsWith(ByteString byteString0) {
    }

    public final boolean endsWith(byte[] arr_b) {
        return this.rangeEquals(this.size() - arr_b.length, arr_b, 0, arr_b.length);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public byte getByte(int v) {
    }

    @Override
    public int hashCode() {
    }

    public String hex() {
    }

    private ByteString hmac(String s, ByteString byteString0) {
    }

    public ByteString hmacSha1(ByteString byteString0) {
    }

    public ByteString hmacSha256(ByteString byteString0) {
        return this.hmac("HmacSHA256", byteString0);
    }

    public ByteString hmacSha512(ByteString byteString0) {
    }

    public final int indexOf(ByteString byteString0) {
    }

    public final int indexOf(ByteString byteString0, int v) {
    }

    public final int indexOf(byte[] arr_b) {
    }

    public int indexOf(byte[] arr_b, int v) {
        int v1 = Math.max(v, 0);
        int v2 = this.data.length - arr_b.length;
        while(v1 <= v2) {
            if(Util.arrayRangeEquals(this.data, v1, arr_b, 0, arr_b.length)) {
                return v1;
            }
            ++v1;
        }
        return -1;
    }

    byte[] internalArray() {
    }

    public final int lastIndexOf(ByteString byteString0) {
    }

    public final int lastIndexOf(ByteString byteString0, int v) {
    }

    public final int lastIndexOf(byte[] arr_b) {
    }

    public int lastIndexOf(byte[] arr_b, int v) {
        for(int v1 = Math.min(v, this.data.length - arr_b.length); v1 >= 0; --v1) {
            if(Util.arrayRangeEquals(this.data, v1, arr_b, 0, arr_b.length)) {
                return v1;
            }
        }
        return -1;
    }

    public ByteString md5() {
    }

    public static ByteString of(ByteBuffer byteBuffer0) {
        if(byteBuffer0 != null) {
            byte[] arr_b = new byte[byteBuffer0.remaining()];
            byteBuffer0.get(arr_b);
            return new ByteString(arr_b);
        }
        throw new IllegalArgumentException("data == null");
    }

    public static ByteString of(byte[] arr_b) {
    }

    public static ByteString of(byte[] arr_b, int v, int v1) {
    }

    public boolean rangeEquals(int v, ByteString byteString0, int v1, int v2) {
        return byteString0.rangeEquals(v1, this.data, v, v2);
    }

    public boolean rangeEquals(int v, byte[] arr_b, int v1, int v2) {
    }

    public static ByteString read(InputStream inputStream0, int v) throws IOException {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException {
        ByteString byteString0 = ByteString.read(objectInputStream0, objectInputStream0.readInt());
        try {
            Field field0 = ByteString.class.getDeclaredField("data");
            field0.setAccessible(true);
            field0.set(this, byteString0.data);
            return;
        }
        catch(NoSuchFieldException unused_ex) {
            throw new AssertionError();
        }
        catch(IllegalAccessException unused_ex) {
            throw new AssertionError();
        }
    }

    public ByteString sha1() {
    }

    public ByteString sha256() {
        return this.digest("SHA-256");
    }

    public ByteString sha512() {
    }

    public int size() {
    }

    public final boolean startsWith(ByteString byteString0) {
    }

    public final boolean startsWith(byte[] arr_b) {
    }

    public String string(Charset charset0) {
        if(charset0 != null) {
            return new String(this.data, charset0);
        }
        throw new IllegalArgumentException("charset == null");
    }

    public ByteString substring(int v) {
    }

    public ByteString substring(int v, int v1) {
    }

    public ByteString toAsciiLowercase() {
        for(int v = 0; true; ++v) {
            byte[] arr_b = this.data;
            if(v >= arr_b.length) {
                return this;
            }
            int v1 = arr_b[v];
            if(v1 >= 65 && v1 <= 90) {
                byte[] arr_b1 = (byte[])arr_b.clone();
                int v2 = v + 1;
                arr_b1[v] = (byte)(v1 + 0x20);
                while(v2 < arr_b1.length) {
                    int v3 = arr_b1[v2];
                    if(v3 >= 65 && v3 <= 90) {
                        arr_b1[v2] = (byte)(v3 + 0x20);
                    }
                    ++v2;
                }
                return new ByteString(arr_b1);
            }
        }
        return this;
    }

    public ByteString toAsciiUppercase() {
    }

    public byte[] toByteArray() {
    }

    @Override
    public String toString() {
    }

    public String utf8() {
    }

    public void write(OutputStream outputStream0) throws IOException {
    }

    void write(Buffer buffer0) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

