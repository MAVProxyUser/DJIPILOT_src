package okhttp3.internal.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.Sink;
import okio.Source;

public interface FileSystem {
    public static final FileSystem SYSTEM;

    static {
    }

    Sink appendingSink(File arg1) throws FileNotFoundException;

    void delete(File arg1) throws IOException;

    void deleteContents(File arg1) throws IOException;

    boolean exists(File arg1);

    void rename(File arg1, File arg2) throws IOException;

    Sink sink(File arg1) throws FileNotFoundException;

    long size(File arg1);

    Source source(File arg1) throws FileNotFoundException;

    class okhttp3.internal.io.FileSystem.1 implements FileSystem {
        @Override  // okhttp3.internal.io.FileSystem
        public Sink appendingSink(File file0) throws FileNotFoundException {
        }

        @Override  // okhttp3.internal.io.FileSystem
        public void delete(File file0) throws IOException {
        }

        @Override  // okhttp3.internal.io.FileSystem
        public void deleteContents(File file0) throws IOException {
        }

        @Override  // okhttp3.internal.io.FileSystem
        public boolean exists(File file0) {
        }

        @Override  // okhttp3.internal.io.FileSystem
        public void rename(File file0, File file1) throws IOException {
        }

        @Override  // okhttp3.internal.io.FileSystem
        public Sink sink(File file0) throws FileNotFoundException {
        }

        @Override  // okhttp3.internal.io.FileSystem
        public long size(File file0) {
        }

        @Override  // okhttp3.internal.io.FileSystem
        public Source source(File file0) throws FileNotFoundException {
        }
    }

}

