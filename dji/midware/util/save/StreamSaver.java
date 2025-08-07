package dji.midware.util.save;

import android.util.Log;
import com.dji.frame.util.V_DiskUtil;
import dji.midware.util.ContextUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;

public class StreamSaver {
    private static final ThreadLocal DATE_FORMAT;
    public static String TAG;
    public static String lrD;
    public static boolean lrE;
    public static boolean lrF;
    public static final String lrG;
    public static boolean lrH;
    public static final String lrI;
    public static final String lrJ;
    public static boolean lrK;
    public static final String lrL;
    public static boolean lrM;
    public static final String lrN;
    public static boolean lrO;
    public static final String lrP;
    public static boolean lrQ;
    public static final String lrR;
    public static boolean lrS;
    public static String lrT;
    private FileOutputStream lrU;
    private int lrV;
    private int lrW;
    private FileOutputStream lrx;
    private static HashMap lry;
    private final String name;
    private final String saveVideoPath;

    static {
    }

    public StreamSaver(String s) {
        this.lrx = null;
        this.lrU = null;
        this.lrV = 0;
        this.lrW = 0;
        this.name = s;
        File file0 = new File(V_DiskUtil.IIl(ContextUtil.getContext()) + "/dji_video_test");
        if(!file0.exists()) {
            file0.mkdir();
        }
        this.saveVideoPath = V_DiskUtil.IIl(ContextUtil.getContext()) + "/dji_video_test/" + s;
        Log.e(StreamSaver.TAG, "creating StreamSaver[" + s + "]: " + this.saveVideoPath);
    }

    private String dCQ() {
    }

    public void dJH() {
    }

    public void destroy() {
    }

    @Override
    protected void finalize() {
        this.destroy();
    }

    public static StreamSaver getInstance(String s) {
    }

    public static void vq(boolean z) {
    }

    public void write(byte[] arr_b, int v, int v1) {
    }

    final class dji.midware.util.save.StreamSaver.1 extends ThreadLocal {
    }

}

