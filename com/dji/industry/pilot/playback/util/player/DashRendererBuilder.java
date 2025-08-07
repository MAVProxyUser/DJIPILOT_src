package com.dji.industry.pilot.playback.util.player;

import android.content.Context;
import android.util.Log;
import com.google.android.exoplayer.dash.mpd.MediaPresentationDescription;
import com.google.android.exoplayer.dash.mpd.UtcTimingElement;
import com.google.android.exoplayer.dash.mpd.UtcTimingElementResolver.UtcTimingCallback;
import com.google.android.exoplayer.drm.MediaDrmCallback;
import com.google.android.exoplayer.drm.StreamingDrmSessionManager;
import com.google.android.exoplayer.upstream.UriDataSource;
import com.google.android.exoplayer.util.ManifestFetcher.ManifestCallback;
import com.google.android.exoplayer.util.ManifestFetcher;
import java.io.IOException;

public class DashRendererBuilder implements RendererBuilder {
    static final class AsyncRendererBuilder implements UtcTimingCallback, ManifestCallback {
        private boolean canceled;
        private final Context context;
        private final DemoPlayer gdn;
        private final MediaDrmCallback glA;
        private final UriDataSource glC;
        private MediaPresentationDescription glD;
        private long glE;
        private final ManifestFetcher manifestFetcher;
        private final String userAgent;

        public AsyncRendererBuilder(Context context0, String s, String s1, MediaDrmCallback mediaDrmCallback0, DemoPlayer demoPlayer0) {
        }

        private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StreamingDrmSessionManager streamingDrmSessionManager0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPresentationDescription mediaPresentationDescription0) {
        }

        private void bCk() {
        }

        public void cancel() {
            this.canceled = true;
        }

        public void init() {
            this.manifestFetcher.singleLoad(this.gdn.getMainHandler().getLooper(), this);
        }

        @Override  // com.google.android.exoplayer.util.ManifestFetcher$ManifestCallback
        public void onSingleManifest(Object object0) {
        }

        @Override  // com.google.android.exoplayer.util.ManifestFetcher$ManifestCallback
        public void onSingleManifestError(IOException iOException0) {
        }

        @Override  // com.google.android.exoplayer.dash.mpd.UtcTimingElementResolver$UtcTimingCallback
        public void onTimestampError(UtcTimingElement utcTimingElement0, IOException iOException0) {
            if(this.canceled) {
                return;
            }
            Log.e("DashRendererBuilder", "Failed to resolve UtcTiming element [" + utcTimingElement0 + "]", iOException0);
            this.bCk();
        }

        @Override  // com.google.android.exoplayer.dash.mpd.UtcTimingElementResolver$UtcTimingCallback
        public void onTimestampResolved(UtcTimingElement utcTimingElement0, long v) {
        }
    }

    private static final int SECURITY_LEVEL_UNKNOWN;
    private static final String TAG;
    private final Context context;
    private final MediaDrmCallback glA;
    private AsyncRendererBuilder glB;
    private static final int glt;
    private static final int glu;
    private static final int glv;
    private static final int glw;
    private static final int glx;
    private static final int gly;
    private static final int glz;
    private final String url;
    private final String userAgent;

    public DashRendererBuilder(Context context0, String s, String s1, MediaDrmCallback mediaDrmCallback0) {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$RendererBuilder
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DemoPlayer demoPlayer0) {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$RendererBuilder
    public void cancel() {
    }
}

