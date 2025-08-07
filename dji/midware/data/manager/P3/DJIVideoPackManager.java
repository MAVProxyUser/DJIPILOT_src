package dji.midware.data.manager.P3;

import dji.midware.data.packages.P3.RecvPack;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Timer;

public class DJIVideoPackManager extends DJIPackManagerBase {
    public interface OnStartListener {
        void onStart();
    }

    private int cttt;
    private long currentSize;
    private File file;
    private static DJIVideoPackManager instance;
    private boolean isStart;
    private boolean isStartParse;
    private OnStartListener onStartListener;
    private Timer progTimer;
    private Runnable runnable;
    private boolean saveFile;
    private FileOutputStream stream;
    private long tmpSize;

    static {
    }

    private DJIVideoPackManager() {
        this.cttt = 0;
        this.runnable = new Runnable() {
            final DJIVideoPackManager kgk;

            @Override
            public void run() {
            }
        };
        this.file = new File("/sdcard/DJI/save3s.file");
        this.saveFile = false;
        this.isStart = false;
        this.isStartParse = false;
    }

    static boolean access$000(DJIVideoPackManager dJIVideoPackManager0) {
    }

    static long access$100(DJIVideoPackManager dJIVideoPackManager0) {
        return dJIVideoPackManager0.currentSize;
    }

    static long access$102(DJIVideoPackManager dJIVideoPackManager0, long v) {
    }

    public void clearVideoData() {
    }

    public static DJIVideoPackManager getInstance() {
        DJIVideoPackManager dJIVideoPackManager0;
        Class class0 = DJIVideoPackManager.class;
        synchronized(class0) {
            if(DJIVideoPackManager.instance == null) {
                DJIVideoPackManager.instance = new DJIVideoPackManager();
            }
            dJIVideoPackManager0 = DJIVideoPackManager.instance;
        }
        return dJIVideoPackManager0;
    }

    @Override  // dji.midware.data.manager.P3.DJIPackManagerBase
    protected void handleAirConnection(RecvPack recvPack0) {
    }

    public boolean isStart() {
    }

    public void parseData(byte[] arr_b, int v, int v1) {
    }

    public void setOnStartListener(OnStartListener dJIVideoPackManager$OnStartListener0) {
        this.onStartListener = dJIVideoPackManager$OnStartListener0;
    }

    public void start() {
    }

    public void stop() {
    }
}

