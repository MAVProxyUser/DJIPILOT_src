package com.google.android.exoplayer.extractor.wav;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

final class WavHeaderReader {
    static final class ChunkHeader {
        public static final int SIZE_IN_BYTES;
        public final int id;
        public final long size;

        private ChunkHeader(int v, long v1) {
            this.id = v;
            this.size = v1;
        }

        public static ChunkHeader peek(ExtractorInput extractorInput0, ParsableByteArray parsableByteArray0) throws IOException, InterruptedException {
        }
    }

    private static final String TAG;
    private static final int TYPE_PCM;
    private static final int TYPE_WAVE_FORMAT_EXTENSIBLE;

    public static WavHeader peek(ExtractorInput extractorInput0) throws IOException, InterruptedException, ParserException {
    }

    public static void skipToData(ExtractorInput extractorInput0, WavHeader wavHeader0) throws IOException, InterruptedException, ParserException {
    }
}

