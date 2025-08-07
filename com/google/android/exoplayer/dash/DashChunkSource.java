package com.google.android.exoplayer.dash;

import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.exoplayer.BehindLiveWindowException;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.TimeRange;
import com.google.android.exoplayer.chunk.Chunk;
import com.google.android.exoplayer.chunk.ChunkExtractorWrapper;
import com.google.android.exoplayer.chunk.ChunkOperationHolder;
import com.google.android.exoplayer.chunk.ChunkSource;
import com.google.android.exoplayer.chunk.ContainerMediaChunk;
import com.google.android.exoplayer.chunk.Format.DecreasingBandwidthComparator;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.chunk.FormatEvaluator.Evaluation;
import com.google.android.exoplayer.chunk.FormatEvaluator;
import com.google.android.exoplayer.chunk.SingleSampleMediaChunk;
import com.google.android.exoplayer.dash.mpd.AdaptationSet;
import com.google.android.exoplayer.dash.mpd.ContentProtection;
import com.google.android.exoplayer.dash.mpd.MediaPresentationDescription;
import com.google.android.exoplayer.dash.mpd.Period;
import com.google.android.exoplayer.dash.mpd.RangedUri;
import com.google.android.exoplayer.dash.mpd.Representation;
import com.google.android.exoplayer.drm.DrmInitData.Mapped;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import com.google.android.exoplayer.util.Clock;
import com.google.android.exoplayer.util.ManifestFetcher;
import com.google.android.exoplayer.util.MimeTypes;
import com.google.android.exoplayer.util.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class DashChunkSource implements ChunkSource, Output {
    public interface EventListener {
        void onAvailableRangeChanged(int arg1, TimeRange arg2);
    }

    public static final class ExposedTrack {
        private final int adaptationSetIndex;
        private final Format[] adaptiveFormats;
        public final int adaptiveMaxHeight;
        public final int adaptiveMaxWidth;
        private final Format fixedFormat;
        public final MediaFormat trackFormat;

        public ExposedTrack(MediaFormat mediaFormat0, int v, Format format0) {
        }

        public ExposedTrack(MediaFormat mediaFormat0, int v, Format[] arr_format, int v1, int v2) {
        }

        static Format[] access$000(ExposedTrack dashChunkSource$ExposedTrack0) {
        }

        static Format access$100(ExposedTrack dashChunkSource$ExposedTrack0) {
        }

        public boolean isAdaptive() {
        }
    }

    public static class NoAdaptationSetException extends IOException {
        public NoAdaptationSetException(String s) {
        }
    }

    public static final class PeriodHolder {
        private long availableEndTimeUs;
        private long availableStartTimeUs;
        private DrmInitData drmInitData;
        private boolean indexIsExplicit;
        private boolean indexIsUnbounded;
        public final int localIndex;
        public final HashMap representationHolders;
        private final int[] representationIndices;
        public final long startTimeUs;

        public PeriodHolder(int v, MediaPresentationDescription mediaPresentationDescription0, int v1, ExposedTrack dashChunkSource$ExposedTrack0) {
            int[] arr_v3;
            this.localIndex = v;
            Period period0 = mediaPresentationDescription0.getPeriod(v1);
            long v2 = PeriodHolder.getPeriodDurationUs(mediaPresentationDescription0, v1);
            AdaptationSet adaptationSet0 = (AdaptationSet)period0.adaptationSets.get(dashChunkSource$ExposedTrack0.adaptationSetIndex);
            List list0 = adaptationSet0.representations;
            this.startTimeUs = period0.startMs * 1000L;
            this.drmInitData = PeriodHolder.getDrmInitData(adaptationSet0);
            if(dashChunkSource$ExposedTrack0.isAdaptive()) {
                Format[] arr_format = ExposedTrack.access$000(dashChunkSource$ExposedTrack0);
                int v3 = arr_format.length;
                int[] arr_v1 = new int[v3];
                this.representationIndices = arr_v1;
                for(int v4 = 0; true; ++v4) {
                    Format[] arr_format1 = ExposedTrack.access$000(dashChunkSource$ExposedTrack0);
                    int v5 = arr_format1.length;
                    if(v4 >= v5) {
                        break;
                    }
                    int[] arr_v2 = this.representationIndices;
                    Format[] arr_format2 = ExposedTrack.access$000(dashChunkSource$ExposedTrack0);
                    Format format0 = arr_format2[v4];
                    String s = format0.id;
                    int v6 = PeriodHolder.getRepresentationIndex(list0, s);
                    arr_v2[v4] = v6;
                }
            }
            else {
                int[] arr_v = new int[1];
                arr_v[0] = PeriodHolder.getRepresentationIndex(list0, ExposedTrack.access$100(dashChunkSource$ExposedTrack0).id);
                this.representationIndices = arr_v;
            }
            HashMap hashMap0 = new HashMap();
            this.representationHolders = hashMap0;
            for(int v7 = 0; true; ++v7) {
                arr_v3 = this.representationIndices;
                int v8 = arr_v3.length;
                if(v7 >= v8) {
                    break;
                }
                int v9 = arr_v3[v7];
                Object object0 = list0.get(v9);
                Representation representation0 = (Representation)object0;
                long v10 = this.startTimeUs;
                long v11 = v2;
                Representation representation1 = representation0;
                RepresentationHolder dashChunkSource$RepresentationHolder0 = new RepresentationHolder(v10, v11, representation1);
                RepresentationHolder dashChunkSource$RepresentationHolder1 = dashChunkSource$RepresentationHolder0;
                HashMap hashMap1 = this.representationHolders;
                Format format1 = representation0.format;
                String s1 = format1.id;
                hashMap1.put(s1, dashChunkSource$RepresentationHolder1);
            }
            int v12 = arr_v3[0];
            Object object1 = list0.get(v12);
            Representation representation2 = (Representation)object1;
            this.updateRepresentationIndependentProperties(v2, representation2);
        }

        static DrmInitData access$200(PeriodHolder dashChunkSource$PeriodHolder0) {
            return dashChunkSource$PeriodHolder0.drmInitData;
        }

        static DrmInitData access$202(PeriodHolder dashChunkSource$PeriodHolder0, DrmInitData drmInitData0) {
        }

        public long getAvailableEndTimeUs() {
        }

        public long getAvailableStartTimeUs() {
        }

        private static DrmInitData getDrmInitData(AdaptationSet adaptationSet0) {
            DrmInitData drmInitData0 = null;
            if(adaptationSet0.contentProtections.isEmpty()) {
                return null;
            }
            for(int v = 0; v < adaptationSet0.contentProtections.size(); ++v) {
                ContentProtection contentProtection0 = (ContentProtection)adaptationSet0.contentProtections.get(v);
                if(contentProtection0.uuid != null && contentProtection0.data != null) {
                    if(drmInitData0 == null) {
                        drmInitData0 = new Mapped();
                    }
                    ((Mapped)drmInitData0).put(contentProtection0.uuid, contentProtection0.data);
                }
            }
            return drmInitData0;
        }

        public DrmInitData getDrmInitData() {
        }

        private static long getPeriodDurationUs(MediaPresentationDescription mediaPresentationDescription0, int v) {
        }

        private static int getRepresentationIndex(List list0, String s) {
        }

        public boolean isIndexExplicit() {
            return this.indexIsExplicit;
        }

        public boolean isIndexUnbounded() {
        }

        public void updatePeriod(MediaPresentationDescription mediaPresentationDescription0, int v, ExposedTrack dashChunkSource$ExposedTrack0) throws BehindLiveWindowException {
            int[] arr_v;
            Period period0 = mediaPresentationDescription0.getPeriod(v);
            long v1 = PeriodHolder.getPeriodDurationUs(mediaPresentationDescription0, v);
            int v2 = dashChunkSource$ExposedTrack0.adaptationSetIndex;
            List list0 = ((AdaptationSet)period0.adaptationSets.get(v2)).representations;
            for(int v3 = 0; true; ++v3) {
                arr_v = this.representationIndices;
                if(v3 >= arr_v.length) {
                    break;
                }
                Representation representation0 = (Representation)list0.get(arr_v[v3]);
                ((RepresentationHolder)this.representationHolders.get(representation0.format.id)).updateRepresentation(v1, representation0);
            }
            this.updateRepresentationIndependentProperties(v1, ((Representation)list0.get(arr_v[0])));
        }

        private void updateRepresentationIndependentProperties(long v, Representation representation0) {
        }
    }

    public static final class RepresentationHolder {
        public final ChunkExtractorWrapper extractorWrapper;
        public MediaFormat mediaFormat;
        public final boolean mimeTypeIsRawText;
        private long periodDurationUs;
        private final long periodStartTimeUs;
        public Representation representation;
        public DashSegmentIndex segmentIndex;
        private int segmentNumShift;

        public RepresentationHolder(long v, long v1, Representation representation0) {
        }

        public int getFirstAvailableSegmentNum() {
        }

        public int getLastSegmentNum() {
            return this.segmentIndex.getLastSegmentNum(this.periodDurationUs);
        }

        public long getSegmentEndTimeUs(int v) {
        }

        public int getSegmentNum(long v) {
            return this.segmentIndex.getSegmentNum(v - this.periodStartTimeUs, this.periodDurationUs) + this.segmentNumShift;
        }

        public long getSegmentStartTimeUs(int v) {
        }

        public RangedUri getSegmentUrl(int v) {
            return this.segmentIndex.getSegmentUrl(v - this.segmentNumShift);
        }

        public boolean isBeyondLastSegment(int v) {
        }

        public void updateRepresentation(long v, Representation representation0) throws BehindLiveWindowException {
        }
    }

    private static final String TAG;
    private final FormatEvaluator adaptiveFormatEvaluator;
    private TimeRange availableRange;
    private final long[] availableRangeValues;
    private MediaPresentationDescription currentManifest;
    private final DataSource dataSource;
    private final long elapsedRealtimeOffsetUs;
    private ExposedTrack enabledTrack;
    private final Evaluation evaluation;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private final int eventSourceId;
    private IOException fatalError;
    private boolean lastChunkWasInitialization;
    private final boolean live;
    private final long liveEdgeLatencyUs;
    private final ManifestFetcher manifestFetcher;
    private int nextPeriodHolderIndex;
    private final SparseArray periodHolders;
    private boolean prepareCalled;
    private MediaPresentationDescription processedManifest;
    private boolean startAtLiveEdge;
    private final Clock systemClock;
    private final DashTrackSelector trackSelector;
    private final ArrayList tracks;

    public DashChunkSource(DashTrackSelector dashTrackSelector0, DataSource dataSource0, FormatEvaluator formatEvaluator0, long v, int v1, List list0) {
    }

    public DashChunkSource(DashTrackSelector dashTrackSelector0, DataSource dataSource0, FormatEvaluator formatEvaluator0, long v, int v1, Representation[] arr_representation) {
    }

    public DashChunkSource(MediaPresentationDescription mediaPresentationDescription0, DashTrackSelector dashTrackSelector0, DataSource dataSource0, FormatEvaluator formatEvaluator0) {
        this(null, mediaPresentationDescription0, dashTrackSelector0, dataSource0, formatEvaluator0, new SystemClock(), 0L, 0L, false, null, null, 0);
    }

    public DashChunkSource(ManifestFetcher manifestFetcher0, DashTrackSelector dashTrackSelector0, DataSource dataSource0, FormatEvaluator formatEvaluator0, long v, long v1, Handler handler0, EventListener dashChunkSource$EventListener0, int v2) {
        this(manifestFetcher0, ((MediaPresentationDescription)manifestFetcher0.getManifest()), dashTrackSelector0, dataSource0, formatEvaluator0, new SystemClock(), v * 1000L, v1 * 1000L, true, handler0, dashChunkSource$EventListener0, v2);
    }

    public DashChunkSource(ManifestFetcher manifestFetcher0, DashTrackSelector dashTrackSelector0, DataSource dataSource0, FormatEvaluator formatEvaluator0, long v, long v1, boolean z, Handler handler0, EventListener dashChunkSource$EventListener0, int v2) {
    }

    DashChunkSource(ManifestFetcher manifestFetcher0, MediaPresentationDescription mediaPresentationDescription0, DashTrackSelector dashTrackSelector0, DataSource dataSource0, FormatEvaluator formatEvaluator0, Clock clock0, long v, long v1, boolean z, Handler handler0, EventListener dashChunkSource$EventListener0, int v2) {
    }

    static int access$300(DashChunkSource dashChunkSource0) {
        return dashChunkSource0.eventSourceId;
    }

    static EventListener access$400(DashChunkSource dashChunkSource0) {
    }

    @Override  // com.google.android.exoplayer.dash.DashTrackSelector$Output
    public void adaptiveTrack(MediaPresentationDescription mediaPresentationDescription0, int v, int v1, int[] arr_v) {
        if(this.adaptiveFormatEvaluator == null) {
            Log.w("DashChunkSource", "Skipping adaptive track (missing format evaluator)");
            return;
        }
        AdaptationSet adaptationSet0 = (AdaptationSet)mediaPresentationDescription0.getPeriod(v).adaptationSets.get(v1);
        Format[] arr_format = new Format[arr_v.length];
        Format format0 = null;
        int v3 = 0;
        int v4 = 0;
        for(int v2 = 0; v2 < arr_format.length; ++v2) {
            Format format1 = ((Representation)adaptationSet0.representations.get(arr_v[v2])).format;
            if(format0 == null || format1.height > v3) {
                format0 = format1;
            }
            v4 = Math.max(v4, format1.width);
            v3 = Math.max(v3, format1.height);
            arr_format[v2] = format1;
        }
        Arrays.sort(arr_format, new DecreasingBandwidthComparator());
        long v5 = this.live ? -1L : mediaPresentationDescription0.duration * 1000L;
        String s = DashChunkSource.getMediaMimeType(format0);
        if(s == null) {
            Log.w("DashChunkSource", "Skipped adaptive track (unknown media mime type)");
            return;
        }
        MediaFormat mediaFormat0 = DashChunkSource.getTrackFormat(adaptationSet0.type, format0, s, v5);
        if(mediaFormat0 == null) {
            Log.w("DashChunkSource", "Skipped adaptive track (unknown media format)");
            return;
        }
        ExposedTrack dashChunkSource$ExposedTrack0 = new ExposedTrack(mediaFormat0.copyAsAdaptive(null), v1, arr_format, v4, v3);
        this.tracks.add(dashChunkSource$ExposedTrack0);
    }

    private static MediaPresentationDescription buildManifest(long v, int v1, List list0) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void continueBuffering(long v) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void disable(List list0) {
        if(this.enabledTrack.isAdaptive()) {
            this.adaptiveFormatEvaluator.disable();
        }
        ManifestFetcher manifestFetcher0 = this.manifestFetcher;
        if(manifestFetcher0 != null) {
            manifestFetcher0.disable();
        }
        this.periodHolders.clear();
        this.evaluation.format = null;
        this.availableRange = null;
        this.fatalError = null;
        this.enabledTrack = null;
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void enable(int v) {
    }

    private PeriodHolder findPeriodHolder(long v) {
    }

    @Override  // com.google.android.exoplayer.dash.DashTrackSelector$Output
    public void fixedTrack(MediaPresentationDescription mediaPresentationDescription0, int v, int v1, int v2) {
    }

    private TimeRange getAvailableRange(long v) {
    }

    TimeRange getAvailableRange() {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public final void getChunkOperation(List list0, long v, ChunkOperationHolder chunkOperationHolder0) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public final MediaFormat getFormat(int v) {
    }

    private static String getMediaMimeType(Format format0) {
        String s = format0.mimeType;
        if(MimeTypes.isAudio(s)) {
            return MimeTypes.getAudioMediaMimeType(format0.codecs);
        }
        if(MimeTypes.isVideo(s)) {
            return MimeTypes.getVideoMediaMimeType(format0.codecs);
        }
        if(DashChunkSource.mimeTypeIsRawText(s)) {
            return s;
        }
        if("application/mp4".equals(s)) {
            if("stpp".equals(format0.codecs)) {
                return "application/ttml+xml";
            }
            return "wvtt".equals(format0.codecs) ? "application/x-mp4vtt" : null;
        }
        return null;
    }

    private long getNowUnixTimeUs() {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public int getTrackCount() {
    }

    private static MediaFormat getTrackFormat(int v, Format format0, String s, long v1) {
    }

    @Override  // com.google.android.exoplayer.chunk.ChunkSource
    public void maybeThrowError() throws IOException {
    }

    static boolean mimeTypeIsRawText(String s) {
    }

    static boolean mimeTypeIsWebm(String s) {
    }

    private Chunk newInitializationChunk(RangedUri rangedUri0, RangedUri rangedUri1, Representation representation0, ChunkExtractorWrapper chunkExtractorWrapper0, DataSource dataSource0, int v, int v1) {
    }

    protected Chunk newMediaChunk(PeriodHolder dashChunkSource$PeriodHolder0, RepresentationHolder dashChunkSource$RepresentationHolder0, DataSource dataSource0, MediaFormat mediaFormat0, ExposedTrack dashChunkSource$ExposedTrack0, int v, int v1) {
        Representation representation0 = dashChunkSource$RepresentationHolder0.representation;
        Format format0 = representation0.format;
        long v2 = dashChunkSource$RepresentationHolder0.getSegmentStartTimeUs(v);
        long v3 = dashChunkSource$RepresentationHolder0.getSegmentEndTimeUs(v);
        RangedUri rangedUri0 = dashChunkSource$RepresentationHolder0.getSegmentUrl(v);
        DataSpec dataSpec0 = new DataSpec(rangedUri0.getUri(), rangedUri0.start, rangedUri0.length, representation0.getCacheKey());
        long v4 = dashChunkSource$PeriodHolder0.startTimeUs - representation0.presentationTimeOffsetUs;
        if(DashChunkSource.mimeTypeIsRawText(format0.mimeType)) {
            return new SingleSampleMediaChunk(dataSource0, dataSpec0, 1, format0, v2, v3, v, dashChunkSource$ExposedTrack0.trackFormat, null, dashChunkSource$PeriodHolder0.localIndex);
        }
        return mediaFormat0 == null ? new ContainerMediaChunk(dataSource0, dataSpec0, v1, format0, v2, v3, v, v4, dashChunkSource$RepresentationHolder0.extractorWrapper, null, dashChunkSource$ExposedTrack0.adaptiveMaxWidth, dashChunkSource$ExposedTrack0.adaptiveMaxHeight, PeriodHolder.access$200(dashChunkSource$PeriodHolder0), false, dashChunkSource$PeriodHolder0.localIndex) : new ContainerMediaChunk(dataSource0, dataSpec0, v1, format0, v2, v3, v, v4, dashChunkSource$RepresentationHolder0.extractorWrapper, mediaFormat0, dashChunkSource$ExposedTrack0.adaptiveMaxWidth, dashChunkSource$ExposedTrack0.adaptiveMaxHeight, PeriodHolder.access$200(dashChunkSource$PeriodHolder0), true, dashChunkSource$PeriodHolder0.localIndex);
    }

    private void notifyAvailableRangeChanged(TimeRange timeRange0) {

        class com.google.android.exoplayer.dash.DashChunkSource.1 implements Runnable {
            final TimeRange val$seekRange;

            com.google.android.exoplayer.dash.DashChunkSource.1(DashChunkSource dashChunkSource0, TimeRange timeRange0) {
            }

            @Override
            public void run() {
            }
        }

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

    private void processManifest(MediaPresentationDescription mediaPresentationDescription0) {
        Period period0 = mediaPresentationDescription0.getPeriod(0);
        while(this.periodHolders.size() > 0 && ((PeriodHolder)this.periodHolders.valueAt(0)).startTimeUs < period0.startMs * 1000L) {
            PeriodHolder dashChunkSource$PeriodHolder0 = (PeriodHolder)this.periodHolders.valueAt(0);
            this.periodHolders.remove(dashChunkSource$PeriodHolder0.localIndex);
        }
        if(this.periodHolders.size() > mediaPresentationDescription0.getPeriodCount()) {
            return;
        }
        try {
            int v = this.periodHolders.size();
            if(v > 0) {
                ((PeriodHolder)this.periodHolders.valueAt(0)).updatePeriod(mediaPresentationDescription0, 0, this.enabledTrack);
                if(v > 1) {
                    ((PeriodHolder)this.periodHolders.valueAt(v - 1)).updatePeriod(mediaPresentationDescription0, v - 1, this.enabledTrack);
                }
            }
        }
        catch(BehindLiveWindowException behindLiveWindowException0) {
            this.fatalError = behindLiveWindowException0;
            return;
        }
        for(int v1 = this.periodHolders.size(); v1 < mediaPresentationDescription0.getPeriodCount(); ++v1) {
            PeriodHolder dashChunkSource$PeriodHolder1 = new PeriodHolder(this.nextPeriodHolderIndex, mediaPresentationDescription0, v1, this.enabledTrack);
            this.periodHolders.put(this.nextPeriodHolderIndex, dashChunkSource$PeriodHolder1);
            ++this.nextPeriodHolderIndex;
        }
        TimeRange timeRange0 = this.getAvailableRange(this.getNowUnixTimeUs());
        if(this.availableRange == null || !this.availableRange.equals(timeRange0)) {
            this.availableRange = timeRange0;
            this.notifyAvailableRangeChanged(this.availableRange);
        }
        this.currentManifest = mediaPresentationDescription0;
    }
}

