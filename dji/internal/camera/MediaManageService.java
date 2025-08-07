package dji.internal.camera;

import dji.log.DJILog;
import dji.logic.album.manager.DJIAlbumManager;
import java.util.HashMap;

public class MediaManageService {
    static class LazyHolder {
        private static final MediaManageService jrA;

        static {
        }

        static MediaManageService cYm() {
        }
    }

    private static String jrw;
    private HashMap jrx;
    private HashMap jry;
    private String[] jrz;

    static {
    }

    public void Go(int v) {
    }

    public DJIAlbumManager Gp(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Runnable runnable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIAlbumManager dJIAlbumManager0) {
    }

    public void cYj() {
    }

    public void cYk() {
        String[] arr_s = this.jrz;
        synchronized(arr_s) {
            DJILog.d("MediaManager", "lockThreadPool in MediaFile unlock thread pool", new Object[0]);
            this.jrz[0] = "over";
            this.jrz.notifyAll();
            return;
        }
    }

    public static String cYl() {
    }

    public static MediaManageService getInstance() {
    }

    public void vS(String s) {
        String[] arr_s = this.jrz;
        __monitor_enter(arr_s);
        try {
            DJILog.d("MediaManager", "lockThreadPool in MediaFile " + s + " status: " + this.jrz[0], new Object[0]);
            DJILog.d("MediaManager", "lockThreadPool current thread: " + Thread.currentThread().getName(), new Object[0]);
            while(true) {
            label_4:
                boolean z = this.jrz[0].equals("start");
                break;
            }
        }
        catch(Throwable throwable0) {
            goto label_18;
        }
        if(!z) {
            goto label_14;
        }
        try {
            DJILog.d("MediaManager", "lockThreadPool in MediaFile waiting: " + s, new Object[0]);
            this.jrz.wait();
            goto label_4;
        }
        catch(InterruptedException interruptedException0) {
        }
        catch(Throwable throwable0) {
            goto label_18;
        }
        try {
            interruptedException0.printStackTrace();
            DJILog.d("MediaManager", "lockThreadPool in MediaFile " + s + " : " + interruptedException0.getMessage(), new Object[0]);
            goto label_4;
        label_14:
            this.jrz[0] = "start";
            __monitor_exit(arr_s);
            return;
        label_18:
            __monitor_exit(arr_s);
        }
        catch(Throwable throwable0) {
            goto label_18;
        }
        throw throwable0;
    }

    public void vT(String s) {
        String[] arr_s = this.jrz;
        synchronized(arr_s) {
            DJILog.d("MediaManager", "unlockThreadPool in MediaFile unlock thread pool:" + s, new Object[0]);
            DJILog.d("MediaManager", "unlockThreadPool current thread: " + Thread.currentThread().getName(), new Object[0]);
            this.jrz[0] = "over";
            this.jrz.notifyAll();
            return;
        }
    }
}

