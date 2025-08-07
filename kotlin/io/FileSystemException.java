package kotlin.io;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

public class FileSystemException extends IOException {
    private final File file;
    private final File other;
    private final String reason;

    public FileSystemException(File file0, File file1, String s) {
    }

    public FileSystemException(File file0, File file1, String s, int v, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    public final File getFile() {
        return this.file;
    }

    public final File getOther() {
    }

    public final String getReason() {
    }
}

