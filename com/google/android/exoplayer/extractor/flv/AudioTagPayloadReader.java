package com.google.android.exoplayer.extractor.flv;

import android.util.Pair;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.CodecSpecificDataUtil;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.Collections;

final class AudioTagPayloadReader extends TagPayloadReader {
    private static final int AAC_PACKET_TYPE_AAC_RAW;
    private static final int AAC_PACKET_TYPE_SEQUENCE_HEADER;
    private static final int AUDIO_FORMAT_AAC;
    private static final int[] AUDIO_SAMPLING_RATE_TABLE;
    private boolean hasOutputFormat;
    private boolean hasParsedAudioDataHeader;

    static {
        AudioTagPayloadReader.AUDIO_SAMPLING_RATE_TABLE = new int[]{5500, 11000, 22000, 44000};
    }

    public AudioTagPayloadReader(TrackOutput trackOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    protected boolean parseHeader(ParsableByteArray parsableByteArray0) throws UnsupportedFormatException {
    }

    @Override  // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    protected void parsePayload(ParsableByteArray parsableByteArray0, long v) {
        int v1 = parsableByteArray0.readUnsignedByte();
        if(v1 == 0 && !this.hasOutputFormat) {
            byte[] arr_b = new byte[parsableByteArray0.bytesLeft()];
            parsableByteArray0.readBytes(arr_b, 0, arr_b.length);
            Pair pair0 = CodecSpecificDataUtil.parseAacAudioSpecificConfig(arr_b);
            MediaFormat mediaFormat0 = MediaFormat.createAudioFormat(null, "audio/mp4a-latm", -1, -1, this.getDurationUs(), ((Integer)pair0.second).intValue(), ((Integer)pair0.first).intValue(), Collections.singletonList(arr_b), null);
            this.output.format(mediaFormat0);
            this.hasOutputFormat = true;
            return;
        }
        if(v1 == 1) {
            int v2 = parsableByteArray0.bytesLeft();
            this.output.sampleData(parsableByteArray0, v2);
            this.output.sampleMetadata(v, 1, v2, 0, null);
        }
    }

    @Override  // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    public void seek() {
    }
}

