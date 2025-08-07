package kotlin.io;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.ByteIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

public final class ByteStreamsKt {
    private static final ByteArrayInputStream Illllllllllllllllllllll(byte[] arr_b, int v, int v1) {
        return new ByteArrayInputStream(arr_b, v, v1);
    }

    public static final byte[] Kkkkkkkkkkkkkkkkkkkkkkkk(InputStream inputStream0) {
    }

    private static final BufferedInputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, int v) {
    }

    public static final ByteIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedInputStream bufferedInputStream0) {
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0, int v) {
    }

    private static final BufferedReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, Charset charset0) {
    }

    static BufferedReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, Charset charset0, int v, Object object0) {
    }

    private static final BufferedWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0, Charset charset0) {
        Writer writer0 = new OutputStreamWriter(outputStream0, charset0);
        return (writer0 instanceof BufferedWriter) ? ((BufferedWriter)writer0) : new BufferedWriter(writer0, 0x2000);
    }

    static BufferedWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0, Charset charset0, int v, Object object0) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, int v, int v1, Object object0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0, int v, int v1, Object object0) {
    }

    static BufferedInputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0x2000;
        }
        return (inputStream0 instanceof BufferedInputStream) ? ((BufferedInputStream)inputStream0) : new BufferedInputStream(inputStream0, v);
    }

    private static final BufferedOutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0, int v) {
    }

    static BufferedOutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0, int v, int v1, Object object0) {
    }

    private static final ByteArrayInputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Charset charset0) {
        if(s != null) {
            byte[] arr_b = s.getBytes(charset0);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_b, "(this as java.lang.String).getBytes(charset)");
            return new ByteArrayInputStream(arr_b);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    static ByteArrayInputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Charset charset0, int v, Object object0) {
    }

    private static final InputStreamReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, Charset charset0) {
    }

    static InputStreamReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, Charset charset0, int v, Object object0) {
    }

    private static final OutputStreamWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0, Charset charset0) {
    }

    static OutputStreamWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0, Charset charset0, int v, Object object0) {
        if((v & 1) != 0) {
            charset0 = Charsets.UTF_8;
        }
        return new OutputStreamWriter(outputStream0, charset0);
    }

    private static final ByteArrayInputStream ax(byte[] arr_b) {
        return new ByteArrayInputStream(arr_b);
    }

    @Deprecated(message = "Use readBytes() overload without estimatedSize parameter", replaceWith = @ReplaceWith(expression = "readBytes()", imports = {}))
    public static final byte[] readBytes(InputStream inputStream0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(inputStream0, "$this$readBytes");
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(Math.max(v, inputStream0.available()));
        ByteStreamsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, byteArrayOutputStream0, 0, 2, null);
        byte[] arr_b = byteArrayOutputStream0.toByteArray();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_b, "buffer.toByteArray()");
        return arr_b;
    }
}

