package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

final class OggUtil {
    public static class PacketInfoHolder {
        public int segmentCount;
        public int size;

    }

    public static final class PageHeader {
        public int bodySize;
        public long granulePosition;
        public int headerSize;
        public final int[] laces;
        public long pageChecksum;
        public int pageSegmentCount;
        public long pageSequenceNumber;
        public int revision;
        public long streamSerialNumber;
        public int type;

        public PageHeader() {
            this.laces = new int[0xFF];
        }

        public void reset() {
        }
    }

    private static final int TYPE_OGGS;

    static {
    }

    public static void calculatePacketSize(PageHeader oggUtil$PageHeader0, int v, PacketInfoHolder oggUtil$PacketInfoHolder0) {
    }

    public static boolean populatePageHeader(ExtractorInput extractorInput0, PageHeader oggUtil$PageHeader0, ParsableByteArray parsableByteArray0, boolean z) throws IOException, InterruptedException {
    }

    public static int readBits(byte b, int v, int v1) {
    }

    public static void skipToNextPage(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }
}

