package com.google.android.exoplayer.text;

import com.google.android.exoplayer.ParserException;

public interface SubtitleParser {
    boolean canParse(String arg1);

    Subtitle parse(byte[] arg1, int arg2, int arg3) throws ParserException;
}

