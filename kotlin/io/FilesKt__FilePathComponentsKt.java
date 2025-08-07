package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

class FilesKt__FilePathComponentsKt {
    private static final int Dh(String s) {
    }

    public static final FilePathComponents Illllll(File file0) {
    }

    public static final boolean Illlllll(File file0) {
    }

    public static final File Illllllll(File file0) {
    }

    public static final String Illlllllll(File file0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file0, "$this$rootName");
        String s = file0.getPath();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "path");
        String s1 = file0.getPath();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "path");
        int v = FilesKt__FilePathComponentsKt.Dh(s1);
        if(s != null) {
            String s2 = s.substring(0, v);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return s2;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public static final File Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v, int v1) {
    }
}

