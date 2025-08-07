package dji.thirdparty.okhttp3.internal.io;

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

    class dji.thirdparty.okhttp3.internal.io.FileSystem.1 implements FileSystem {
        dji.thirdparty.okhttp3.internal.io.FileSystem.1() {
            super();
        }

        @Override  // dji.thirdparty.okhttp3.internal.io.FileSystem
        public Sink appendingSink(File file0) throws FileNotFoundException {
        }

        @Override  // dji.thirdparty.okhttp3.internal.io.FileSystem
        public void delete(File file0) throws IOException {
        }

        @Override  // dji.thirdparty.okhttp3.internal.io.FileSystem
        public void deleteContents(File file0) throws IOException {
            File[] arr_file = file0.listFiles();
            if(arr_file != null) {
                int v = 0;
                while(v < arr_file.length) {
                    File file1 = arr_file[v];
                    if(file1.isDirectory()) {
                        this.deleteContents(file1);
                    }
                    if(file1.delete()) {
                        ++v;
                        continue;
                    }
                    throw new IOException("failed to delete " + file1);
                }
                return;
            }
            throw new IOException("not a readable directory: " + file0);
        }

        @Override  // dji.thirdparty.okhttp3.internal.io.FileSystem
        public boolean exists(File file0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.io.FileSystem
        public void rename(File file0, File file1) throws IOException {
        }

        @Override  // dji.thirdparty.okhttp3.internal.io.FileSystem
        public Sink sink(File file0) throws FileNotFoundException {
        }

        @Override  // dji.thirdparty.okhttp3.internal.io.FileSystem
        public long size(File file0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.io.FileSystem
        public Source source(File file0) throws FileNotFoundException {
        }
    }

}

