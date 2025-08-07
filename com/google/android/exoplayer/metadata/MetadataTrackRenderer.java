package com.google.android.exoplayer.metadata;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer.ExoPlaybackException;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.MediaFormatHolder;
import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.SampleSourceTrackRenderer;
import java.io.IOException;

public final class MetadataTrackRenderer extends SampleSourceTrackRenderer implements Handler.Callback {
    public interface MetadataRenderer {
        void onMetadata(Object arg1);
    }

    private static final int MSG_INVOKE_RENDERER;
    private final MediaFormatHolder formatHolder;
    private boolean inputStreamEnded;
    private final Handler metadataHandler;
    private final MetadataParser metadataParser;
    private final MetadataRenderer metadataRenderer;
    private Object pendingMetadata;
    private long pendingMetadataTimestamp;
    private final SampleHolder sampleHolder;

    public MetadataTrackRenderer(SampleSource sampleSource0, MetadataParser metadataParser0, MetadataRenderer metadataTrackRenderer$MetadataRenderer0, Looper looper0) {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void doSomeWork(long v, long v1, boolean z) throws ExoPlaybackException {
        if(!this.inputStreamEnded && this.pendingMetadata == null) {
            this.sampleHolder.clearData();
            int v2 = this.readSource(v, this.formatHolder, this.sampleHolder);
            if(v2 == -3) {
                this.pendingMetadataTimestamp = this.sampleHolder.timeUs;
                try {
                    byte[] arr_b = this.sampleHolder.data.array();
                    this.pendingMetadata = this.metadataParser.parse(arr_b, this.sampleHolder.size);
                }
                catch(IOException iOException0) {
                    throw new ExoPlaybackException(iOException0);
                }
            }
            else if(v2 == -1) {
                this.inputStreamEnded = true;
            }
        }
        Object object0 = this.pendingMetadata;
        if(object0 != null && this.pendingMetadataTimestamp <= v) {
            this.invokeRenderer(object0);
            this.pendingMetadata = null;
        }
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public long getBufferedPositionUs() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public boolean handlesTrack(MediaFormat mediaFormat0) {
    }

    private void invokeRenderer(Object object0) {
    }

    private void invokeRendererInternal(Object object0) {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    public boolean isEnded() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    public boolean isReady() {
        return true;
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void onDisabled() throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    public void onDiscontinuity(long v) {
    }
}

