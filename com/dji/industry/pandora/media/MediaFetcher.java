package com.dji.industry.pandora.media;

import android.util.LongSparseArray;
import dji.log.DJILog;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;

public class MediaFetcher implements FetchCompleteCallback {
    public interface FetchRunnable {
        void run(FetchCompleteCallback arg1);
    }

    private Scheduler ayQ;
    private Scheduler ccZ;
    private Scheduler cda;
    private List cdb;
    private Map cdc;
    private LongSparseArray cdd;
    private FetchRunnable cde;
    private long cdf;
    private long cdg;
    private Disposable cdh;
    private volatile long id;
    private Lock mLock;

    public MediaFetcher() {
    }

    public MediaFetcher(long v) {
    }

    public boolean Illlllllllllllllllllllllllll(long v) {
    }

    private long Qg() {
        __monitor_enter(this);
        ++this.id;
        __monitor_exit(this);
        return this.id;
    }

    private void Qh() {
    }

    private void Qi() {
        DJILog.d(("finish fetch id=" + this.cdf), new Object[0]);
        this.cde = null;
        this.next();
    }

    private void Qj() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchRunnable mediaFetcher$FetchRunnable0) {
        mediaFetcher$FetchRunnable0.run(this);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchRunnable mediaFetcher$FetchRunnable0) {
    }

    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchRunnable mediaFetcher$FetchRunnable0) {
    }

    public void clear() {
    }

    public static void lambda$42r_d_5lFrGthdscjRfC09HPWeo(MediaFetcher mediaFetcher0, FetchRunnable mediaFetcher$FetchRunnable0) {
    }

    public static void lambda$PXTpOS2laZ9BUZVa-3QloiLMIBc(MediaFetcher mediaFetcher0) {
    }

    public static void lambda$_ngCD03hY-8DVnJV7bydDVPvVSc(MediaFetcher mediaFetcher0) {
    }

    public static void lambda$bp6SUYYmXpt6HQw-teMbWK23OLg(MediaFetcher mediaFetcher0) {
        mediaFetcher0.onTimeout();
    }

    public static void lambda$hbB7wIdL4ZUnq-UXXwJHJFuPMx0(MediaFetcher mediaFetcher0) {
    }

    private void next() {
        this.ccZ.Wwwwwwwwwwwwww(new -..Lambda.MediaFetcher._ngCD03hY-8DVnJV7bydDVPvVSc(this));
    }

    @Override  // com.dji.industry.pandora.media.FetchCompleteCallback
    public void onComplete() {
        Disposable disposable0 = this.cdh;
        if(disposable0 != null) {
            disposable0.dispose();
        }
        this.ccZ.Wwwwwwwwwwwwww(new -..Lambda.MediaFetcher.PXTpOS2laZ9BUZVa-3QloiLMIBc(this));
    }

    private void onTimeout() {
    }

    public void remove(long v) {
    }
}

