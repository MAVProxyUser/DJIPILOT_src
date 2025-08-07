package kotlin.io;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

class FilesKt__UtilsKt extends FilesKt__FileTreeWalkKt {
    public static final File IIlllllll(File file0) {
    }

    public static final boolean IIllllllll(File file0) {
    }

    public static final String IIlllllllll(File file0) {
    }

    public static final String Il(File file0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file0, "$this$invariantSeparatorsPath");
        if(File.separatorChar != 0x2F) {
            String s = file0.getPath();
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "path");
            return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, File.separatorChar, '/', false, 4, null);
        }
        String s1 = file0.getPath();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "path");
        return s1;
    }

    public static final String Illlllllllllllllllllllllll(File file0) {
    }

    public static final File Wwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static final File Wwwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static final File Wwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static final File Wwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file0, "$this$relativeToOrNull");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file1, "base");
        String s = FilesKt__UtilsKt.Wwwwwwwwwwwwwwwwwwwwww(file0, file1);
        return s == null ? null : new File(s);
    }

    public static final File Wwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
    }

    public static final File Wwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file0, "$this$endsWith");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "other");
        return FilesKt.Wwwwwwwwwwwwwwwwwwww(file0, new File(s));
    }

    public static final File Wwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) {
    }

    public static final File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, File file0) {
    }

    public static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, File file0, int v, Object object0) {
    }

    public static final File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1, boolean z, int v) {
    }

    public static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1, boolean z, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if((v1 & 4) != 0) {
            v = 0x2000;
        }
        return FilesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, file1, z, v);
    }

    public static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, File file0, int v, Object object0) {
        if((v & 1) != 0) {
            s = "tmp";
        }
        if((v & 2) != 0) {
            s1 = (String)0;
        }
        if((v & 4) != 0) {
            file0 = (File)0;
        }
        return FilesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, file0);
    }

    private static final FilePathComponents Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilePathComponents filePathComponents0) {
        return new FilePathComponents(filePathComponents0.getRoot(), FilesKt__UtilsKt.hd(filePathComponents0.eqe()));
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1, boolean z, Function2 function20) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1, boolean z, Function2 function20, int v, Object object0) {
    }

    public static final File createTempFile(String s, String s1, File file0) {
    }

    private static final List hd(List list0) {
        List list1 = new ArrayList(list0.size());
        for(Object object0: list0) {
            File file0 = (File)object0;
            String s = file0.getName();
            if(s != null) {
                switch(s.hashCode()) {
                    case 46: {
                        goto label_9;
                    }
                    case 0x5C0: {
                        goto label_11;
                    }
                }
                goto label_17;
            label_9:
                if(s.equals(".")) {
                    continue;
                }
                goto label_17;
            label_11:
                if(s.equals("..")) {
                    if(!list1.isEmpty() && (Intrinsics.areEqual(((File)CollectionsKt.gW(list1)).getName(), "..") ^ 1) != 0) {
                        list1.remove(list1.size() - 1);
                        continue;
                    }
                    list1.add(file0);
                    continue;
                }
            }
        label_17:
            list1.add(file0);
        }
        return list1;
    }
}

