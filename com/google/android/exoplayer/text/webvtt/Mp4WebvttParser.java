package com.google.android.exoplayer.text.webvtt;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.text.Cue;
import com.google.android.exoplayer.text.Subtitle;
import com.google.android.exoplayer.text.SubtitleParser;
import com.google.android.exoplayer.util.ParsableByteArray;

public final class Mp4WebvttParser implements SubtitleParser {
    private static final int BOX_HEADER_SIZE;
    private static final int TYPE_payl;
    private static final int TYPE_sttg;
    private static final int TYPE_vttc;
    private final Builder builder;
    private final ParsableByteArray sampleData;

    static {
    }

    @Override  // com.google.android.exoplayer.text.SubtitleParser
    public boolean canParse(String s) {
    }

    @Override  // com.google.android.exoplayer.text.SubtitleParser
    public Subtitle parse(byte[] arr_b, int v, int v1) throws ParserException {
    }

    public Mp4WebvttSubtitle parse(byte[] arr_b, int v, int v1) throws ParserException {
    }

    private static Cue parseVttCueBox(ParsableByteArray parsableByteArray0, Builder webvttCue$Builder0, int v) throws ParserException {
        webvttCue$Builder0.reset();
        while(v > 0) {
            if(v >= 8) {
                int v1 = parsableByteArray0.readInt();
                int v2 = parsableByteArray0.readInt();
                String s = new String(parsableByteArray0.data, parsableByteArray0.getPosition(), v1 - 8);
                parsableByteArray0.skipBytes(v1 - 8);
                v = v - 8 - (v1 - 8);
                if(v2 == Mp4WebvttParser.TYPE_sttg) {
                    WebvttCueParser.parseCueSettingsList(s, webvttCue$Builder0);
                    continue;
                }
                if(v2 != Mp4WebvttParser.TYPE_payl) {
                    continue;
                }
                WebvttCueParser.parseCueText(s.trim(), webvttCue$Builder0);
                continue;
            }
            throw new ParserException("Incomplete vtt cue box header found.");
        }
        return webvttCue$Builder0.build();
    }
}

