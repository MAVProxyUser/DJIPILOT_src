package com.dji.industry.pilot.playback.data.fetcher;

import android.util.LongSparseArray;
import io.reactivex.Scheduler;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;

public class MediaFetcher implements FetchCompleteCallback {
    public interface FetchRunnable {
        void run(FetchCompleteCallback arg1);
    }

    private Scheduler ayQ;
    private Scheduler ccZ;
    private List cdb;
    private Map cdc;
    private LongSparseArray cdd;
    private long cdf;
    private FetchRunnable geG;
    private volatile long id;
    private Lock mLock;

    public boolean Illlllllllllllllllllllllllll(long v) {
    }

    private long Qg() {
    }

    private void Qi() {
    }

    private void Qj() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchRunnable mediaFetcher$FetchRunnable0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchRunnable mediaFetcher$FetchRunnable0) {
    }

    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchRunnable mediaFetcher$FetchRunnable0) {
        this.mLock.lock();
        long v = this.Qg();
        this.cdb.add(mediaFetcher$FetchRunnable0);
        this.cdc.put(mediaFetcher$FetchRunnable0, Long.valueOf(v));
        this.cdd.put(v, mediaFetcher$FetchRunnable0);
        this.mLock.unlock();
        this.next();
        return v;
    }

    public void clear() {
        this.mLock.lock();
        this.cdb.clear();
        this.cdd.clear();
        this.cdc.clear();
        this.mLock.unlock();
    }

    public static void lambda$ShONoFXdWLv3OELyH-qDJs5MVMQ(MediaFetcher mediaFetcher0, FetchRunnable mediaFetcher$FetchRunnable0) {
    }

    public static void lambda$hA4CyCt7tmWoMJBpD-OFCc236TU(MediaFetcher mediaFetcher0) {
    }

    public static void lambda$ppBNLS8a-fpuUMvJVZUlGHv45a8(MediaFetcher mediaFetcher0) {
    }

    private void next() {
    }

    @Override  // com.dji.industry.pilot.playback.data.fetcher.FetchCompleteCallback
    public void onComplete() {
        this.ccZ.Wwwwwwwwwwwwww(new -..Lambda.MediaFetcher.ppBNLS8a-fpuUMvJVZUlGHv45a8(this));
    }

    public void remove(long v) {
        this.mLock.lock();
        if(this.cdd.get(v) != null) {
            FetchRunnable mediaFetcher$FetchRunnable0 = (FetchRunnable)this.cdd.get(v);
            this.cdb.remove(mediaFetcher$FetchRunnable0);
            this.cdc.remove(mediaFetcher$FetchRunnable0);
            this.cdd.remove(v);
        }
        this.mLock.unlock();
    }
}

