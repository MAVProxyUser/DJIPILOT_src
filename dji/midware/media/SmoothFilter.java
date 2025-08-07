package dji.midware.media;

import dji.midware.data.model.P3.DataCameraGetMode.MODE;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.util.DJIEventBusUtil;
import java.text.SimpleDateFormat;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class SmoothFilter {
    public interface Callback {
        void ff(Object arg1);
    }

    public final String TAG;
    private Thread dBO;
    static SimpleDateFormat formatter;
    private int interval;
    private boolean isStop;
    private int jLj;
    private long kMw;
    private static final int kSh;
    private int kSi;
    private BlockingQueue kSj;
    private Callback kSk;
    public static boolean kSl;
    private static final int kSm;
    private long kSn;
    private long kSo;
    private MODE kSp;
    private long lastTime;
    private Runnable runnable;

    static {
    }

    public SmoothFilter() {
        this.TAG = "SmoothFilter";
        this.interval = -1;
        this.kSi = -1;
        this.lastTime = 0L;
        this.isStop = true;
        this.runnable = new Runnable() {
            final SmoothFilter kSq;

            @Override
            public void run() {
            }
        };
        this.kSn = -1L;
        this.jLj = 0;
        this.kSo = 0L;
        this.kSp = null;
        this.kSj = new ArrayBlockingQueue(1000);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmoothFilter smoothFilter0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmoothFilter smoothFilter0) {
        return smoothFilter0.lastTime;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmoothFilter smoothFilter0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmoothFilter smoothFilter0) {
    }

    static BlockingQueue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmoothFilter smoothFilter0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmoothFilter smoothFilter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback smoothFilter$Callback0) {
    }

    private void aj(long v) {
    }

    public void bPu() {
    }

    public boolean dBc() {
    }

    private void dpm() {
        Object object0;
        try {
            object0 = this.kSj.take();
        }
        catch(InterruptedException interruptedException0) {
            interruptedException0.printStackTrace();
            object0 = null;
        }
        this.fe(object0);
    }

    public void fd(Object object0) {
    }

    private void fe(Object object0) {
    }

    public static String getStringDate() {
    }

    public void init() {
        this.isStop = false;
        this.dBO = new Thread(this.runnable, "smooth-filter-thread");
        this.dBO.start();
        DJIEventBusUtil.register(this);
        this.onEvent3MainThread(DataCameraGetPushStateInfo.getInstance());
    }

    private void log(String s) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3MainThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
        if(dataCameraGetPushStateInfo0.getMode() != this.kSp) {
            this.kSp = dataCameraGetPushStateInfo0.getMode();
            if(this.kSp == MODE.TAKEPHOTO || this.kSp == MODE.RECORD) {
                this.interval = -1;
                this.kSi = -1;
            }
        }
    }
}

