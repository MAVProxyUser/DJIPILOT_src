package com.dji.industry.pilot.playback.util.player;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer.DefaultLoadControl;
import com.google.android.exoplayer.MediaCodecAudioTrackRenderer;
import com.google.android.exoplayer.MediaCodecSelector;
import com.google.android.exoplayer.MediaCodecVideoTrackRenderer;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.TrackRenderer;
import com.google.android.exoplayer.audio.AudioCapabilities;
import com.google.android.exoplayer.hls.DefaultHlsTrackSelector;
import com.google.android.exoplayer.hls.HlsChunkSource;
import com.google.android.exoplayer.hls.HlsMasterPlaylist;
import com.google.android.exoplayer.hls.HlsPlaylist;
import com.google.android.exoplayer.hls.HlsSampleSource;
import com.google.android.exoplayer.hls.PtsTimestampAdjusterProvider;
import com.google.android.exoplayer.metadata.MetadataTrackRenderer;
import com.google.android.exoplayer.metadata.id3.Id3Parser;
import com.google.android.exoplayer.text.SubtitleParser;
import com.google.android.exoplayer.text.TextTrackRenderer;
import com.google.android.exoplayer.text.eia608.Eia608TrackRenderer;
import com.google.android.exoplayer.upstream.DefaultAllocator;
import com.google.android.exoplayer.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer.upstream.DefaultUriDataSource;
import com.google.android.exoplayer.util.ManifestFetcher.ManifestCallback;
import com.google.android.exoplayer.util.ManifestFetcher;
import java.io.IOException;

public class HlsRendererBuilder implements RendererBuilder {
    static final class AsyncRendererBuilder implements ManifestCallback {
        private boolean canceled;
        private final Context context;
        private final DemoPlayer gdn;
        private final ManifestFetcher gmb;
        private final String url;
        private final String userAgent;

        public AsyncRendererBuilder(Context context0, String s, String s1, DemoPlayer demoPlayer0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HlsPlaylist hlsPlaylist0) {
            TextTrackRenderer textTrackRenderer0;
            MediaCodecAudioTrackRenderer mediaCodecAudioTrackRenderer0;
            HlsSampleSource hlsSampleSource2;
            DefaultBandwidthMeter defaultBandwidthMeter1;
            int v1;
            int v;
            if(this.canceled) {
                return;
            }
            Handler handler0 = this.gdn.getMainHandler();
            DefaultLoadControl defaultLoadControl0 = new DefaultLoadControl(new DefaultAllocator(0x10000));
            DefaultBandwidthMeter defaultBandwidthMeter0 = new DefaultBandwidthMeter();
            PtsTimestampAdjusterProvider ptsTimestampAdjusterProvider0 = new PtsTimestampAdjusterProvider();
            if((hlsPlaylist0 instanceof HlsMasterPlaylist)) {
                v = ((HlsMasterPlaylist)hlsPlaylist0).audios.isEmpty() ^ 1;
                v1 = ((HlsMasterPlaylist)hlsPlaylist0).subtitles.isEmpty() ^ 1;
            }
            else {
                v = 0;
                v1 = 0;
            }
            DefaultUriDataSource defaultUriDataSource0 = new DefaultUriDataSource(this.context, defaultBandwidthMeter0, this.userAgent);
            DefaultHlsTrackSelector defaultHlsTrackSelector0 = DefaultHlsTrackSelector.newDefaultInstance(this.context);
            HlsSampleSource hlsSampleSource0 = new HlsSampleSource(new HlsChunkSource(true, defaultUriDataSource0, this.url, hlsPlaylist0, defaultHlsTrackSelector0, defaultBandwidthMeter0, ptsTimestampAdjusterProvider0, 1), defaultLoadControl0, 0xFE0000, handler0, this.gdn, 0);
            MediaCodecVideoTrackRenderer mediaCodecVideoTrackRenderer0 = new MediaCodecVideoTrackRenderer(this.context, hlsSampleSource0, MediaCodecSelector.DEFAULT, 1, 5000L, handler0, this.gdn, 50);
            Id3Parser id3Parser0 = new Id3Parser();
            Looper looper0 = handler0.getLooper();
            MetadataTrackRenderer metadataTrackRenderer0 = new MetadataTrackRenderer(hlsSampleSource0, id3Parser0, this.gdn, looper0);
            if(v == 0) {
                defaultBandwidthMeter1 = defaultBandwidthMeter0;
                hlsSampleSource2 = hlsSampleSource0;
                AudioCapabilities audioCapabilities1 = AudioCapabilities.getCapabilities(this.context);
                mediaCodecAudioTrackRenderer0 = new MediaCodecAudioTrackRenderer(hlsSampleSource2, MediaCodecSelector.DEFAULT, null, true, this.gdn.getMainHandler(), this.gdn, audioCapabilities1, 3);
            }
            else {
                DefaultUriDataSource defaultUriDataSource1 = new DefaultUriDataSource(this.context, defaultBandwidthMeter0, this.userAgent);
                DefaultHlsTrackSelector defaultHlsTrackSelector1 = DefaultHlsTrackSelector.newAudioInstance();
                defaultBandwidthMeter1 = defaultBandwidthMeter0;
                HlsSampleSource hlsSampleSource1 = new HlsSampleSource(new HlsChunkSource(false, defaultUriDataSource1, this.url, hlsPlaylist0, defaultHlsTrackSelector1, defaultBandwidthMeter0, ptsTimestampAdjusterProvider0, 1), defaultLoadControl0, 0x360000, handler0, this.gdn, 1);
                SampleSource[] arr_sampleSource = new SampleSource[2];
                hlsSampleSource2 = hlsSampleSource0;
                arr_sampleSource[0] = hlsSampleSource2;
                arr_sampleSource[1] = hlsSampleSource1;
                AudioCapabilities audioCapabilities0 = AudioCapabilities.getCapabilities(this.context);
                mediaCodecAudioTrackRenderer0 = new MediaCodecAudioTrackRenderer(arr_sampleSource, MediaCodecSelector.DEFAULT, null, true, this.gdn.getMainHandler(), this.gdn, audioCapabilities0, 3);
            }
            if(v1 == 0) {
                Looper looper2 = handler0.getLooper();
                textTrackRenderer0 = new Eia608TrackRenderer(hlsSampleSource2, this.gdn, looper2);
            }
            else {
                DefaultUriDataSource defaultUriDataSource2 = new DefaultUriDataSource(this.context, defaultBandwidthMeter1, this.userAgent);
                DefaultHlsTrackSelector defaultHlsTrackSelector2 = DefaultHlsTrackSelector.newSubtitleInstance();
                HlsSampleSource hlsSampleSource3 = new HlsSampleSource(new HlsChunkSource(false, defaultUriDataSource2, this.url, hlsPlaylist0, defaultHlsTrackSelector2, defaultBandwidthMeter1, ptsTimestampAdjusterProvider0, 1), defaultLoadControl0, 0x20000, handler0, this.gdn, 2);
                Looper looper1 = handler0.getLooper();
                textTrackRenderer0 = new TextTrackRenderer(hlsSampleSource3, this.gdn, looper1, new SubtitleParser[0]);
            }
            this.gdn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TrackRenderer[]{mediaCodecVideoTrackRenderer0, mediaCodecAudioTrackRenderer0, textTrackRenderer0, metadataTrackRenderer0}, defaultBandwidthMeter1);
        }

        public void cancel() {
        }

        public void init() {
        }

        @Override  // com.google.android.exoplayer.util.ManifestFetcher$ManifestCallback
        public void onSingleManifest(Object object0) {
        }

        @Override  // com.google.android.exoplayer.util.ManifestFetcher$ManifestCallback
        public void onSingleManifestError(IOException iOException0) {
        }
    }

    private final Context context;
    private static final int glZ;
    private static final int glt;
    private static final int glv;
    private static final int glw;
    private AsyncRendererBuilder gma;
    private final String url;
    private final String userAgent;

    public HlsRendererBuilder(Context context0, String s, String s1) {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$RendererBuilder
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DemoPlayer demoPlayer0) {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$RendererBuilder
    public void cancel() {
        AsyncRendererBuilder hlsRendererBuilder$AsyncRendererBuilder0 = this.gma;
        if(hlsRendererBuilder$AsyncRendererBuilder0 != null) {
            hlsRendererBuilder$AsyncRendererBuilder0.cancel();
            this.gma = null;
        }
    }
}

