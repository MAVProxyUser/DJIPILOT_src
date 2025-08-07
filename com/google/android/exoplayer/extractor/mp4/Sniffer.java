package com.google.android.exoplayer.extractor.mp4;

import com.google.android.exoplayer.extractor.ExtractorInput;
import java.io.IOException;

final class Sniffer {
    private static final int[] COMPATIBLE_BRANDS;

    static {
    }

    private static boolean isCompatibleBrand(int v) {
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput0) throws IOException, InterruptedException {
    }

    private static boolean sniffInternal(ExtractorInput extractorInput0, int v, boolean z) throws IOException, InterruptedException {
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput0) throws IOException, InterruptedException {
        return Sniffer.sniffInternal(extractorInput0, 0x80, false);
    }
}

