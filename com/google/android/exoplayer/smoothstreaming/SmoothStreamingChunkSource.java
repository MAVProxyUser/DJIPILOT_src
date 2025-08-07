package com.google.android.exoplayer.smoothstreaming;

import android.net.Uri;
import android.util.Base64;
import android.util.SparseArray;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.chunk.Chunk;
import com.google.android.exoplayer.chunk.ChunkExtractorWrapper;
import com.google.android.exoplayer.chunk.ChunkOperationHolder;
import com.google.android.exoplayer.chunk.ChunkSource;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.chunk.FormatEvaluator.Evaluation;
import com.google.android.exoplayer.chunk.FormatEvaluator;
import com.google.android.exoplayer.chunk.MediaChunk;
import com.google.android.exoplayer.drm.DrmInitData.Mapped;
import com.google.android.exoplayer.drm.DrmInitData.SchemeInitData;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.util.ManifestFetcher;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SmoothStreamingChunkSource implements ChunkSource, Output {
    static final class ExposedTrack {
        private final Format[] adaptiveFormats;
        private final int adaptiveMaxHeight;
        private final int adaptiveMaxWidth;
        private final int elementIndex;
        private final Format fixedFormat;
        public final MediaFormat trackFormat;

        public ExposedTrack(MediaFormat mediaFormat0, int v, Format format0) {
        }

        public ExposedTrack(MediaFormat mediaFormat0, int v, Format[] arr_format, int v1, int v2) {
        }

        static int access$000(ExposedTrack smoothStreamingChunkSource$ExposedTrack0) {
        }

        static Format[] access$100(ExposedTrack smoothStreamingChunkSource$ExposedTrack0) {
        }

        static Format access$200(ExposedTrack smoothStreamingChunkSource$ExposedTrack0) {
        }

        static int access$300(ExposedTrack smoothStreamingChunkSource$ExposedTrack0) {
        }

        static int access$400(ExposedTrack smoothStreamingChunkSource$ExposedTrack0) {
        }

        public boolean isAdaptive() {
            return this.adaptiveFormats != null;
        }
    }

    private static final int INITIALIZATION_VECTOR_SIZE;
    private static final int MINIMUM_MANIFEST_REFRESH_PERIOD_MS;
    private final FormatEvaluator adaptiveFormatEvaluator;
    private SmoothStreamingManifest currentManifest;
    private int currentManifestChunkOffset;
    private final DataSource dataSource;
    private final Mapped drmInitData;
    private ExposedTrack enabledTrack;
    private final Evaluation evaluation;
    private final SparseArray extractorWrappers;
    private IOException fatalError;
    private final boolean live;
    private final long liveEdgeLatencyUs;
    private final ManifestFetcher manifestFetcher;
    private final SparseArray mediaFormats;
    private boolean needManifestRefresh;
    private boolean prepareCalled;
    private final TrackEncryptionBox[] trackEncryptionBoxes;
    private final SmoothStreamingTrackSelector trackSelector;
    private final ArrayList tracks;

    public SmoothStreamingChunkSource(SmoothStreamingManifest smoothStreamingManifest0, SmoothStreamingTrackSelector smoothStreamingTrackSelector0, DataSource dataSource0, FormatEvaluator formatEvaluator0) {
    }

    private SmoothStreamingChunkSource(ManifestFetcher manifestFetcher0, SmoothStreamingManifest smoothStreamingManifest0, SmoothStreamingTrackSelector smoothStreamingTrackSelector0, DataSource dataSource0, FormatEvaluator formatEvaluator0, long v) {
        this.manifestFetcher = manifestFetcher0;
        this.currentManifest = smoothStreamingManifest0;
        this.trackSelector = smoothStreamingTrackSelector0;
        this.dataSource = dataSource0;
        this.adaptiveFormatEvaluator = formatEvaluator0;
        this.liveEdgeLatencyUs = v * 1000L;
        this.evaluation = new Evaluation();
        this.tracks = new ArrayList();
        this.extractorWrappers = new SparseArray();
        this.mediaFormats = new SparseArray();
        this.live = smoothStreamingManifest0.isLive;
        ProtectionElement smoothStreamingManifest$ProtectionElement0 = smoothStreamingManifest0.protectionElement;
        if(smoothStreamingManifest$ProtectionElement0 != null) {
            byte[] arr_b = SmoothStreamingChunkSource.getProtectionElementKeyId(smoothStreamingManifest$ProtectionElement0.data);
            this.trackEncryptionBoxes = new TrackEncryptionBox[1];
            this.trackEncryptionBoxes[0] = new TrackEncryptionBox(true, 8, arr_b);
            this.drmInitData = new Mapped();
            SchemeInitData drmInitData$SchemeInitData0 = new SchemeInitData("video/mp4", smoothStreamingManifest$ProtectionElement0.data);
            this.drmInitData.put(smoothStreamingManifest$ProtectionElement0.uuid, drmInitData$SchemeInitData0);
            return;
        }
        this.trackEncryptionBoxes = null;
        this.drmInitData = null;
    }

    public SmoothStreamingChunkSource(ManifestFetcher manifestFetcher0, SmoothStreamingTrackSelector smoothStreamingTrackSelector0, DataSource dataSource0, FormatEvaluator formatEvaluator0, long v) {
    }

    @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingTrackSelector$Output
    public void adaptiveTrack(SmoothStreamingManifest smoothStreamingManifest0, int v, int[] arr_v) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void continueBuffering(long v) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void disable(List list0) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void enable(int v) {
        this.enabledTrack = (ExposedTrack)this.tracks.get(v);
        if(this.enabledTrack.isAdaptive()) {
            this.adaptiveFormatEvaluator.enable();
        }
        ManifestFetcher manifestFetcher0 = this.manifestFetcher;
        if(manifestFetcher0 != null) {
            manifestFetcher0.enable();
        }
    }

    @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingTrackSelector$Output
    public void fixedTrack(SmoothStreamingManifest smoothStreamingManifest0, int v, int v1) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public final void getChunkOperation(List list0, long v, ChunkOperationHolder chunkOperationHolder0) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public final MediaFormat getFormat(int v) {
    }

    private static long getLiveSeekPosition(SmoothStreamingManifest smoothStreamingManifest0, long v) {
    }

    private static int getManifestTrackIndex(StreamElement smoothStreamingManifest$StreamElement0, Format format0) {
    }

    private static int getManifestTrackKey(int v, int v1) {
    }

    private static byte[] getProtectionElementKeyId(byte[] arr_b) {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v < arr_b.length; v += 2) {
            stringBuilder0.append(((char)arr_b[v]));
        }
        String s = stringBuilder0.toString();
        byte[] arr_b1 = Base64.decode(s.substring(s.indexOf("<KID>") + 5, s.indexOf("</KID>")), 0);
        SmoothStreamingChunkSource.swap(arr_b1, 0, 3);
        SmoothStreamingChunkSource.swap(arr_b1, 1, 2);
        SmoothStreamingChunkSource.swap(arr_b1, 4, 5);
        SmoothStreamingChunkSource.swap(arr_b1, 6, 7);
        return arr_b1;
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public int getTrackCount() {
    }

    private MediaFormat initManifestTrack(SmoothStreamingManifest smoothStreamingManifest0, int v, int v1) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void maybeThrowError() throws IOException {
    }

    private static MediaChunk newMediaChunk(Format format0, Uri uri0, String s, ChunkExtractorWrapper chunkExtractorWrapper0, DrmInitData drmInitData0, DataSource dataSource0, int v, long v1, long v2, int v3, MediaFormat mediaFormat0, int v4, int v5) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void onChunkLoadCompleted(Chunk chunk0) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void onChunkLoadError(Chunk chunk0, Exception exception0) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public boolean prepare() {
    }

    private static void swap(byte[] arr_b, int v, int v1) {
    }
}

