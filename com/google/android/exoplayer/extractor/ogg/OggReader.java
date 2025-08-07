package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

final class OggReader {
    public static final int OGG_MAX_SEGMENT_SIZE;
    private int currentSegmentIndex;
    private long elapsedSamples;
    private final ParsableByteArray headerArray;
    private final PacketInfoHolder holder;
    private final PageHeader pageHeader;

    public PageHeader getPageHeader() {
    }

    public long readGranuleOfLastPage(ExtractorInput extractorInput0) throws IOException, InterruptedException {
        Assertions.checkArgument(extractorInput0.getLength() != -1L);
        OggUtil.skipToNextPage(extractorInput0);
        this.pageHeader.reset();
        while((this.pageHeader.type & 4) != 4) {
            if(this.pageHeader.bodySize > 0) {
                extractorInput0.skipFully(this.pageHeader.bodySize);
            }
            OggUtil.populatePageHeader(extractorInput0, this.pageHeader, this.headerArray, false);
            extractorInput0.skipFully(this.pageHeader.headerSize);
        }
        return this.pageHeader.granulePosition;
    }

    public boolean readPacket(ExtractorInput extractorInput0, ParsableByteArray parsableByteArray0) throws IOException, InterruptedException {
    }

    public void reset() {
        this.pageHeader.reset();
        this.headerArray.reset();
        this.currentSegmentIndex = -1;
    }

    public long skipToPageOfGranule(ExtractorInput extractorInput0, long v) throws IOException, InterruptedException {
    }
}

