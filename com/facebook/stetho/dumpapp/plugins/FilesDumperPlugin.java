package com.facebook.stetho.dumpapp.plugins;

import android.content.Context;
import com.facebook.stetho.dumpapp.DumpException;
import com.facebook.stetho.dumpapp.DumpUsageException;
import com.facebook.stetho.dumpapp.DumperContext;
import com.facebook.stetho.dumpapp.DumperPlugin;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.zip.ZipOutputStream;

public class FilesDumperPlugin implements DumperPlugin {
    private static final String NAME;
    private final Context mContext;

    public FilesDumperPlugin(Context context0) {
    }

    private void addFiles(ZipOutputStream zipOutputStream0, byte[] arr_b, File[] arr_file) throws IOException {
    }

    private static void copy(InputStream inputStream0, OutputStream outputStream0, byte[] arr_b) throws IOException {
        while(true) {
            int v = inputStream0.read(arr_b);
            if(v < 0) {
                return;
            }
            outputStream0.write(arr_b, 0, v);
        }
    }

    private void doDownload(PrintStream printStream0, Iterator iterator0) throws DumpUsageException {
    }

    private void doLs(PrintStream printStream0) throws DumpUsageException {
    }

    private void doTree(PrintStream printStream0) throws DumpUsageException {
    }

    private void doUsage(PrintStream printStream0) {
    }

    @Override  // com.facebook.stetho.dumpapp.DumperPlugin
    public void dump(DumperContext dumperContext0) throws DumpException {
    }

    private static File getBaseDir(Context context0) {
        return context0.getFilesDir().getParentFile();
    }

    @Override  // com.facebook.stetho.dumpapp.DumperPlugin
    public String getName() {
    }

    private static void printDirectoryText(File file0, String s, PrintStream printStream0) {
    }

    private static void printDirectoryVisual(File file0, int v, PrintStream printStream0) {
    }

    private static void printHeaderVisual(int v, PrintStream printStream0) {
        for(int v1 = 0; v1 < v; ++v1) {
            printStream0.print("|   ");
        }
    }

    private static String relativizePath(File file0, File file1) {
        String s = file0.getAbsolutePath();
        String s1 = file1.getAbsolutePath();
        return s1.startsWith(s) ? s1.substring(s.length() + 1) : s1;
    }

    private static File resolvePossibleAppStoragePath(Context context0, String s) {
    }

    private static File resolvePossibleSdcardPath(String s) {
    }
}

