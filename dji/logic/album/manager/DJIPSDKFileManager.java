package dji.logic.album.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import dji.logic.album.manager.litchis.DJIFileListLoader;
import dji.logic.album.manager.litchis.DJIPSDKFileLoader;
import dji.midware.util.BytesUtil;
import java.util.concurrent.atomic.AtomicBoolean;

public class DJIPSDKFileManager {
    private static final String fmr;
    private BitmapFactory.Options hYx;
    private DJIPSDKFileLoader jPt;
    private DJIFileListLoader jPu;
    private static DJIPSDKFileManager jPv;
    private AtomicBoolean jPw;
    private Context mContext;

    private DJIPSDKFileManager(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, byte[] arr_b, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, byte[] arr_b, int v) {
    }

    public static DJIPSDKFileManager cO(Context context0) {
        DJIPSDKFileManager dJIPSDKFileManager0;
        Class class0 = DJIPSDKFileManager.class;
        synchronized(class0) {
            if(DJIPSDKFileManager.jPv == null) {
                DJIPSDKFileManager.jPv = new DJIPSDKFileManager(context0);
            }
            dJIPSDKFileManager0 = DJIPSDKFileManager.jPv;
        }
        return dJIPSDKFileManager0;
    }

    public byte[] dE(String s) {
    }

    public DJIPSDKFileLoader dhL() {
    }

    public DJIFileListLoader dhM() {
    }

    public boolean dhN() {
        return this.jPw.get();
    }

    public static DJIPSDKFileManager getInstance() {
        __monitor_enter(DJIPSDKFileManager.class);
        __monitor_exit(DJIPSDKFileManager.class);
        return DJIPSDKFileManager.jPv;
    }

    public void qm(boolean z) {
    }

    public Bitmap xc(String s) {
    }

    public byte[] xj(String s) {
    }

    public String xk(String s) {
        return BytesUtil.Oooo(this.dE(s));
    }
}

