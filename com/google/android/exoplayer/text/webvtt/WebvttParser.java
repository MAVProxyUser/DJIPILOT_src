package com.google.android.exoplayer.text.webvtt;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.text.Subtitle;
import com.google.android.exoplayer.text.SubtitleParser;
import com.google.android.exoplayer.util.ParsableByteArray;

public final class WebvttParser implements SubtitleParser {
    private final WebvttCueParser cueParser;
    private final ParsableByteArray parsableWebvttData;
    private final Builder webvttCueBuilder;

    @Override  // com.google.android.exoplayer.text.SubtitleParser
    public final boolean canParse(String s) {
    }

    @Override  // com.google.android.exoplayer.text.SubtitleParser
    public Subtitle parse(byte[] arr_b, int v, int v1) throws ParserException {
        return this.parse(arr_b, v, v1);
    }

    public final WebvttSubtitle parse(byte[] arr_b, int v, int v1) throws ParserException {
    }
}

