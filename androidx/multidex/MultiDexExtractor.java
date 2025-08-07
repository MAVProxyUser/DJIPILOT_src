package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.os.Build.VERSION;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

final class MultiDexExtractor implements Closeable {
    static class ExtractedDex extends File {
        public long crc;

        public ExtractedDex(File file0, String s) {
            super(file0, s);
            this.crc = -1L;
        }
    }

    private static final int BUFFER_SIZE;
    private static final String PREFS_FILE;
    private static final String TAG;
    private static final String avS;
    static final String avT;
    private static final String avU;
    static final String avV;
    private static final int avW;
    private static final String avX;
    private static final String avY;
    private static final String avZ;
    private static final String awa;
    private static final String awb;
    private static final long awc;
    private static final String awd;
    private final File awe;
    private final long awf;
    private final File awg;
    private final RandomAccessFile awh;
    private final FileChannel awi;
    private final FileLock awj;

    MultiDexExtractor(File file0, File file1) throws IOException {
    }

    private static SharedPreferences Kkkkkk(Context context0) {
        return Build.VERSION.SDK_INT >= 11 ? context0.getSharedPreferences("multidex.version", 4) : context0.getSharedPreferences("multidex.version", 0);
    }

    private static long Wwwwwwwwwwwwwwwwwwwwwwwww(File file0) throws IOException {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) throws IOException {
    }

    private static long Wwwwwwwwwwwwwwwwwwwwwwwwww(File file0) {
        long v = file0.lastModified();
        return v == -1L ? -2L : v;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, long v, long v1, List list0) {
        SharedPreferences.Editor sharedPreferences$Editor0 = MultiDexExtractor.Kkkkkk(context0).edit();
        sharedPreferences$Editor0.putLong(s + "timestamp", v);
        sharedPreferences$Editor0.putLong(s + "crc", v1);
        sharedPreferences$Editor0.putInt(s + "dex.number", list0.size() + 1);
        int v2 = 2;
        for(Object object0: list0) {
            sharedPreferences$Editor0.putLong(s + "dex.crc." + v2, ((ExtractedDex)object0).crc);
            sharedPreferences$Editor0.putLong(s + "dex.time." + v2, ((ExtractedDex)object0).lastModified());
            ++v2;
        }
        sharedPreferences$Editor0.commit();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZipFile zipFile0, ZipEntry zipEntry0, File file0, String s) throws IOException, FileNotFoundException {
        ZipOutputStream zipOutputStream0;
        InputStream inputStream0 = zipFile0.getInputStream(zipEntry0);
        File file1 = File.createTempFile(("tmp-" + s), ".zip", file0.getParentFile());
        Log.i("MultiDex", "Extracting " + file1.getPath());
        try {
            zipOutputStream0 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file1)));
        }
        catch(Throwable throwable0) {
            MultiDexExtractor.closeQuietly(inputStream0);
            file1.delete();
            throw throwable0;
        }
        try {
            ZipEntry zipEntry1 = new ZipEntry("classes.dex");
            zipEntry1.setTime(zipEntry0.getTime());
            zipOutputStream0.putNextEntry(zipEntry1);
            byte[] arr_b = new byte[0x4000];
            for(int v = inputStream0.read(arr_b); v != -1; v = inputStream0.read(arr_b)) {
                zipOutputStream0.write(arr_b, 0, v);
            }
            zipOutputStream0.closeEntry();
            goto label_18;
        }
        catch(Throwable throwable1) {
        }
        try {
            zipOutputStream0.close();
            throw throwable1;
        label_18:
            zipOutputStream0.close();
            if(!file1.setReadOnly()) {
                throw new IOException("Failed to mark readonly \"" + file1.getAbsolutePath() + "\" (tmp of \"" + file0.getAbsolutePath() + "\")");
            }
            Log.i("MultiDex", "Renaming to " + file0.getPath());
            boolean z = file1.renameTo(file0);
        }
        catch(Throwable throwable0) {
            MultiDexExtractor.closeQuietly(inputStream0);
            file1.delete();
            throw throwable0;
        }
        if(z) {
            MultiDexExtractor.closeQuietly(inputStream0);
            file1.delete();
            return;
        }
        try {
            throw new IOException("Failed to rename \"" + file1.getAbsolutePath() + "\" to \"" + file0.getAbsolutePath() + "\"");
        }
        catch(Throwable throwable0) {
        }
        MultiDexExtractor.closeQuietly(inputStream0);
        file1.delete();
        throw throwable0;
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, long v, String s) {
        SharedPreferences sharedPreferences0 = MultiDexExtractor.Kkkkkk(context0);
        long v1 = MultiDexExtractor.Wwwwwwwwwwwwwwwwwwwwwwwwww(file0);
        return sharedPreferences0.getLong(s + "timestamp", -1L) != v1 || sharedPreferences0.getLong(s + "crc", -1L) != v;
    }

    List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, boolean z) throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    private static void closeQuietly(Closeable closeable0) {
    }

    private List lv() throws IOException {
    }

    private void lw() {

        class androidx.multidex.MultiDexExtractor.1 implements FileFilter {
            final MultiDexExtractor awk;

            androidx.multidex.MultiDexExtractor.1(MultiDexExtractor multiDexExtractor0) {
            }

            @Override
            public boolean accept(File file0) {
            }
        }

    }
}

