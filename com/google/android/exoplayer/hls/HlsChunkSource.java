package com.google.android.exoplayer.hls;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.exoplayer.chunk.BaseChunkSampleSourceEventListener;
import com.google.android.exoplayer.chunk.Chunk;
import com.google.android.exoplayer.chunk.ChunkOperationHolder;
import com.google.android.exoplayer.chunk.DataChunk;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.upstream.BandwidthMeter;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DataSpec;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class HlsChunkSource implements Output {
    static final class EncryptionKeyChunk extends DataChunk {
        public final String iv;
        private byte[] result;
        public final int variantIndex;

        public EncryptionKeyChunk(DataSource dataSource0, DataSpec dataSpec0, byte[] arr_b, String s, int v) {
        }

        @Override  // com.google.android.exoplayer.chunk.DataChunk
        public void consume(byte[] arr_b, int v) throws IOException {
            this.result = Arrays.copyOf(arr_b, v);
        }

        public byte[] getResult() {
        }
    }

    public interface EventListener extends BaseChunkSampleSourceEventListener {
    }

    static final class ExposedTrack {
        private final int adaptiveMaxHeight;
        private final int adaptiveMaxWidth;
        private final int defaultVariantIndex;
        private final Variant[] variants;

        public ExposedTrack(Variant variant0) {
        }

        public ExposedTrack(Variant[] arr_variant, int v, int v1, int v2) {
        }

        static Variant[] access$000(ExposedTrack hlsChunkSource$ExposedTrack0) {
        }

        static int access$100(ExposedTrack hlsChunkSource$ExposedTrack0) {
            return hlsChunkSource$ExposedTrack0.defaultVariantIndex;
        }

        static int access$200(ExposedTrack hlsChunkSource$ExposedTrack0) {
        }

        static int access$300(ExposedTrack hlsChunkSource$ExposedTrack0) {
        }
    }

    static final class MediaPlaylistChunk extends DataChunk {
        private final HlsPlaylistParser playlistParser;
        private final String playlistUrl;
        private HlsMediaPlaylist result;
        public final int variantIndex;

        public MediaPlaylistChunk(DataSource dataSource0, DataSpec dataSpec0, byte[] arr_b, HlsPlaylistParser hlsPlaylistParser0, int v, String s) {
        }

        @Override  // com.google.android.exoplayer.chunk.DataChunk
        public void consume(byte[] arr_b, int v) throws IOException {
        }

        public HlsMediaPlaylist getResult() {
        }
    }

    private static final String AAC_FILE_EXTENSION;
    public static final int ADAPTIVE_MODE_ABRUPT;
    public static final int ADAPTIVE_MODE_NONE;
    public static final int ADAPTIVE_MODE_SPLICE;
    private static final float BANDWIDTH_FRACTION;
    public static final long DEFAULT_MAX_BUFFER_TO_SWITCH_DOWN_MS;
    public static final long DEFAULT_MIN_BUFFER_TO_SWITCH_UP_MS;
    public static final long DEFAULT_PLAYLIST_BLACKLIST_MS;
    private static final String MP3_FILE_EXTENSION;
    private static final String TAG;
    private static final String VTT_FILE_EXTENSION;
    private static final String WEBVTT_FILE_EXTENSION;
    private final int adaptiveMode;
    private final BandwidthMeter bandwidthMeter;
    private final String baseUri;
    private final DataSource dataSource;
    private long durationUs;
    private byte[] encryptionIv;
    private String encryptionIvString;
    private byte[] encryptionKey;
    private Uri encryptionKeyUri;
    private IOException fatalError;
    private final boolean isMaster;
    private boolean live;
    private final HlsMasterPlaylist masterPlaylist;
    private final long maxBufferDurationToSwitchDownUs;
    private final long minBufferDurationToSwitchUpUs;
    private final HlsPlaylistParser playlistParser;
    private boolean prepareCalled;
    private byte[] scratchSpace;
    private int selectedTrackIndex;
    private int selectedVariantIndex;
    private final PtsTimestampAdjusterProvider timestampAdjusterProvider;
    private final HlsTrackSelector trackSelector;
    private final ArrayList tracks;
    private long[] variantBlacklistTimes;
    private long[] variantLastPlaylistLoadTimesMs;
    private HlsMediaPlaylist[] variantPlaylists;
    private Variant[] variants;

    public HlsChunkSource(boolean z, DataSource dataSource0, String s, HlsPlaylist hlsPlaylist0, HlsTrackSelector hlsTrackSelector0, BandwidthMeter bandwidthMeter0, PtsTimestampAdjusterProvider ptsTimestampAdjusterProvider0, int v) {
        this(z, dataSource0, s, hlsPlaylist0, hlsTrackSelector0, bandwidthMeter0, ptsTimestampAdjusterProvider0, v, 5000L, 20000L);
    }

    public HlsChunkSource(boolean z, DataSource dataSource0, String s, HlsPlaylist hlsPlaylist0, HlsTrackSelector hlsTrackSelector0, BandwidthMeter bandwidthMeter0, PtsTimestampAdjusterProvider ptsTimestampAdjusterProvider0, int v, long v1, long v2) {
    }

    @Override  // com.google.android.exoplayer.hls.HlsTrackSelector$Output
    public void adaptiveTrack(HlsMasterPlaylist hlsMasterPlaylist0, Variant[] arr_variant) {
        Arrays.sort(arr_variant, new Comparator() {
            private final Comparator formatComparator;

            public int compare(Variant variant0, Variant variant1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        });
        int v = -1;
        int v2 = 0x7FFFFFFF;
        int v3 = -1;
        int v4 = 0;
        for(int v1 = 0; v1 < arr_variant.length; ++v1) {
            int v5 = hlsMasterPlaylist0.variants.indexOf(arr_variant[v1]);
            if(v5 < v2) {
                v4 = v1;
                v2 = v5;
            }
            Format format0 = arr_variant[v1].format;
            v = Math.max(format0.width, v);
            v3 = Math.max(format0.height, v3);
        }
        if(v <= 0) {
            v = 0x780;
        }
        if(v3 <= 0) {
            v3 = 1080;
        }
        ExposedTrack hlsChunkSource$ExposedTrack0 = new ExposedTrack(arr_variant, v4, v, v3);
        this.tracks.add(hlsChunkSource$ExposedTrack0);
    }

    private boolean allVariantsBlacklisted() {
    }

    private void clearEncryptionData() {
    }

    private void clearStaleBlacklistedVariants() {
    }

    @Override  // com.google.android.exoplayer.hls.HlsTrackSelector$Output
    public void fixedTrack(HlsMasterPlaylist hlsMasterPlaylist0, Variant variant0) {
    }

    public void getChunkOperation(TsChunk tsChunk0, long v, ChunkOperationHolder chunkOperationHolder0) {
    }

    public long getDurationUs() {
    }

    public Variant getFixedTrackVariant(int v) {
    }

    private int getLiveStartChunkMediaSequence(int v) {
        HlsMediaPlaylist hlsMediaPlaylist0 = this.variantPlaylists[v];
        return hlsMediaPlaylist0.segments.size() <= 3 ? hlsMediaPlaylist0.mediaSequence : hlsMediaPlaylist0.segments.size() - 3 + hlsMediaPlaylist0.mediaSequence;
    }

    public String getMuxedAudioLanguage() {
        return this.masterPlaylist.muxedAudioLanguage;
    }

    public String getMuxedCaptionLanguage() {
    }

    private int getNextVariantIndex(TsChunk tsChunk0, long v) {
    }

    public int getSelectedTrackIndex() {
    }

    public int getTrackCount() {
    }

    private int getVariantIndex(Format format0) {
        for(int v = 0; true; ++v) {
            Variant[] arr_variant = this.variants;
            if(v >= arr_variant.length) {
                throw new IllegalStateException("Invalid format: " + format0);
            }
            if(arr_variant[v].format.equals(format0)) {
                return v;
            }
        }
        throw new IllegalStateException("Invalid format: " + format0);
    }

    private int getVariantIndexForBandwidth(long v) {
    }

    public boolean isLive() {
    }

    public void maybeThrowError() throws IOException {
    }

    private EncryptionKeyChunk newEncryptionKeyChunk(Uri uri0, String s, int v) {
        DataSpec dataSpec0 = new DataSpec(uri0, 0L, -1L, null, 1);
        return new EncryptionKeyChunk(this.dataSource, dataSpec0, this.scratchSpace, s, v);
    }

    private MediaPlaylistChunk newMediaPlaylistChunk(int v) {
    }

    public void onChunkLoadCompleted(Chunk chunk0) {
    }

    public boolean onChunkLoadError(Chunk chunk0, IOException iOException0) {
    }

    public boolean prepare() {
    }

    public void reset() {
    }

    public void seek() {
    }

    public void selectTrack(int v) {
    }

    private void setEncryptionData(Uri uri0, String s, byte[] arr_b) {
    }

    private void setMediaPlaylist(int v, HlsMediaPlaylist hlsMediaPlaylist0) {
        long[] arr_v = this.variantLastPlaylistLoadTimesMs;
        arr_v[v] = SystemClock.elapsedRealtime();
        this.variantPlaylists[v] = hlsMediaPlaylist0;
        this.live |= hlsMediaPlaylist0.live;
        this.durationUs = this.live ? -1L : hlsMediaPlaylist0.durationUs;
    }

    private boolean shouldRerequestLiveMediaPlaylist(int v) {
    }
}

