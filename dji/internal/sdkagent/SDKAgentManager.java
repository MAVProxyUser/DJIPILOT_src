package dji.internal.sdkagent;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import dji.midware.data.model.P3.DataSDKAgentPushTransferUserData;
import dji.midware.data.model.P3.DataSDKAgentPushUploadFile;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.json.JSONArray;

public class SDKAgentManager {
    static class Instance {
        public static final SDKAgentManager jMA;

        static {
        }
    }

    private DJIParamAccessListener connectionListener;
    private HandlerThread handlerThread;
    private Handler jMp;
    private byte[] jMq;
    private JSONArray jMr;
    private boolean jMs;
    private SDKAgentEventIDMap jMt;
    private int jMu;
    private static final String jMv;
    private static final int jMw;
    private static final int jMx;
    private static final int jMy;
    private Context mContext;

    private SDKAgentManager() {

        class dji.internal.sdkagent.SDKAgentManager.1 implements Handler.Callback {
            final SDKAgentManager jMz;

            dji.internal.sdkagent.SDKAgentManager.1() {
                SDKAgentManager.this = sDKAgentManager0;
                super();
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    SDKAgentManager(dji.internal.sdkagent.SDKAgentManager.1 sDKAgentManager$10) {
    }

    private boolean O0(byte[] arr_b) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDKAgentManager sDKAgentManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDKAgentManager sDKAgentManager0, boolean z) {
    }

    private void dgr() {

        class dji.internal.sdkagent.SDKAgentManager.3 implements Runnable {
            final SDKAgentManager jMz;

            dji.internal.sdkagent.SDKAgentManager.3(SDKAgentManager sDKAgentManager0) {
            }

            @Override
            public void run() {
                SDKAgentEventUploader.getInstance(this.jMz.mContext).dgq();
                this.jMz.dgs();
            }
        }

    }

    private void dgs() {
    }

    private void dgt() {
    }

    private void dgu() {
    }

    private void dgv() {
    }

    private void gJ() {
        this.jMq = new byte[0];
        this.jMr = new JSONArray();
    }

    public static SDKAgentManager getInstance() {
    }

    public void init(Context context0) {

        class dji.internal.sdkagent.SDKAgentManager.2 implements DJIParamAccessListener {
            final SDKAgentManager jMz;

            dji.internal.sdkagent.SDKAgentManager.2() {
                SDKAgentManager.this = sDKAgentManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private Message obtainMessage(int v) {
    }

    public void onEvent3BackgroundThread(DataSDKAgentPushTransferUserData dataSDKAgentPushTransferUserData0) {
    }

    public void onEvent3BackgroundThread(DataSDKAgentPushUploadFile dataSDKAgentPushUploadFile0) {
    }
}

