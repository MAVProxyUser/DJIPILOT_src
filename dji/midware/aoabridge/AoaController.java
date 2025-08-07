package dji.midware.aoabridge;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

public class AoaController {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RcEvent extends Enum {
        public static final enum RcEvent Connected;
        public static final enum RcEvent DisConnected;
        private static final RcEvent[] jUr;

        static {
        }

        private RcEvent(String s, int v) {
        }

        public static RcEvent valueOf(String s) {
        }

        public static RcEvent[] values() {
        }
    }

    static class SingleHolder {
        public static AoaController jUs;

        static {
        }
    }

    private static String bno;
    private Context ctx;
    private static boolean isEnable;
    private static final String jUc;
    private static final String jUd;
    private static final String jUe;
    private int jUf;
    private int jUg;
    private static boolean jUh;
    private ProxyServer jUi;
    private ProxyEventServer jUj;
    private AppClient jUk;
    private AppEventClient jUl;
    private long jUm;
    private String jUn;
    public static String jUo;
    private BroadcastReceiver jUp;

    static {
    }

    public void Wwwwwwwwwwww(byte[] arr_b, int v) {
    }

    public void Wwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaController aoaController0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaController aoaController0) {
    }

    static ProxyServer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaController aoaController0) {
        return aoaController0.jUi;
    }

    static ProxyEventServer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaController aoaController0) {
        return aoaController0.jUj;
    }

    public boolean aZM() {
    }

    public boolean djd() {
    }

    public static AoaController dje() {
    }

    public void djf() {
    }

    private boolean djg() {
    }

    private boolean djh() {
    }

    private boolean dji() {
    }

    public int djj() {
        return this.jUi.djj();
    }

    public List djk() {
        return this.jUi.djk();
    }

    public String djl() {
    }

    public InputStream getInputStream() {
    }

    public OutputStream getOutputStream() {
    }

    public void init(Context context0) {
    }

    public boolean isEnable() {
    }

    public boolean isProxy() {
    }

    public void onEvent3BackgroundThread(Status appClient$Status0) {
    }

    public void reset() {
        this.jUi.bPu();
        this.jUi.init();
        this.jUj.bPu();
        this.jUj.init();
    }

    public void xm(String s) {
    }

    class dji.midware.aoabridge.AoaController.1 extends BroadcastReceiver {
        final AoaController jUq;

        dji.midware.aoabridge.AoaController.1(AoaController aoaController0) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }
    }

}

