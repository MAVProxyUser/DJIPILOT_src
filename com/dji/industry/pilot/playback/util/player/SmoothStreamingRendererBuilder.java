package com.dji.industry.pilot.playback.util.player;

import android.content.Context;
import com.google.android.exoplayer.drm.MediaDrmCallback;
import com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifest;
import com.google.android.exoplayer.util.ManifestFetcher.ManifestCallback;
import com.google.android.exoplayer.util.ManifestFetcher;
import java.io.IOException;

public class SmoothStreamingRendererBuilder implements RendererBuilder {
    static final class AsyncRendererBuilder implements ManifestCallback {
        private boolean canceled;
        private final Context context;
        private final DemoPlayer gdn;
        private final MediaDrmCallback glA;
        private final ManifestFetcher manifestFetcher;
        private final String userAgent;

        public AsyncRendererBuilder(Context context0, String s, String s1, MediaDrmCallback mediaDrmCallback0, DemoPlayer demoPlayer0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmoothStreamingManifest smoothStreamingManifest0) {
        }

        public void cancel() {
        }

        public void init() {
        }

        @Override  // com.google.android.exoplayer.util.ManifestFetcher$ManifestCallback
        public void onSingleManifest(Object object0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SmoothStreamingManifest)object0));
        }

        @Override  // com.google.android.exoplayer.util.ManifestFetcher$ManifestCallback
        public void onSingleManifestError(IOException iOException0) {
        }
    }

    private final Context context;
    private final MediaDrmCallback glA;
    private static final int glt;
    private static final int glu;
    private static final int glv;
    private static final int glw;
    private static final int glx;
    private AsyncRendererBuilder gmc;
    private final String url;
    private final String userAgent;

    public SmoothStreamingRendererBuilder(Context context0, String s, String s1, MediaDrmCallback mediaDrmCallback0) {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$RendererBuilder
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DemoPlayer demoPlayer0) {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$RendererBuilder
    public void cancel() {
        AsyncRendererBuilder smoothStreamingRendererBuilder$AsyncRendererBuilder0 = this.gmc;
        if(smoothStreamingRendererBuilder$AsyncRendererBuilder0 != null) {
            smoothStreamingRendererBuilder$AsyncRendererBuilder0.cancel();
            this.gmc = null;
        }
    }
}

