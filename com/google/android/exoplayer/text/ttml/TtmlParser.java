package com.google.android.exoplayer.text.ttml;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.text.Subtitle;
import com.google.android.exoplayer.text.SubtitleParser;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public final class TtmlParser implements SubtitleParser {
    private static final String ATTR_BEGIN;
    private static final String ATTR_DURATION;
    private static final String ATTR_END;
    private static final String ATTR_STYLE;
    private static final Pattern CLOCK_TIME;
    private static final int DEFAULT_FRAMERATE;
    private static final int DEFAULT_SUBFRAMERATE;
    private static final int DEFAULT_TICKRATE;
    private static final Pattern FONT_SIZE;
    private static final Pattern OFFSET_TIME;
    private static final String TAG;
    private final XmlPullParserFactory xmlParserFactory;

    static {
    }

    public TtmlParser() {
        try {
            this.xmlParserFactory = XmlPullParserFactory.newInstance();
            return;
        }
        catch(XmlPullParserException xmlPullParserException0) {
            throw new RuntimeException("Couldn\'t create XmlPullParserFactory instance", xmlPullParserException0);
        }
    }

    @Override  // com.google.android.exoplayer.text.SubtitleParser
    public boolean canParse(String s) {
    }

    private TtmlStyle createIfNull(TtmlStyle ttmlStyle0) {
    }

    private static boolean isSupportedTag(String s) {
        return (s.equals("tt")) || (s.equals("head")) || (s.equals("body")) || (s.equals("div")) || (s.equals("p")) || (s.equals("span")) || (s.equals("br")) || (s.equals("style")) || (s.equals("styling")) || (s.equals("layout")) || (s.equals("region")) || (s.equals("metadata")) || (s.equals("smpte:image")) || (s.equals("smpte:data")) || (s.equals("smpte:information"));
    }

    @Override  // com.google.android.exoplayer.text.SubtitleParser
    public Subtitle parse(byte[] arr_b, int v, int v1) throws ParserException {
        return this.parse(arr_b, v, v1);
    }

    public TtmlSubtitle parse(byte[] arr_b, int v, int v1) throws ParserException {
    }

    private static void parseFontSize(String s, TtmlStyle ttmlStyle0) throws ParserException {
    }

    private Map parseHeader(XmlPullParser xmlPullParser0, Map map0) throws IOException, XmlPullParserException {
    }

    private TtmlNode parseNode(XmlPullParser xmlPullParser0, TtmlNode ttmlNode0) throws ParserException {
    }

    private TtmlStyle parseStyleAttributes(XmlPullParser xmlPullParser0, TtmlStyle ttmlStyle0) {
    }

    private String[] parseStyleIds(String s) {
    }

    private static long parseTimeExpression(String s, int v, int v1, int v2) throws ParserException {
    }
}

