package dji.midware.media.mp4;

import android.content.Context;
import java.io.File;
import java.io.RandomAccessFile;

public class MP4Parser {
    private static final String TAG;
    private boolean debug;
    private String filePath;
    private static MP4Parser kWD;
    private static final int kWE;
    private static final int kWF;
    private static final int kWG;
    private boolean kWH;
    public MP4Info kWI;
    private byte[] kWJ;
    private int kWK;
    private RandomAccessFile kWL;
    private RandomAccessFile kWM;
    private File kWN;

    static {
    }

    public static void Llll(byte[] arr_b) {
    }

    public void Lllll(byte[] arr_b) {
    }

    public int Llllll(byte[] arr_b) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
        byte[] arr_b2 = new byte[arr_b.length + arr_b1.length + 8];
        arr_b2[0] = 0;
        arr_b2[1] = 0;
        arr_b2[2] = 0;
        arr_b2[3] = 1;
        System.arraycopy(arr_b, 0, arr_b2, 4, arr_b.length);
        int v = 4 + arr_b.length;
        arr_b2[v] = 0;
        int v1 = v + 1;
        arr_b2[v1] = 0;
        int v2 = v1 + 1;
        arr_b2[v2] = 0;
        int v3 = v2 + 1;
        arr_b2[v3] = 1;
        System.arraycopy(arr_b1, 0, arr_b2, v3 + 1, arr_b1.length);
        return arr_b2;
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    public byte[] cR(int v, int v1) {
    }

    public byte[] cW(Context context0) {
    }

    public void dCA() {
    }

    public void dCx() {
    }

    public void dCy() {
    }

    private boolean dCz() {
    }

    public static MP4Parser getInstance() {
    }

    public void zk(String s) {
    }
}

