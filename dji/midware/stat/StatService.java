package dji.midware.stat;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import dji.midware.media.MediaLogger;
import java.io.FileOutputStream;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.LinkedList;

public class StatService {
    public static final long BYTES_IN_MEGA;
    public static final int CPU_MEASURE_WINDOW;
    private static final ThreadLocal DATE_FORMAT;
    private static boolean DEBUG;
    private static final ThreadLocal FILE_NAME_FORMAT;
    public static boolean OPEN;
    private static boolean SHOW_ON_VIEW;
    public static final int STAT_WINDOW_MS;
    private static String TAG;
    private static int c_decoder;
    private static int c_hub;
    private static int c_main;
    private static int c_preview;
    private static Context ctx;
    private FileOutputStream fos;
    private Handler handler;
    private static StatService instance;
    private LinuxUtils linuxUtils;
    private static LinkedList objectSet;
    private static ReferenceQueue q_decoder;
    private static ReferenceQueue q_hub;
    private static ReferenceQueue q_main;
    private static ReferenceQueue q_preview;
    private HashMap statSet;
    private HandlerThread thread;

    static {
        StatService.DATE_FORMAT = new ThreadLocal() {
        };
        StatService.FILE_NAME_FORMAT = new ThreadLocal() {
        };
        StatService.q_preview = new ReferenceQueue();
        StatService.q_hub = new ReferenceQueue();
        StatService.q_main = new ReferenceQueue();
        StatService.q_decoder = new ReferenceQueue();
        StatService.objectSet = new LinkedList();
    }

    private StatService() {
        this.thread = new HandlerThread("DJIStatService");
        this.statSet = new HashMap();
        this.linuxUtils = new LinuxUtils();
        if(!StatService.OPEN) {
            return;
        }
        this.initLogFile();
        this.thread.start();
        this.handler = new Handler(this.thread.getLooper());
        this.handler.postDelayed(new Runnable() {
            final StatService ljx;

            @Override
            public void run() {
            }
        }, 10000L);
    }

    static boolean access$000() {
        return StatService.DEBUG;
    }

    static String access$100() {
        return "StatService";
    }

    static void access$200(StatService statService0) {
        statService0.saveAllEventToFile();
    }

    static Handler access$300(StatService statService0) {
    }

    public void countActivity() {
        while(StatService.q_preview.poll() != null) {
            --StatService.c_preview;
        }
        while(StatService.q_hub.poll() != null) {
            --StatService.c_hub;
        }
        while(StatService.q_main.poll() != null) {
            --StatService.c_main;
        }
        while(StatService.q_decoder.poll() != null) {
            --StatService.c_decoder;
        }
        MediaLogger.yQ(("Preview=" + StatService.c_preview + " Hub=" + StatService.c_hub + " Decoder=" + StatService.c_decoder));
    }

    public static void destroyInstance() {
    }

    public static StatService getInstance() {
    }

    private void initLogFile() {
    }

    private void onDestroy() {
    }

    public void postEvent(Class class0, String s, float f) {
    }

    private void saveAllEventToFile() {
    }

    private void saveProcessMemoryStat(StringBuilder stringBuilder0) {
    }

    private void saveSystemMemoryStat(StringBuilder stringBuilder0) {
    }

    public static void setContext(Context context0) {
    }
}

