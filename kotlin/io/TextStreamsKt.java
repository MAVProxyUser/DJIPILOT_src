package kotlin.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;

public final class TextStreamsKt {
    private static final StringReader Di(String s) {
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URL uRL0) {
        byte[] arr_b;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(uRL0, "$this$readBytes");
        Closeable closeable0 = uRL0.openStream();
        try {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(((InputStream)closeable0), "it");
            arr_b = ByteStreamsKt.Kkkkkkkkkkkkkkkkkkkkkkkk(((InputStream)closeable0));
        }
        catch(Throwable throwable0) {
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                CloseableKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(closeable0, throwable0);
                throw throwable1;
            }
        }
        CloseableKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(closeable0, ((Throwable)0));
        return arr_b;
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reader reader0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reader reader0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(reader0, "$this$readLines");
        ArrayList arrayList0 = new ArrayList();
        TextStreamsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(reader0, new TextStreamsKt.readLines.1(arrayList0));
        return arrayList0;
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reader reader0, Function1 function10) {
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reader reader0, Writer writer0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(reader0, "$this$copyTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(writer0, "out");
        char[] arr_c = new char[v];
        int v1 = reader0.read(arr_c);
        long v2 = 0L;
        while(v1 >= 0) {
            writer0.write(arr_c, 0, v1);
            v2 += (long)v1;
            v1 = reader0.read(arr_c);
        }
        return v2;
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reader reader0, Writer writer0, int v, int v1, Object object0) {
    }

    private static final BufferedReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reader reader0, int v) {
    }

    static BufferedReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reader reader0, int v, int v1, Object object0) {
    }

    private static final BufferedWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Writer writer0, int v) {
        return (writer0 instanceof BufferedWriter) ? ((BufferedWriter)writer0) : new BufferedWriter(writer0, v);
    }

    static BufferedWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Writer writer0, int v, int v1, Object object0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URL uRL0, Charset charset0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URL uRL0, Charset charset0, int v, Object object0) {
        if((v & 1) != 0) {
            charset0 = Charsets.UTF_8;
        }
        return new String(TextStreamsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uRL0), charset0);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedReader bufferedReader0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(bufferedReader0, "$this$lineSequence");
        return SequencesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(new LinesSequence(bufferedReader0));
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reader reader0, Function1 function10) {
    }
}

