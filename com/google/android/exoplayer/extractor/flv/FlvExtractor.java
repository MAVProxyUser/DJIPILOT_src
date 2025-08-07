package com.google.android.exoplayer.extractor.flv;

import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.util.ParsableByteArray;
import com.google.android.exoplayer.util.Util;
import java.io.IOException;

public final class FlvExtractor implements Extractor, SeekMap {
    private static final int FLV_HEADER_SIZE;
    private static final int FLV_TAG;
    private static final int FLV_TAG_HEADER_SIZE;
    private static final int STATE_READING_FLV_HEADER;
    private static final int STATE_READING_TAG_DATA;
    private static final int STATE_READING_TAG_HEADER;
    private static final int STATE_SKIPPING_TO_TAG_HEADER;
    private static final int TAG_TYPE_AUDIO;
    private static final int TAG_TYPE_SCRIPT_DATA;
    private static final int TAG_TYPE_VIDEO;
    private AudioTagPayloadReader audioReader;
    private int bytesToNextTagHeader;
    private ExtractorOutput extractorOutput;
    private final ParsableByteArray headerBuffer;
    private ScriptTagPayloadReader metadataReader;
    private int parserState;
    private final ParsableByteArray scratch;
    private final ParsableByteArray tagData;
    public int tagDataSize;
    private final ParsableByteArray tagHeaderBuffer;
    public long tagTimestampUs;
    public int tagType;
    private VideoTagPayloadReader videoReader;

    static {
        FlvExtractor.FLV_TAG = Util.getIntegerCodeForString("FLV");
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long v) {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput extractorOutput0) {
    }

    @Override  // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
    }

    private ParsableByteArray prepareTagData(ExtractorInput extractorInput0) throws IOException, InterruptedException {
        if(this.tagDataSize > this.tagData.capacity()) {
            this.tagData.reset(new byte[Math.max(this.tagData.capacity() * 2, this.tagDataSize)], 0);
        }
        else {
            this.tagData.setPosition(0);
        }
        this.tagData.setLimit(this.tagDataSize);
        extractorInput0.readFully(this.tagData.data, 0, this.tagDataSize);
        return this.tagData;
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput extractorInput0, PositionHolder positionHolder0) throws IOException, InterruptedException {
    }

    private boolean readFlvHeader(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    private boolean readTagData(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    private boolean readTagHeader(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
    }

    private void skipToTagHeader(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }
}

