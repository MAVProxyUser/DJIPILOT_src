package kotlin.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

class FilesKt__FileReadWriteKt extends FilesKt__FilePathComponentsKt {
    private static final FileOutputStream Illll(File file0) {
    }

    private static final FileInputStream Illlll(File file0) {
    }

    public static final byte[] Illllllllllllllllllllllllllll(File file0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file0, "$this$readLines");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charset0, "charset");
        ArrayList arrayList0 = new ArrayList();
        FilesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, charset0, new FilesKt__FileReadWriteKt.readLines.1(arrayList0));
        return arrayList0;
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, int v, Object object0) {
        if((v & 1) != 0) {
            charset0 = Charsets.UTF_8;
        }
        return FilesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, charset0);
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, int v, Object object0) {
    }

    private static final PrintWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0) {
        Writer writer0 = new OutputStreamWriter(new FileOutputStream(file0), charset0);
        return (writer0 instanceof BufferedWriter) ? new PrintWriter(((BufferedWriter)writer0)) : new PrintWriter(new BufferedWriter(writer0, 0x2000));
    }

    static PrintWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, byte[] arr_b) {
    }

    private static final BufferedWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, int v) {
    }

    static BufferedWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, int v, int v1, Object object0) {
    }

    private static final OutputStreamWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0) {
    }

    static OutputStreamWriter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, int v, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, Function1 function10) {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, Function1 function10, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s, Charset charset0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s, Charset charset0, int v, Object object0) {
        if((v & 2) != 0) {
            charset0 = Charsets.UTF_8;
        }
        FilesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, s, charset0);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, byte[] arr_b) {
    }

    private static final BufferedReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, int v) {
    }

    static BufferedReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charset0 = Charsets.UTF_8;
        }
        if((v1 & 2) != 0) {
            v = 0x2000;
        }
        Reader reader0 = new InputStreamReader(new FileInputStream(file0), charset0);
        return (reader0 instanceof BufferedReader) ? ((BufferedReader)reader0) : new BufferedReader(reader0, v);
    }

    private static final InputStreamReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0) {
    }

    static InputStreamReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v, Function2 function20) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s, Charset charset0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s, Charset charset0, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, Function1 function10) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Charset charset0, Function1 function10, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Function2 function20) {
    }
}

