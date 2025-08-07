package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FileAlreadyExistsException extends FileSystemException {
    public FileAlreadyExistsException(File file0, File file1, String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file0, "file");
        super(file0, file1, s);
    }

    public FileAlreadyExistsException(File file0, File file1, String s, int v, DefaultConstructorMarker defaultConstructorMarker0) {
    }
}

