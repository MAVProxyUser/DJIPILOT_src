package com.google.android.exoplayer.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer.upstream.Loader.Callback;
import com.google.android.exoplayer.upstream.Loader.Loadable;
import com.google.android.exoplayer.upstream.Loader;
import com.google.android.exoplayer.upstream.UriDataSource;
import com.google.android.exoplayer.upstream.UriLoadable.Parser;
import com.google.android.exoplayer.upstream.UriLoadable;
import java.io.IOException;
import java.util.concurrent.CancellationException;

public class ManifestFetcher implements Callback {
    public interface EventListener {
        void onManifestError(IOException arg1);

        void onManifestRefreshStarted();

        void onManifestRefreshed();
    }

    public interface ManifestCallback {
        void onSingleManifest(Object arg1);

        void onSingleManifestError(IOException arg1);
    }

    public static final class ManifestIOException extends IOException {
        public ManifestIOException(Throwable throwable0) {
            super(throwable0);
        }
    }

    public interface RedirectingManifest {
        String getNextManifestUri();
    }

    class SingleFetchHelper implements Callback {
        private final Looper callbackLooper;
        private long loadStartTimestamp;
        private final UriLoadable singleUseLoadable;
        private final Loader singleUseLoader;
        private final ManifestCallback wrappedCallback;

        public SingleFetchHelper(UriLoadable uriLoadable0, Looper looper0, ManifestCallback manifestFetcher$ManifestCallback0) {
            this.singleUseLoadable = uriLoadable0;
            this.callbackLooper = looper0;
            this.wrappedCallback = manifestFetcher$ManifestCallback0;
            this.singleUseLoader = new Loader("manifestLoader:single");
        }

        @Override  // com.google.android.exoplayer.upstream.Loader$Callback
        public void onLoadCanceled(Loadable loader$Loadable0) {
            try {
                ManifestIOException manifestFetcher$ManifestIOException0 = new ManifestIOException(new CancellationException());
                this.wrappedCallback.onSingleManifestError(manifestFetcher$ManifestIOException0);
            }
            catch(Throwable throwable0) {
                this.releaseLoader();
                throw throwable0;
            }
            this.releaseLoader();
        }

        @Override  // com.google.android.exoplayer.upstream.Loader$Callback
        public void onLoadCompleted(Loadable loader$Loadable0) {
        }

        @Override  // com.google.android.exoplayer.upstream.Loader$Callback
        public void onLoadError(Loadable loader$Loadable0, IOException iOException0) {
        }

        private void releaseLoader() {
        }

        public void startLoading() {
        }
    }

    private long currentLoadStartTimestamp;
    private UriLoadable currentLoadable;
    private int enabledCount;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private ManifestIOException loadException;
    private int loadExceptionCount;
    private long loadExceptionTimestamp;
    private Loader loader;
    private volatile Object manifest;
    private volatile long manifestLoadCompleteTimestamp;
    private volatile long manifestLoadStartTimestamp;
    volatile String manifestUri;
    private final Parser parser;
    private final UriDataSource uriDataSource;

    public ManifestFetcher(String s, UriDataSource uriDataSource0, Parser uriLoadable$Parser0) {
    }

    public ManifestFetcher(String s, UriDataSource uriDataSource0, Parser uriLoadable$Parser0, Handler handler0, EventListener manifestFetcher$EventListener0) {
    }

    static EventListener access$000(ManifestFetcher manifestFetcher0) {
    }

    public void disable() {
        int v = this.enabledCount - 1;
        this.enabledCount = v;
        if(v == 0) {
            Loader loader0 = this.loader;
            if(loader0 != null) {
                loader0.release();
                this.loader = null;
            }
        }
    }

    public void enable() {
    }

    public Object getManifest() {
        return this.manifest;
    }

    public long getManifestLoadCompleteTimestamp() {
    }

    public long getManifestLoadStartTimestamp() {
    }

    private long getRetryDelayMillis(long v) {
    }

    public void maybeThrowError() throws ManifestIOException {
    }

    private void notifyManifestError(IOException iOException0) {
        Handler handler0 = this.eventHandler;
        if(handler0 != null && this.eventListener != null) {
            handler0.post(new Runnable(iOException0) {
                final IOException val$e;

                {
                    ManifestFetcher.this = manifestFetcher0;
                    this.val$e = iOException0;
                    super();
                }

                @Override
                public void run() {
                    ManifestFetcher.access$000(ManifestFetcher.this).onManifestError(this.val$e);
                }
            });
        }
    }

    private void notifyManifestRefreshStarted() {

        class com.google.android.exoplayer.util.ManifestFetcher.1 implements Runnable {
            com.google.android.exoplayer.util.ManifestFetcher.1(ManifestFetcher manifestFetcher0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyManifestRefreshed() {

        class com.google.android.exoplayer.util.ManifestFetcher.2 implements Runnable {
            com.google.android.exoplayer.util.ManifestFetcher.2() {
                ManifestFetcher.this = manifestFetcher0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadCanceled(Loadable loader$Loadable0) {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadCompleted(Loadable loader$Loadable0) {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadError(Loadable loader$Loadable0, IOException iOException0) {
        if(this.currentLoadable != loader$Loadable0) {
            return;
        }
        ++this.loadExceptionCount;
        this.loadExceptionTimestamp = SystemClock.elapsedRealtime();
        this.loadException = new ManifestIOException(iOException0);
        this.notifyManifestError(this.loadException);
    }

    void onSingleFetchCompleted(Object object0, long v) {
    }

    public void requestRefresh() {
    }

    public void singleLoad(Looper looper0, ManifestCallback manifestFetcher$ManifestCallback0) {
    }

    public void updateManifestUri(String s) {
    }
}

