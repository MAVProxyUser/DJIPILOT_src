package com.google.android.exoplayer;

import android.content.Context;
import android.media.MediaExtractor;
import android.net.Uri;
import com.google.android.exoplayer.drm.DrmInitData.Mapped;
import com.google.android.exoplayer.drm.DrmInitData.SchemeInitData;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer.util.Assertions;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

public final class FrameworkSampleSource implements SampleSourceReader, SampleSource {
    private static final int ALLOWED_FLAGS_MASK;
    private static final int TRACK_STATE_DISABLED;
    private static final int TRACK_STATE_ENABLED;
    private static final int TRACK_STATE_FORMAT_SENT;
    private final Context context;
    private MediaExtractor extractor;
    private final FileDescriptor fileDescriptor;
    private final long fileDescriptorLength;
    private final long fileDescriptorOffset;
    private final Map headers;
    private long lastSeekPositionUs;
    private boolean[] pendingDiscontinuities;
    private long pendingSeekPositionUs;
    private IOException preparationError;
    private boolean prepared;
    private int remainingReleaseCount;
    private MediaFormat[] trackFormats;
    private int[] trackStates;
    private final Uri uri;

    public FrameworkSampleSource(Context context0, Uri uri0, Map map0) {
    }

    public FrameworkSampleSource(FileDescriptor fileDescriptor0, long v, long v1) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public boolean continueBuffering(int v, long v1) {
    }

    private static MediaFormat createMediaFormat(android.media.MediaFormat mediaFormat0) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void disable(int v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void enable(int v, long v1) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public long getBufferedPositionUs() {
        Assertions.checkState(this.prepared);
        long v = this.extractor.getCachedDuration();
        if(v == -1L) {
            return -1L;
        }
        long v1 = this.extractor.getSampleTime();
        return v1 == -1L ? -3L : v + v1;
    }

    private DrmInitData getDrmInitDataV18() {
        Map map0 = this.extractor.getPsshInfo();
        if(map0 != null && !map0.isEmpty()) {
            DrmInitData drmInitData0 = new Mapped();
            for(Object object0: map0.keySet()) {
                ((Mapped)drmInitData0).put(((UUID)object0), new SchemeInitData("video/mp4", PsshAtomUtil.buildPsshAtom(((UUID)object0), ((byte[])map0.get(((UUID)object0))))));
            }
            return drmInitData0;
        }
        return null;
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public MediaFormat getFormat(int v) {
    }

    private static final int getOptionalIntegerV16(android.media.MediaFormat mediaFormat0, String s) {
    }

    private static final String getOptionalStringV16(android.media.MediaFormat mediaFormat0, String s) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public int getTrackCount() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void maybeThrowError() throws IOException {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public boolean prepare(long v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public int readData(int v, long v1, MediaFormatHolder mediaFormatHolder0, SampleHolder sampleHolder0) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public long readDiscontinuity(int v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource
    public SampleSourceReader register() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void release() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void seekToUs(long v) {
        Assertions.checkState(this.prepared);
        this.seekToUsInternal(v, false);
    }

    private void seekToUsInternal(long v, boolean z) {
    }
}

