package dji.midware.media.record;

import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class RecorderH264 extends RecorderBase implements H264FrameListener, RecorderInterface {
    private static String TAG;
    private BufferedOutputStream kWR;
    private OutputStream kWS;
    private BufferedOutputStream ldA;
    private static RecorderH264 ldy;
    private OutputStream ldz;

    static {
    }

    private RecorderH264() {
        this.kWR = null;
        this.kWS = null;
        this.ldz = null;
        this.ldA = null;
        Log.i(RecorderH264.TAG, "An instance is created");
    }

    @Override  // dji.midware.media.record.H264FrameListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, long v1, boolean z) {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected String dCQ() {
    }

    private void dDW() {
    }

    private void dDX() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEa() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEb() {
    }

    public void dEt() {
    }

    public void dEu() {
    }

    private void dEw() throws IOException {
    }

    public static void destroy() {
    }

    public static RecorderH264 getInstance() {
    }
}

