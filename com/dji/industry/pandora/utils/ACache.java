package com.dji.industry.pandora.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

public class ACache {
    public class ACacheManager {
        protected File cacheDir;
        private final AtomicLong cqO;
        private final AtomicInteger cqP;
        private final long cqQ;
        private final int cqR;
        private final Map cqS;
        final ACache cqT;

        private ACacheManager(ACache aCache0, File file0, long v, int v1) {
        }

        ACacheManager(ACache aCache0, File file0, long v, int v1, com.dji.industry.pandora.utils.ACache.1 aCache$10) {
        }

        private File Ccccccc(String s) {
        }

        private long Kkkkkkkkkkkkkkkkk(File file0) {
        }

        private void Kkkkkkkkkkkkkkkkkk(File file0) {
            for(int v = this.cqP.get(); v + 1 > this.cqR; v = this.cqP.addAndGet(-1)) {
                long v1 = this.Ty();
                this.cqO.addAndGet(-v1);
            }
            this.cqP.addAndGet(1);
            long v2 = this.Kkkkkkkkkkkkkkkkk(file0);
            for(long v3 = this.cqO.get(); v3 + v2 > this.cqQ; v3 = this.cqO.addAndGet(-v4)) {
                long v4 = this.Ty();
            }
            this.cqO.addAndGet(v2);
            Long long0 = System.currentTimeMillis();
            file0.setLastModified(long0.longValue());
            this.cqS.put(file0, long0);
        }

        private void Tx() {

            class com.dji.industry.pandora.utils.ACache.ACacheManager.1 implements Runnable {
                final ACacheManager cqU;

                com.dji.industry.pandora.utils.ACache.ACacheManager.1(ACacheManager aCache$ACacheManager0) {
                }

                @Override
                public void run() {
                    File[] arr_file = this.cqU.cacheDir.listFiles();
                    if(arr_file != null) {
                        int v1 = 0;
                        int v2 = 0;
                        for(int v = 0; v < arr_file.length; ++v) {
                            File file0 = arr_file[v];
                            v1 = (int)(((long)v1) + ACacheManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cqU, file0));
                            ++v2;
                            ACacheManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cqU).put(file0, Long.valueOf(file0.lastModified()));
                        }
                        this.cqU.cqO.set(((long)v1));
                        ACacheManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cqU).set(v2);
                    }
                }
            }

        }

        private long Ty() {
            File file0;
            if(this.cqS.isEmpty()) {
                return 0L;
            }
            Set set0 = this.cqS.entrySet();
            Map map0 = this.cqS;
            synchronized(map0) {
                file0 = null;
                Long long0 = null;
                for(Object object0: set0) {
                    Map.Entry map$Entry0 = (Map.Entry)object0;
                    if(file0 == null) {
                        file0 = (File)map$Entry0.getKey();
                        long0 = (Long)map$Entry0.getValue();
                        continue;
                    }
                    Long long1 = (Long)map$Entry0.getValue();
                    if(((long)long1) >= ((long)long0)) {
                        continue;
                    }
                    file0 = (File)map$Entry0.getKey();
                    long0 = long1;
                }
            }
            long v = this.Kkkkkkkkkkkkkkkkk(file0);
            if(file0.delete()) {
                this.cqS.remove(file0);
            }
            return v;
        }

        static AtomicInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ACacheManager aCache$ACacheManager0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ACacheManager aCache$ACacheManager0, String s) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ACacheManager aCache$ACacheManager0, File file0) {
        }

        static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ACacheManager aCache$ACacheManager0, String s) {
        }

        static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ACacheManager aCache$ACacheManager0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ACacheManager aCache$ACacheManager0) {
        }

        private void clear() {
        }

        private File dv(String s) {
            return new File(this.cacheDir, s.hashCode() + "");
        }

        private boolean remove(String s) {
        }
    }

    static class Utils {
        private static final char cqV;

        static Bitmap Kkkkkkk(Drawable drawable0) {
        }

        private static Bitmap Kkkkkkkk(Drawable drawable0) {
        }

        static Bitmap Kkkkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
        }

        static byte[] Kkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
        }

        static boolean Kkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
        }

        private static Bitmap Kkkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
        }

        private static String[] Kkkkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
        }

        private static boolean Kkkkkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b) {
            return arr_b != null && arr_b.length > 15 && arr_b[13] == 45 && Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, ' ') > 14;
        }

        private static byte[] Www(byte[] arr_b) {
        }

        static Drawable Wwww(Bitmap bitmap0) {
        }

        private static boolean Wwww(byte[] arr_b) {
        }

        static byte[] Wwwww(Bitmap bitmap0) {
            return Utils.Wwwwwww(bitmap0);
        }

        private static Drawable Wwwwww(Bitmap bitmap0) {
        }

        private static byte[] Wwwwwww(Bitmap bitmap0) {
        }

        static String Wwwwwwwwwwwwwww(int v, String s) {
        }

        private static String Wwwwwwwwwwwwwwww(int v, String s) {
        }

        static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b) {
        }

        private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, char c) {
        }

        private static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b) {
        }

        private static byte[] copyOfRange(byte[] arr_b, int v, int v1) {
        }

        private static boolean dw(String s) {
            return Utils.Wwww(s.getBytes());
        }

        private static String dx(String s) {
        }

        static boolean dy(String s) {
        }

        static String dz(String s) {
        }

        private static String iX(int v) {
        }
    }

    private static final int bvT;
    public static final int cqJ;
    public static final int cqK;
    private static final int cqL;
    private static Map cqM;
    private ACacheManager cqN;

    static {
        ACache.cqM = new HashMap();
    }

    private ACache(File file0, long v, int v1) {
    }

    public static ACache Kkkkkkkkkkkkkkkkkkk(File file0) {
    }

    public static ACache OO0000000(Context context0) {
    }

    private static String Tw() {
    }

    public static ACache Www(Context context0, String s) {
        return ACache.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new File(context0.getCacheDir(), s), 50000000L, 0x7FFFFFFF);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0) {
    }

    public static ACache Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, long v, int v1) {
    }

    public static ACache Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, long v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Serializable serializable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Serializable serializable0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, JSONArray jSONArray0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, JSONArray jSONArray0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, JSONObject jSONObject0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, JSONObject jSONObject0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, byte[] arr_b, int v) {
    }

    public void clear() {
    }

    public JSONObject do(String s) {
    }

    public JSONArray dp(String s) {
    }

    public byte[] dq(String s) {
        byte[] arr_b1;
        RandomAccessFile randomAccessFile1;
        RandomAccessFile randomAccessFile0 = null;
        try {
            File file0 = ACacheManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cqN, s);
            if(!file0.exists()) {
                return null;
            }
            randomAccessFile1 = new RandomAccessFile(file0, "r");
        }
        catch(Exception exception0) {
            randomAccessFile1 = null;
            goto label_18;
        }
        catch(Throwable throwable0) {
            goto label_29;
        }
        try {
            byte[] arr_b = new byte[((int)randomAccessFile1.length())];
            randomAccessFile1.read(arr_b);
            if(!Utils.Kkkkkkkkkkkkkkkkkkkkkkk(arr_b)) {
                arr_b1 = Utils.Kkkkkkkkkkkkkkkkkkkkkk(arr_b);
                goto label_37;
            }
            goto label_43;
        }
        catch(Exception exception0) {
            try {
            label_18:
                exception0.printStackTrace();
            }
            catch(Throwable throwable0) {
                goto label_28;
            }
            if(randomAccessFile1 != null) {
                try {
                    randomAccessFile1.close();
                    return null;
                }
                catch(IOException iOException0) {
                }
                iOException0.printStackTrace();
                return null;
            }
            return null;
        }
        catch(Throwable throwable0) {
        label_28:
            randomAccessFile0 = randomAccessFile1;
        }
    label_29:
        if(randomAccessFile0 != null) {
            try {
                randomAccessFile0.close();
            }
            catch(IOException iOException1) {
                iOException1.printStackTrace();
            }
        }
        throw throwable0;
        try {
        label_37:
            randomAccessFile1.close();
        }
        catch(IOException iOException2) {
            iOException2.printStackTrace();
        }
        return arr_b1;
        try {
        label_43:
            randomAccessFile1.close();
        }
        catch(IOException iOException3) {
            iOException3.printStackTrace();
        }
        this.remove(s);
        return null;
    }

    public Object dr(String s) {
    }

    public Bitmap ds(String s) {
    }

    public Drawable dt(String s) {
    }

    public File du(String s) {
    }

    public String getAsString(String s) {
    }

    public void put(String s, Bitmap bitmap0) {
    }

    public void put(String s, String s1) {
        BufferedWriter bufferedWriter1;
        File file0 = this.cqN.dv(s);
        BufferedWriter bufferedWriter0 = null;
        try {
            bufferedWriter1 = new BufferedWriter(new FileWriter(file0), 0x400);
            goto label_6;
        }
        catch(IOException iOException0) {
            goto label_11;
            try {
            label_6:
                bufferedWriter1.write(s1);
                goto label_35;
            }
            catch(IOException iOException0) {
                bufferedWriter0 = bufferedWriter1;
                try {
                label_11:
                    iOException0.printStackTrace();
                }
                catch(Throwable throwable0) {
                    goto label_25;
                }
                if(bufferedWriter0 != null) {
                    try {
                        bufferedWriter0.flush();
                        bufferedWriter0.close();
                    }
                    catch(IOException iOException1) {
                        goto label_40;
                    }
                }
                goto label_43;
            }
            catch(Throwable throwable0) {
                bufferedWriter0 = bufferedWriter1;
            }
        }
        catch(Throwable throwable0) {
        }
    label_25:
        if(bufferedWriter0 != null) {
            try {
                bufferedWriter0.flush();
                bufferedWriter0.close();
            }
            catch(IOException iOException2) {
                iOException2.printStackTrace();
            }
        }
        this.cqN.Kkkkkkkkkkkkkkkkkk(file0);
        throw throwable0;
        try {
        label_35:
            bufferedWriter1.flush();
            bufferedWriter1.close();
        }
        catch(IOException iOException1) {
        label_40:
            iOException1.printStackTrace();
        }
    label_43:
        this.cqN.Kkkkkkkkkkkkkkkkkk(file0);
    }

    public void put(String s, byte[] arr_b) {
        FileOutputStream fileOutputStream1;
        File file0 = this.cqN.dv(s);
        FileOutputStream fileOutputStream0 = null;
        try {
            fileOutputStream1 = new FileOutputStream(file0);
            goto label_6;
        }
        catch(Exception exception0) {
            goto label_11;
            try {
            label_6:
                fileOutputStream1.write(arr_b);
                goto label_35;
            }
            catch(Exception exception0) {
                fileOutputStream0 = fileOutputStream1;
                try {
                label_11:
                    exception0.printStackTrace();
                }
                catch(Throwable throwable0) {
                    goto label_25;
                }
                if(fileOutputStream0 != null) {
                    try {
                        fileOutputStream0.flush();
                        fileOutputStream0.close();
                    }
                    catch(IOException iOException0) {
                        goto label_40;
                    }
                }
                goto label_43;
            }
            catch(Throwable throwable0) {
                fileOutputStream0 = fileOutputStream1;
            }
        }
        catch(Throwable throwable0) {
        }
    label_25:
        if(fileOutputStream0 != null) {
            try {
                fileOutputStream0.flush();
                fileOutputStream0.close();
            }
            catch(IOException iOException1) {
                iOException1.printStackTrace();
            }
        }
        this.cqN.Kkkkkkkkkkkkkkkkkk(file0);
        throw throwable0;
        try {
        label_35:
            fileOutputStream1.flush();
            fileOutputStream1.close();
        }
        catch(IOException iOException0) {
        label_40:
            iOException0.printStackTrace();
        }
    label_43:
        this.cqN.Kkkkkkkkkkkkkkkkkk(file0);
    }

    public boolean remove(String s) {
    }

    class com.dji.industry.pandora.utils.ACache.1 {
    }

}

