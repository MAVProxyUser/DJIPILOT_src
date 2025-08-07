package com.dji.industry.pilot.playback.util.player;

import android.media.MediaCodec.CryptoException;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.google.android.exoplayer.CodecCounters;
import com.google.android.exoplayer.ExoPlaybackException;
import com.google.android.exoplayer.ExoPlayer.Listener;
import com.google.android.exoplayer.ExoPlayer;
import com.google.android.exoplayer.MediaCodecAudioTrackRenderer.EventListener;
import com.google.android.exoplayer.MediaCodecTrackRenderer.DecoderInitializationException;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.TimeRange;
import com.google.android.exoplayer.TrackRenderer;
import com.google.android.exoplayer.audio.AudioTrack.InitializationException;
import com.google.android.exoplayer.audio.AudioTrack.WriteException;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.metadata.MetadataTrackRenderer.MetadataRenderer;
import com.google.android.exoplayer.text.TextRenderer;
import com.google.android.exoplayer.upstream.BandwidthMeter;
import com.google.android.exoplayer.util.DebugTextViewHelper.Provider;
import com.google.android.exoplayer.util.PlayerControl;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class DemoPlayer implements Listener, EventListener, com.google.android.exoplayer.MediaCodecVideoTrackRenderer.EventListener, com.google.android.exoplayer.SingleSampleSource.EventListener, com.google.android.exoplayer.chunk.ChunkSampleSource.EventListener, com.google.android.exoplayer.dash.DashChunkSource.EventListener, com.google.android.exoplayer.drm.StreamingDrmSessionManager.EventListener, com.google.android.exoplayer.extractor.ExtractorSampleSource.EventListener, com.google.android.exoplayer.hls.HlsSampleSource.EventListener, MetadataRenderer, TextRenderer, com.google.android.exoplayer.upstream.BandwidthMeter.EventListener, Provider {
    public interface CaptionListener {
        void onCues(List arg1);
    }

    public interface Id3MetadataListener {
        void bA(List arg1);
    }

    public interface InfoListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Format arg1, int arg2, long arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Format arg1, int arg2, long arg3);

        void onAvailableRangeChanged(int arg1, TimeRange arg2);

        void onBandwidthSample(int arg1, long arg2, long arg3);

        void onDecoderInitialized(String arg1, long arg2, long arg3);

        void onDroppedFrames(int arg1, long arg2);

        void onLoadCompleted(int arg1, long arg2, int arg3, int arg4, Format arg5, long arg6, long arg7, long arg8, long arg9);

        void onLoadStarted(int arg1, long arg2, int arg3, int arg4, Format arg5, long arg6, long arg7);
    }

    public interface InternalErrorListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwww(Exception arg1);

        void onAudioTrackInitializationError(InitializationException arg1);

        void onAudioTrackUnderrun(int arg1, long arg2, long arg3);

        void onAudioTrackWriteError(WriteException arg1);

        void onCryptoError(MediaCodec.CryptoException arg1);

        void onDecoderInitializationError(DecoderInitializationException arg1);

        void onDrmSessionManagerError(Exception arg1);

        void onLoadError(int arg1, IOException arg2);
    }

    public interface com.dji.industry.pilot.playback.util.player.DemoPlayer.Listener {
        void Wwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, int arg2);

        void onError(Exception arg1);

        void onVideoSizeChanged(int arg1, int arg2, int arg3, float arg4);
    }

    public interface RendererBuilder {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DemoPlayer arg1);

        void cancel();
    }

    public static final int STATE_BUFFERING;
    public static final int STATE_ENDED;
    public static final int STATE_IDLE;
    public static final int STATE_PREPARING;
    public static final int STATE_READY;
    public static final int TRACK_DEFAULT;
    public static final int TRACK_DISABLED;
    public static final int TYPE_AUDIO;
    public static final int TYPE_TEXT;
    public static final int TYPE_VIDEO;
    private BandwidthMeter bandwidthMeter;
    private CodecCounters codecCounters;
    public static final int glF;
    public static final int glG;
    private static final int glH;
    private static final int glI;
    private static final int glJ;
    private final RendererBuilder glK;
    private final ExoPlayer glL;
    private final PlayerControl glM;
    private int glN;
    private int glO;
    private boolean glP;
    private TrackRenderer glQ;
    private Format glR;
    private int glS;
    private boolean glT;
    private CaptionListener glU;
    private Id3MetadataListener glV;
    private InternalErrorListener glW;
    private InfoListener glX;
    private final CopyOnWriteArrayList listeners;
    private final Handler mainHandler;
    private Surface surface;

    public DemoPlayer(RendererBuilder demoPlayer$RendererBuilder0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.dji.industry.pilot.playback.util.player.DemoPlayer.Listener demoPlayer$Listener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CaptionListener demoPlayer$CaptionListener0) {
        this.glU = demoPlayer$CaptionListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Id3MetadataListener demoPlayer$Id3MetadataListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoListener demoPlayer$InfoListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InternalErrorListener demoPlayer$InternalErrorListener0) {
        this.glW = demoPlayer$InternalErrorListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.dji.industry.pilot.playback.util.player.DemoPlayer.Listener demoPlayer$Listener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackRenderer[] arr_trackRenderer, BandwidthMeter bandwidthMeter0) {
    }

    public PlayerControl bCl() {
        return this.glM;
    }

    public void bCm() {
    }

    public boolean bCn() {
    }

    private void bCo() {
    }

    public void cj(List list0) {
    }

    @Override  // com.google.android.exoplayer.util.DebugTextViewHelper$Provider
    public BandwidthMeter getBandwidthMeter() {
        return this.bandwidthMeter;
    }

    public int getBufferedPercentage() {
    }

    @Override  // com.google.android.exoplayer.util.DebugTextViewHelper$Provider
    public CodecCounters getCodecCounters() {
    }

    @Override  // com.google.android.exoplayer.util.DebugTextViewHelper$Provider
    public long getCurrentPosition() {
    }

    public long getDuration() {
    }

    @Override  // com.google.android.exoplayer.util.DebugTextViewHelper$Provider
    public Format getFormat() {
    }

    Handler getMainHandler() {
    }

    public boolean getPlayWhenReady() {
    }

    Looper getPlaybackLooper() {
    }

    public int getPlaybackState() {
        if(this.glN == 2) {
            return 2;
        }
        int v = this.glL.getPlaybackState();
        return this.glN != 3 || v != 1 ? v : 2;
    }

    public int getSelectedTrack(int v) {
        return this.glL.getSelectedTrack(v);
    }

    public Surface getSurface() {
    }

    public int getTrackCount(int v) {
    }

    public MediaFormat getTrackFormat(int v, int v1) {
        return this.glL.getTrackFormat(v, v1);
    }

    public void ks(boolean z) {
    }

    private void kt(boolean z) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecAudioTrackRenderer$EventListener
    public void onAudioTrackInitializationError(InitializationException audioTrack$InitializationException0) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecAudioTrackRenderer$EventListener
    public void onAudioTrackUnderrun(int v, long v1, long v2) {
        InternalErrorListener demoPlayer$InternalErrorListener0 = this.glW;
        if(demoPlayer$InternalErrorListener0 != null) {
            demoPlayer$InternalErrorListener0.onAudioTrackUnderrun(v, v1, v2);
        }
    }

    @Override  // com.google.android.exoplayer.MediaCodecAudioTrackRenderer$EventListener
    public void onAudioTrackWriteError(WriteException audioTrack$WriteException0) {
    }

    @Override  // com.google.android.exoplayer.dash.DashChunkSource$EventListener
    public void onAvailableRangeChanged(int v, TimeRange timeRange0) {
    }

    @Override  // com.google.android.exoplayer.upstream.BandwidthMeter$EventListener
    public void onBandwidthSample(int v, long v1, long v2) {
        InfoListener demoPlayer$InfoListener0 = this.glX;
        if(demoPlayer$InfoListener0 != null) {
            demoPlayer$InfoListener0.onBandwidthSample(v, v1, v2);
        }
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer$EventListener
    public void onCryptoError(MediaCodec.CryptoException mediaCodec$CryptoException0) {
    }

    @Override  // com.google.android.exoplayer.text.TextRenderer
    public void onCues(List list0) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer$EventListener
    public void onDecoderInitializationError(DecoderInitializationException mediaCodecTrackRenderer$DecoderInitializationException0) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer$EventListener
    public void onDecoderInitialized(String s, long v, long v1) {
    }

    @Override  // com.google.android.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onDownstreamFormatChanged(int v, Format format0, int v1, long v2) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecVideoTrackRenderer$EventListener
    public void onDrawnToSurface(Surface surface0) {
    }

    @Override  // com.google.android.exoplayer.drm.StreamingDrmSessionManager$EventListener
    public void onDrmKeysLoaded() {
    }

    @Override  // com.google.android.exoplayer.drm.StreamingDrmSessionManager$EventListener
    public void onDrmSessionManagerError(Exception exception0) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecVideoTrackRenderer$EventListener
    public void onDroppedFrames(int v, long v1) {
    }

    @Override  // com.google.android.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onLoadCanceled(int v, long v1) {
    }

    @Override  // com.google.android.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onLoadCompleted(int v, long v1, int v2, int v3, Format format0, long v4, long v5, long v6, long v7) {
        InfoListener demoPlayer$InfoListener0 = this.glX;
        if(demoPlayer$InfoListener0 != null) {
            demoPlayer$InfoListener0.onLoadCompleted(v, v1, v2, v3, format0, v4, v5, v6, v7);
        }
    }

    @Override  // com.google.android.exoplayer.SingleSampleSource$EventListener, com.google.android.exoplayer.extractor.ExtractorSampleSource$EventListener, com.google.android.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onLoadError(int v, IOException iOException0) {
    }

    @Override  // com.google.android.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onLoadStarted(int v, long v1, int v2, int v3, Format format0, long v4, long v5) {
    }

    @Override  // com.google.android.exoplayer.metadata.MetadataTrackRenderer$MetadataRenderer
    public void onMetadata(Object object0) {
        this.cj(((List)object0));
    }

    @Override  // com.google.android.exoplayer.ExoPlayer$Listener
    public void onPlayWhenReadyCommitted() {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer$Listener
    public void onPlayerError(ExoPlaybackException exoPlaybackException0) {
    }

    @Override  // com.google.android.exoplayer.ExoPlayer$Listener
    public void onPlayerStateChanged(boolean z, int v) {
    }

    @Override  // com.google.android.exoplayer.chunk.BaseChunkSampleSourceEventListener
    public void onUpstreamDiscarded(int v, long v1, long v2) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecVideoTrackRenderer$EventListener
    public void onVideoSizeChanged(int v, int v1, int v2, float f) {
    }

    public void prepare() {
    }

    public void release() {
    }

    public void seekTo(long v) {
    }

    public void setPlayWhenReady(boolean z) {
    }

    public void setSelectedTrack(int v, int v1) {
    }

    public void setSurface(Surface surface0) {
    }
}

