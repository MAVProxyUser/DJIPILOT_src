package com.google.android.exoplayer.extractor.ts;

import android.util.Pair;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.Arrays;

final class H262Reader extends ElementaryStreamReader {
    static final class CsdBuffer {
        public byte[] data;
        private boolean isFilling;
        public int length;
        public int sequenceExtensionPosition;

        public CsdBuffer(int v) {
        }

        public void onData(byte[] arr_b, int v, int v1) {
            if(!this.isFilling) {
                return;
            }
            int v2 = v1 - v;
            byte[] arr_b1 = this.data;
            int v3 = this.length;
            if(arr_b1.length < v3 + v2) {
                this.data = Arrays.copyOf(arr_b1, (v3 + v2) * 2);
            }
            System.arraycopy(arr_b, v, this.data, this.length, v2);
            this.length += v2;
        }

        public boolean onStartCode(int v, int v1) {
            if(this.isFilling) {
                if(this.sequenceExtensionPosition == 0 && v == 0xB5) {
                    this.sequenceExtensionPosition = this.length;
                    return false;
                }
                this.length -= v1;
                this.isFilling = false;
                return true;
            }
            if(v == 0xB3) {
                this.isFilling = true;
            }
            return false;
        }

        public void reset() {
        }
    }

    private static final double[] FRAME_RATE_VALUES;
    private static final int START_EXTENSION;
    private static final int START_GROUP;
    private static final int START_PICTURE;
    private static final int START_SEQUENCE_HEADER;
    private final CsdBuffer csdBuffer;
    private boolean foundFirstFrameInGroup;
    private long frameDurationUs;
    private long framePosition;
    private long frameTimeUs;
    private boolean hasOutputFormat;
    private boolean isKeyframe;
    private boolean pesPtsUsAvailable;
    private long pesTimeUs;
    private final boolean[] prefixFlags;
    private long totalBytesWritten;

    static {
    }

    public H262Reader(TrackOutput trackOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetStarted(long v, boolean z) {
    }

    private static Pair parseCsdBuffer(CsdBuffer h262Reader$CsdBuffer0) {
    }

    @Override  // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
    }
}

