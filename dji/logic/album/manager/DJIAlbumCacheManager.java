package dji.logic.album.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.util.LruCache;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class DJIAlbumCacheManager {
    private String cachePath;
    private BitmapFactory.Options hYx;
    private RandomAccessFile iUf;
    private static DJIAlbumCacheManager jPj;
    private LruCache jPk;
    private String jPl;

    public DJIAlbumCacheManager(Context context0) {

        class dji.logic.album.manager.DJIAlbumCacheManager.1 extends LruCache {
            final DJIAlbumCacheManager jPm;

            dji.logic.album.manager.DJIAlbumCacheManager.1(DJIAlbumCacheManager dJIAlbumCacheManager0, int v) {
            }

            @Override  // android.util.LruCache
            protected int sizeOf(Object object0, Object object1) {
            }

            protected int sizeOf(String s, Bitmap bitmap0) {
            }
        }

    }

    public void J(long v) {
    }

    public void K(long v) {
    }

    public void Wwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, byte[] arr_b, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, byte[] arr_b, int v, int v1) {
    }

    public void cWl() {
    }

    public void clearDiskCache() {
    }

    public void dhJ() {
    }

    public static DJIAlbumCacheManager getInstance() {
    }

    public static DJIAlbumCacheManager getInstance(Context context0) {
        DJIAlbumCacheManager dJIAlbumCacheManager0;
        Class class0 = DJIAlbumCacheManager.class;
        synchronized(class0) {
            if(DJIAlbumCacheManager.jPj == null) {
                DJIAlbumCacheManager.jPj = new DJIAlbumCacheManager(context0);
            }
            dJIAlbumCacheManager0 = DJIAlbumCacheManager.jPj;
        }
        return dJIAlbumCacheManager0;
    }

    public String n(String s, String s1) {
        return s + s1;
    }

    public Bitmap xa(String s) {
    }

    public boolean xb(String s) {
    }

    public Bitmap xc(String s) {
    }

    public boolean xd(String s) {
    }

    public void xe(String s) {
        __monitor_enter(this);
        try {
            File file0 = new File(this.xh(s));
            if(file0.exists()) {
                file0.delete();
            }
            try {
                file0.createNewFile();
                this.iUf = new RandomAccessFile(file0, "rws");
            }
            catch(FileNotFoundException fileNotFoundException0) {
                fileNotFoundException0.printStackTrace();
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
                goto label_17;
            label_15:
                __monitor_exit(this);
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_15;
        }
    label_17:
        __monitor_exit(this);
    }

    public void xf(String s) {
        __monitor_enter(this);
        try {
            File file0 = new File(this.xh(s));
            if(!file0.exists()) {
                try {
                    file0.createNewFile();
                }
                catch(IOException iOException0) {
                    iOException0.printStackTrace();
                }
            }
            try {
                this.iUf = new RandomAccessFile(file0, "rws");
                long v = this.iUf.length();
                this.iUf.seek(v);
            }
            catch(FileNotFoundException fileNotFoundException0) {
                fileNotFoundException0.printStackTrace();
            }
            catch(IOException iOException1) {
                iOException1.printStackTrace();
                goto label_23;
            label_21:
                __monitor_exit(this);
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_21;
        }
    label_23:
        __monitor_exit(this);
    }

    public long xg(String s) {
        File file0 = new File(this.xh(s));
        return file0.exists() ? file0.length() : 0L;
    }

    public String xh(String s) {
    }

    public void xi(String s) {
    }
}

