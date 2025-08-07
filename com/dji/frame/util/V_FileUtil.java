package com.dji.frame.util;

import android.content.Context;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import com.dji.frame.interfaces.V_CallBack;
import dji.thirdparty.afinal.core.AsyncTask;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel.MapMode;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

public class V_FileUtil {
    static class FileAsyncTask extends AsyncTask {
        private final V_CallBack cbw;

        public FileAsyncTask(V_CallBack v_CallBack0) {
        }

        protected String Wwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
        }

        protected void cz(String s) {
        }

        @Override  // dji.thirdparty.afinal.core.AsyncTask
        public Object doInBackground(Object[] arr_object) {
        }

        @Override  // dji.thirdparty.afinal.core.AsyncTask
        public void onCancelled(Object object0) {
        }
    }

    private static ExecutorService cbt;
    private static boolean mPauseWork;
    private static Object mPauseWorkLock;

    static {
    }

    static String Illllllllll(String s, String s1) {
    }

    public static boolean Illlllllllll(String s, String s1) {
    }

    public static void Illllllllllll(String s, String s1) {
    }

    public static String Illlllllllllll(String s, String s1) {
    }

    private static String Illllllllllllll(String s, String s1) {
    }

    public static void Kkkkkkkkkkkkkkkkkkkkkkkkk(File file0) throws FileNotFoundException {
    }

    public static ArrayList Kkkkkkkkkkkkkkkkkkkkkkkkkk(File file0) throws FileNotFoundException {
    }

    static Object PD() {
        return V_FileUtil.mPauseWorkLock;
    }

    public static long Www(File file0) throws FileNotFoundException {
    }

    public static byte[] Wwww(File file0) {
    }

    public static String Wwwww(File file0) {
    }

    public static String Wwwwwww(Context context0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, String s, String s1) throws IOException {
        if(bitmap0 != null && s != null && s1 != null) {
            File file0 = new File(s);
            if(!file0.exists()) {
                file0.mkdir();
            }
            File file1 = new File(V_FileUtil.Illllllllllllll(s, s1));
            file1.createNewFile();
            FileOutputStream fileOutputStream0 = new FileOutputStream(file1);
            bitmap0.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream0);
            fileOutputStream0.flush();
            fileOutputStream0.close();
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v) throws FileNotFoundException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
        V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, s, Boolean.valueOf(true));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, String s, String s1) {

        final class com.dji.frame.util.V_FileUtil.1 implements V_CallBack {
            final String bcR;
            final String cbu;
            final Bitmap cbv;

            com.dji.frame.util.V_FileUtil.1(String s, String s1, Bitmap bitmap0) {
            }

            @Override  // com.dji.frame.interfaces.V_CallBack
            public void Ps() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Closeable closeable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s, Boolean boolean0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, byte[] arr_b, int v, int v1, boolean z) {
        FileOutputStream fileOutputStream1;
        FileOutputStream fileOutputStream0 = null;
        try {
            fileOutputStream1 = new FileOutputStream(file0, z);
            goto label_5;
        }
        catch(IOException iOException0) {
            goto label_11;
            try {
            label_5:
                fileOutputStream1.write(arr_b, v, v1);
                fileOutputStream1.flush();
                goto label_22;
            }
            catch(IOException iOException0) {
                fileOutputStream0 = fileOutputStream1;
                try {
                label_11:
                    iOException0.printStackTrace();
                }
                catch(Throwable throwable0) {
                    V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileOutputStream0);
                    throw throwable0;
                }
                V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileOutputStream0);
                return;
            }
            catch(Throwable throwable0) {
                fileOutputStream0 = fileOutputStream1;
            }
        }
        catch(Throwable throwable0) {
        }
        V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileOutputStream0);
        throw throwable0;
    label_22:
        V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileOutputStream1);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, Boolean boolean0) {
        FileWriter fileWriter0;
        Closeable closeable0 = null;
        try {
            fileWriter0 = new FileWriter(V_FileUtil.Illllllllllllll(s, s1), boolean0.booleanValue());
            goto label_5;
        }
        catch(IOException iOException0) {
            goto label_11;
            try {
            label_5:
                fileWriter0.write(s2, 0, s2.length());
                fileWriter0.flush();
                goto label_22;
            }
            catch(IOException iOException0) {
                closeable0 = fileWriter0;
                try {
                label_11:
                    iOException0.printStackTrace();
                }
                catch(Throwable throwable0) {
                    V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(closeable0);
                    throw throwable0;
                }
                V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(closeable0);
                return;
            }
            catch(Throwable throwable0) {
                closeable0 = fileWriter0;
            }
        }
        catch(Throwable throwable0) {
        }
        V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(closeable0);
        throw throwable0;
    label_22:
        V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileWriter0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, byte[] arr_b, int v, int v1) {
    }

    static boolean access$100() {
    }

    public static Boolean cv(String s) {
    }

    public static String cw(String s) {
        int v = s.lastIndexOf(".");
        return v >= 0 ? s.substring(v + 1) : null;
    }

    public static byte[] cx(String s) throws IOException {
        byte[] arr_b;
        FileInputStream fileInputStream0;
        File file0 = new File(s);
        if(file0.exists()) {
            FileChannel fileChannel0 = null;
            try {
                fileInputStream0 = new FileInputStream(file0);
            }
            catch(IOException iOException0) {
                fileInputStream0 = null;
                goto label_18;
            }
            catch(Throwable throwable0) {
                fileInputStream0 = null;
                V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileChannel0);
                V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileInputStream0);
                throw throwable0;
            }
            try {
                fileChannel0 = fileInputStream0.getChannel();
                ByteBuffer byteBuffer0 = ByteBuffer.allocate(((int)fileChannel0.size()));
                while(fileChannel0.read(byteBuffer0) > 0) {
                }
                arr_b = byteBuffer0.array();
                goto label_24;
            }
            catch(IOException iOException0) {
                try {
                label_18:
                    iOException0.printStackTrace();
                    throw iOException0;
                }
                catch(Throwable throwable0) {
                }
            }
            catch(Throwable throwable0) {
            }
            V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileChannel0);
            V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileInputStream0);
            throw throwable0;
        label_24:
            V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileChannel0);
            V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileInputStream0);
            return arr_b;
        }
        throw new FileNotFoundException(s);
    }

    public static byte[] cy(String s) throws IOException {
        byte[] arr_b;
        Throwable throwable1;
        IOException iOException1;
        FileChannel fileChannel0;
        try {
            fileChannel0 = new RandomAccessFile(s, "r").getChannel();
        }
        catch(IOException iOException0) {
            iOException1 = iOException0;
            fileChannel0 = null;
            goto label_18;
        }
        catch(Throwable throwable0) {
            throwable1 = throwable0;
            fileChannel0 = null;
            V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileChannel0);
            throw throwable1;
        }
        try {
            MappedByteBuffer mappedByteBuffer0 = fileChannel0.map(FileChannel.MapMode.READ_ONLY, 0L, fileChannel0.size()).load();
            System.out.println(mappedByteBuffer0.isLoaded());
            arr_b = new byte[((int)fileChannel0.size())];
            if(mappedByteBuffer0.remaining() > 0) {
                mappedByteBuffer0.get(arr_b, 0, mappedByteBuffer0.remaining());
            }
            goto label_23;
        }
        catch(IOException iOException1) {
            try {
            label_18:
                iOException1.printStackTrace();
                throw iOException1;
            }
            catch(Throwable throwable1) {
            }
        }
        catch(Throwable throwable1) {
        }
        V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileChannel0);
        throw throwable1;
    label_23:
        V_FileUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileChannel0);
        return arr_b;
    }

    public static boolean deleteFile(File file0) {
    }

    public static boolean deleteFile(String s) {
    }

    public static byte[] toByteArray(String s) throws IOException {
    }
}

