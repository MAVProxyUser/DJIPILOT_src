package com.google.android.exoplayer.extractor.flv;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.List;

final class VideoTagPayloadReader extends TagPayloadReader {
    static final class AvcSequenceHeaderData {
        public final int height;
        public final List initializationData;
        public final int nalUnitLengthFieldLength;
        public final float pixelWidthAspectRatio;
        public final int width;

        public AvcSequenceHeaderData(List list0, int v, int v1, int v2, float f) {
        }
    }

    private static final int AVC_PACKET_TYPE_AVC_NALU;
    private static final int AVC_PACKET_TYPE_SEQUENCE_HEADER;
    private static final int VIDEO_CODEC_AVC;
    private static final int VIDEO_FRAME_KEYFRAME;
    private static final int VIDEO_FRAME_VIDEO_INFO;
    private int frameType;
    private boolean hasOutputFormat;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private int nalUnitLengthFieldLength;

    public VideoTagPayloadReader(TrackOutput trackOutput0) {
    }

    private AvcSequenceHeaderData parseAvcCodecPrivate(ParsableByteArray parsableByteArray0) throws ParserException {
    }

    @Override  // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    protected boolean parseHeader(ParsableByteArray parsableByteArray0) throws UnsupportedFormatException {
    }

    @Override  // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    protected void parsePayload(ParsableByteArray parsableByteArray0, long v) throws ParserException {
        int v1 = parsableByteArray0.readUnsignedByte();
        long v2 = v + ((long)parsableByteArray0.readUnsignedInt24()) * 1000L;
        if(v1 == 0 && !this.hasOutputFormat) {
            ParsableByteArray parsableByteArray1 = new ParsableByteArray(new byte[parsableByteArray0.bytesLeft()]);
            parsableByteArray0.readBytes(parsableByteArray1.data, 0, parsableByteArray0.bytesLeft());
            AvcSequenceHeaderData videoTagPayloadReader$AvcSequenceHeaderData0 = this.parseAvcCodecPrivate(parsableByteArray1);
            this.nalUnitLengthFieldLength = videoTagPayloadReader$AvcSequenceHeaderData0.nalUnitLengthFieldLength;
            MediaFormat mediaFormat0 = MediaFormat.createVideoFormat(null, "video/avc", -1, -1, this.getDurationUs(), videoTagPayloadReader$AvcSequenceHeaderData0.width, videoTagPayloadReader$AvcSequenceHeaderData0.height, videoTagPayloadReader$AvcSequenceHeaderData0.initializationData, -1, videoTagPayloadReader$AvcSequenceHeaderData0.pixelWidthAspectRatio);
            this.output.format(mediaFormat0);
            this.hasOutputFormat = true;
            return;
        }
        if(v1 == 1) {
            byte[] arr_b = this.nalLength.data;
            arr_b[0] = 0;
            arr_b[1] = 0;
            arr_b[2] = 0;
            int v3 = 4 - this.nalUnitLengthFieldLength;
            int v4;
            for(v4 = 0; parsableByteArray0.bytesLeft() > 0; v4 = v4 + 4 + v5) {
                parsableByteArray0.readBytes(this.nalLength.data, v3, this.nalUnitLengthFieldLength);
                this.nalLength.setPosition(0);
                int v5 = this.nalLength.readUnsignedIntToInt();
                this.nalStartCode.setPosition(0);
                this.output.sampleData(this.nalStartCode, 4);
                this.output.sampleData(parsableByteArray0, v5);
            }
            this.output.sampleMetadata(v2, (this.frameType == 1 ? 1 : 0), v4, 0, null);
        }
    }

    @Override  // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    public void seek() {
    }
}

