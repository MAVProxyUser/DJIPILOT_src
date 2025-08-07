package com.google.firebase.crashlytics.internal.proto;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;

public class ClsFileOutputStream extends FileOutputStream {
    public static final String IN_PROGRESS_SESSION_FILE_EXTENSION;
    public static final String SESSION_FILE_EXTENSION;
    public static final FilenameFilter TEMP_FILENAME_FILTER;
    private boolean closed;
    private File complete;
    private File inProgress;
    private final String root;

    static {
        ClsFileOutputStream.TEMP_FILENAME_FILTER = new FilenameFilter() {
            @Override
            public boolean accept(File file0, String s) {
            }
        };
    }

    public ClsFileOutputStream(File file0, String s) throws FileNotFoundException {
    }

    public ClsFileOutputStream(String s, String s1) throws FileNotFoundException {
    }

    @Override
    public void close() throws IOException {
    }

    public void closeInProgressStream() throws IOException {
    }

    public File getCompleteFile() {
        return this.complete;
    }

    public File getInProgressFile() {
    }
}

