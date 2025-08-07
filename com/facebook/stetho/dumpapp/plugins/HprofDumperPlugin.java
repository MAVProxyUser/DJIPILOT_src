package com.facebook.stetho.dumpapp.plugins;

import android.content.Context;
import android.os.Debug;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.dumpapp.DumpException;
import com.facebook.stetho.dumpapp.DumpUsageException;
import com.facebook.stetho.dumpapp.DumperContext;
import com.facebook.stetho.dumpapp.DumperPlugin;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;

public class HprofDumperPlugin implements DumperPlugin {
    private static final String NAME;
    private final Context mContext;

    public HprofDumperPlugin(Context context0) {
        this.mContext = context0;
    }

    @Override  // com.facebook.stetho.dumpapp.DumperPlugin
    public void dump(DumperContext dumperContext0) throws DumpException {
    }

    @Override  // com.facebook.stetho.dumpapp.DumperPlugin
    public String getName() {
    }

    private void handlePipeOutput(OutputStream outputStream0) throws DumpException {
        FileInputStream fileInputStream0;
        File file0 = this.mContext.getFileStreamPath("hprof-dump.hprof");
        try {
            this.writeHprof(file0);
            try {
                fileInputStream0 = new FileInputStream(file0);
            }
            catch(IOException unused_ex) {
                throw new DumpException("Failure copying " + file0 + " to dumper output");
            }
        }
        catch(Throwable throwable0) {
            goto label_12;
        }
        try {
            Util.copy(fileInputStream0, outputStream0, new byte[0x800]);
            goto label_8;
        }
        catch(Throwable throwable1) {
        }
        try {
            try {
                fileInputStream0.close();
                throw throwable1;
            label_8:
                fileInputStream0.close();
                goto label_15;
            }
            catch(IOException unused_ex) {
            }
            throw new DumpException("Failure copying " + file0 + " to dumper output");
        }
        catch(Throwable throwable0) {
        }
    label_12:
        if(file0.exists()) {
            file0.delete();
        }
        throw throwable0;
    label_15:
        if(file0.exists()) {
            file0.delete();
        }
    }

    private static void truncateAndDeleteFile(File file0) throws IOException {
        new FileOutputStream(file0).close();
        if(file0.delete()) {
            return;
        }
        throw new IOException("Failed to delete " + file0);
    }

    private void usage(PrintStream printStream0) throws DumpUsageException {
    }

    private void writeHprof(File file0) throws DumpException {
        try {
            HprofDumperPlugin.truncateAndDeleteFile(file0);
            Debug.dumpHprofData(file0.getAbsolutePath());
            return;
        }
        catch(IOException iOException0) {
            throw new DumpException("Failure writing to " + file0 + ": " + iOException0.getMessage());
        }
    }
}

