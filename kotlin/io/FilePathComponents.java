package kotlin.io;

import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class FilePathComponents {
    private final File root;
    private final List segments;

    public FilePathComponents(File file0, List list0) {
    }

    public final FilePathComponents Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, List list0) {
    }

    public static FilePathComponents Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilePathComponents filePathComponents0, File file0, List list0, int v, Object object0) {
    }

    public final File eq(int v, int v1) {
        if(v >= 0 && v <= v1 && v1 <= this.getSize()) {
            Iterable iterable0 = this.segments.subList(v, v1);
            String s = File.separator;
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "File.separator");
            return new File(CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, s, null, null, 0, null, null, 62, null));
        }
        throw new IllegalArgumentException();
    }

    public final String eqc() {
    }

    public final boolean eqd() {
        String s = this.root.getPath();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "root.path");
        return s.length() > 0;
    }

    public final List eqe() {
    }

    public final File eqf() {
    }

    public final List eqg() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public final File getRoot() {
        return this.root;
    }

    public final int getSize() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.root == null ? 0 : this.root.hashCode();
        List list0 = this.segments;
        if(list0 != null) {
            v = list0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        return "FilePathComponents(root=" + this.root + ", segments=" + this.segments + ")";
    }
}

