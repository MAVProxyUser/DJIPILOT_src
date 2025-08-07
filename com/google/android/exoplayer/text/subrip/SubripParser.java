package com.google.android.exoplayer.text.subrip;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.text.Subtitle;
import com.google.android.exoplayer.text.SubtitleParser;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SubripParser implements SubtitleParser {
    private static final Pattern SUBRIP_TIMESTAMP;
    private static final Pattern SUBRIP_TIMING_LINE;
    private static final String TAG;
    private final StringBuilder textBuilder;

    static {
        SubripParser.SUBRIP_TIMING_LINE = Pattern.compile("(\\S*)\\s*-->\\s*(\\S*)");
        SubripParser.SUBRIP_TIMESTAMP = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+),(\\d+)");
    }

    @Override  // com.google.android.exoplayer.text.SubtitleParser
    public boolean canParse(String s) {
    }

    @Override  // com.google.android.exoplayer.text.SubtitleParser
    public Subtitle parse(byte[] arr_b, int v, int v1) throws ParserException {
    }

    public SubripSubtitle parse(byte[] arr_b, int v, int v1) {
    }

    private static long parseTimecode(String s) throws NumberFormatException {
        Matcher matcher0 = SubripParser.SUBRIP_TIMESTAMP.matcher(s);
        if(matcher0.matches()) {
            return (Long.parseLong(matcher0.group(1)) * 60L * 60L * 1000L + Long.parseLong(matcher0.group(2)) * 60L * 1000L + Long.parseLong(matcher0.group(3)) * 1000L + Long.parseLong(matcher0.group(4))) * 1000L;
        }
        throw new NumberFormatException("has invalid format");
    }
}

