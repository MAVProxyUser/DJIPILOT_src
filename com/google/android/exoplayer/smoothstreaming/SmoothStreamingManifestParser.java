package com.google.android.exoplayer.smoothstreaming;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer.upstream.UriLoadable.Parser;
import com.google.android.exoplayer.util.CodecSpecificDataUtil;
import com.google.android.exoplayer.util.Util;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class SmoothStreamingManifestParser implements Parser {
    static abstract class ElementParser {
        private final String baseUri;
        private final List normalizedAttributes;
        private final ElementParser parent;
        private final String tag;

        public ElementParser(ElementParser smoothStreamingManifestParser$ElementParser0, String s, String s1) {
        }

        protected void addChild(Object object0) {
        }

        protected abstract Object build();

        protected final Object getNormalizedAttribute(String s) {
        }

        protected boolean handleChildInline(String s) {
        }

        private ElementParser newChildParser(ElementParser smoothStreamingManifestParser$ElementParser0, String s, String s1) {
        }

        public final Object parse(XmlPullParser xmlPullParser0) throws XmlPullParserException, IOException, ParserException {
        }

        protected final boolean parseBoolean(XmlPullParser xmlPullParser0, String s, boolean z) {
        }

        protected void parseEndTag(XmlPullParser xmlPullParser0) throws ParserException {
        }

        protected final int parseInt(XmlPullParser xmlPullParser0, String s, int v) throws ParserException {
        }

        protected final long parseLong(XmlPullParser xmlPullParser0, String s, long v) throws ParserException {
        }

        protected final int parseRequiredInt(XmlPullParser xmlPullParser0, String s) throws ParserException {
        }

        protected final long parseRequiredLong(XmlPullParser xmlPullParser0, String s) throws ParserException {
        }

        protected final String parseRequiredString(XmlPullParser xmlPullParser0, String s) throws MissingFieldException {
        }

        protected void parseStartTag(XmlPullParser xmlPullParser0) throws ParserException {
        }

        protected void parseText(XmlPullParser xmlPullParser0) throws ParserException {
        }

        protected final void putNormalizedAttribute(String s, Object object0) {
        }
    }

    public static class MissingFieldException extends ParserException {
        public MissingFieldException(String s) {
        }
    }

    static class ProtectionElementParser extends ElementParser {
        public static final String KEY_SYSTEM_ID;
        public static final String TAG;
        public static final String TAG_PROTECTION_HEADER;
        private boolean inProtectionHeader;
        private byte[] initData;
        private UUID uuid;

        public ProtectionElementParser(ElementParser smoothStreamingManifestParser$ElementParser0, String s) {
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public Object build() {
            return new ProtectionElement(this.uuid, PsshAtomUtil.buildPsshAtom(this.uuid, this.initData));
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public boolean handleChildInline(String s) {
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public void parseEndTag(XmlPullParser xmlPullParser0) {
            if("ProtectionHeader".equals(xmlPullParser0.getName())) {
                this.inProtectionHeader = false;
            }
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public void parseStartTag(XmlPullParser xmlPullParser0) {
            if("ProtectionHeader".equals(xmlPullParser0.getName())) {
                this.inProtectionHeader = true;
                this.uuid = UUID.fromString(ProtectionElementParser.stripCurlyBraces(xmlPullParser0.getAttributeValue(null, "SystemID")));
            }
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public void parseText(XmlPullParser xmlPullParser0) {
        }

        private static String stripCurlyBraces(String s) {
        }
    }

    static class SmoothStreamMediaParser extends ElementParser {
        private static final String KEY_DURATION;
        private static final String KEY_DVR_WINDOW_LENGTH;
        private static final String KEY_IS_LIVE;
        private static final String KEY_LOOKAHEAD_COUNT;
        private static final String KEY_MAJOR_VERSION;
        private static final String KEY_MINOR_VERSION;
        private static final String KEY_TIME_SCALE;
        public static final String TAG;
        private long duration;
        private long dvrWindowLength;
        private boolean isLive;
        private int lookAheadCount;
        private int majorVersion;
        private int minorVersion;
        private ProtectionElement protectionElement;
        private List streamElements;
        private long timescale;

        public SmoothStreamMediaParser(ElementParser smoothStreamingManifestParser$ElementParser0, String s) {
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public void addChild(Object object0) {
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public Object build() {
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public void parseStartTag(XmlPullParser xmlPullParser0) throws ParserException {
        }
    }

    static class StreamElementParser extends ElementParser {
        private static final String KEY_DISPLAY_HEIGHT;
        private static final String KEY_DISPLAY_WIDTH;
        private static final String KEY_FRAGMENT_DURATION;
        private static final String KEY_FRAGMENT_REPEAT_COUNT;
        private static final String KEY_FRAGMENT_START_TIME;
        private static final String KEY_LANGUAGE;
        private static final String KEY_MAX_HEIGHT;
        private static final String KEY_MAX_WIDTH;
        private static final String KEY_NAME;
        private static final String KEY_QUALITY_LEVELS;
        private static final String KEY_SUB_TYPE;
        private static final String KEY_TIME_SCALE;
        private static final String KEY_TYPE;
        private static final String KEY_TYPE_AUDIO;
        private static final String KEY_TYPE_TEXT;
        private static final String KEY_TYPE_VIDEO;
        private static final String KEY_URL;
        public static final String TAG;
        private static final String TAG_STREAM_FRAGMENT;
        private final String baseUri;
        private int displayHeight;
        private int displayWidth;
        private String language;
        private long lastChunkDuration;
        private int maxHeight;
        private int maxWidth;
        private String name;
        private int qualityLevels;
        private ArrayList startTimes;
        private String subType;
        private long timescale;
        private final List tracks;
        private int type;
        private String url;

        public StreamElementParser(ElementParser smoothStreamingManifestParser$ElementParser0, String s) {
            super(smoothStreamingManifestParser$ElementParser0, s, "StreamIndex");
            this.baseUri = s;
            this.tracks = new LinkedList();
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public void addChild(Object object0) {
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public Object build() {
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public boolean handleChildInline(String s) {
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public void parseStartTag(XmlPullParser xmlPullParser0) throws ParserException {
            if("c".equals(xmlPullParser0.getName())) {
                this.parseStreamFragmentStartTag(xmlPullParser0);
                return;
            }
            this.parseStreamElementStartTag(xmlPullParser0);
        }

        private void parseStreamElementStartTag(XmlPullParser xmlPullParser0) throws ParserException {
            this.type = this.parseType(xmlPullParser0);
            this.putNormalizedAttribute("Type", Integer.valueOf(this.type));
            this.subType = this.type == 2 ? this.parseRequiredString(xmlPullParser0, "Subtype") : xmlPullParser0.getAttributeValue(null, "Subtype");
            this.name = xmlPullParser0.getAttributeValue(null, "Name");
            this.qualityLevels = this.parseInt(xmlPullParser0, "QualityLevels", -1);
            this.url = this.parseRequiredString(xmlPullParser0, "Url");
            this.maxWidth = this.parseInt(xmlPullParser0, "MaxWidth", -1);
            this.maxHeight = this.parseInt(xmlPullParser0, "MaxHeight", -1);
            this.displayWidth = this.parseInt(xmlPullParser0, "DisplayWidth", -1);
            this.displayHeight = this.parseInt(xmlPullParser0, "DisplayHeight", -1);
            this.language = xmlPullParser0.getAttributeValue(null, "Language");
            this.putNormalizedAttribute("Language", this.language);
            this.timescale = (long)this.parseInt(xmlPullParser0, "TimeScale", -1);
            if(this.timescale == -1L) {
                this.timescale = (long)(((Long)this.getNormalizedAttribute("TimeScale")));
            }
            this.startTimes = new ArrayList();
        }

        private void parseStreamFragmentStartTag(XmlPullParser xmlPullParser0) throws ParserException {
            int v = this.startTimes.size();
            long v1 = this.parseLong(xmlPullParser0, "t", -1L);
            if(v1 == -1L) {
                if(v == 0) {
                    v1 = 0L;
                }
                else {
                    if(this.lastChunkDuration != -1L) {
                        v1 = ((long)(((Long)this.startTimes.get(v - 1)))) + this.lastChunkDuration;
                        goto label_11;
                    }
                    throw new ParserException("Unable to infer start time");
                }
            }
        label_11:
            this.startTimes.add(Long.valueOf(v1));
            this.lastChunkDuration = this.parseLong(xmlPullParser0, "d", -1L);
            long v3 = this.parseLong(xmlPullParser0, "r", 1L);
            if(v3 > 1L && this.lastChunkDuration == -1L) {
                throw new ParserException("Repeated chunk with unspecified duration");
            }
            for(int v2 = 1; ((long)v2) < v3; ++v2) {
                this.startTimes.add(Long.valueOf(this.lastChunkDuration * ((long)v2) + v1));
            }
        }

        private int parseType(XmlPullParser xmlPullParser0) throws ParserException {
        }
    }

    static class TrackElementParser extends ElementParser {
        private static final String KEY_BITRATE;
        private static final String KEY_CHANNELS;
        private static final String KEY_CODEC_PRIVATE_DATA;
        private static final String KEY_FOUR_CC;
        private static final String KEY_INDEX;
        private static final String KEY_LANGUAGE;
        private static final String KEY_MAX_HEIGHT;
        private static final String KEY_MAX_WIDTH;
        private static final String KEY_SAMPLING_RATE;
        private static final String KEY_TYPE;
        public static final String TAG;
        private int bitrate;
        private int channels;
        private final List csd;
        private int index;
        private String language;
        private int maxHeight;
        private int maxWidth;
        private String mimeType;
        private int samplingRate;

        public TrackElementParser(ElementParser smoothStreamingManifestParser$ElementParser0, String s) {
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public Object build() {
        }

        private static String fourCCToMimeType(String s) {
            if(!s.equalsIgnoreCase("H264") && !s.equalsIgnoreCase("X264") && !s.equalsIgnoreCase("AVC1") && !s.equalsIgnoreCase("DAVC")) {
                if(!s.equalsIgnoreCase("AAC") && !s.equalsIgnoreCase("AACL") && !s.equalsIgnoreCase("AACH") && !s.equalsIgnoreCase("AACP")) {
                    if(s.equalsIgnoreCase("TTML")) {
                        return "application/ttml+xml";
                    }
                    if(!s.equalsIgnoreCase("ac-3") && !s.equalsIgnoreCase("dac3")) {
                        if(!s.equalsIgnoreCase("ec-3") && !s.equalsIgnoreCase("dec3")) {
                            if(s.equalsIgnoreCase("dtsc")) {
                                return "audio/vnd.dts";
                            }
                            if(!s.equalsIgnoreCase("dtsh") && !s.equalsIgnoreCase("dtsl")) {
                                if(s.equalsIgnoreCase("dtse")) {
                                    return "audio/vnd.dts.hd;profile=lbr";
                                }
                                return s.equalsIgnoreCase("opus") ? "audio/opus" : null;
                            }
                            return "audio/vnd.dts.hd";
                        }
                        return "audio/eac3";
                    }
                    return "audio/ac3";
                }
                return "audio/mp4a-latm";
            }
            return "video/avc";
        }

        @Override  // com.google.android.exoplayer.smoothstreaming.SmoothStreamingManifestParser$ElementParser
        public void parseStartTag(XmlPullParser xmlPullParser0) throws ParserException {
            String s1;
            int v = (int)(((Integer)this.getNormalizedAttribute("Type")));
            this.index = this.parseInt(xmlPullParser0, "Index", -1);
            this.bitrate = this.parseRequiredInt(xmlPullParser0, "Bitrate");
            this.language = (String)this.getNormalizedAttribute("Language");
            if(v == 1) {
                this.maxHeight = this.parseRequiredInt(xmlPullParser0, "MaxHeight");
                this.maxWidth = this.parseRequiredInt(xmlPullParser0, "MaxWidth");
                this.mimeType = TrackElementParser.fourCCToMimeType(this.parseRequiredString(xmlPullParser0, "FourCC"));
            }
            else {
                this.maxHeight = -1;
                this.maxWidth = -1;
                String s = xmlPullParser0.getAttributeValue(null, "FourCC");
                if(s == null) {
                    s1 = v == 0 ? "audio/mp4a-latm" : null;
                }
                else {
                    s1 = TrackElementParser.fourCCToMimeType(s);
                }
                this.mimeType = s1;
            }
            if(v == 0) {
                this.samplingRate = this.parseRequiredInt(xmlPullParser0, "SamplingRate");
                this.channels = this.parseRequiredInt(xmlPullParser0, "Channels");
            }
            else {
                this.samplingRate = -1;
                this.channels = -1;
            }
            String s2 = xmlPullParser0.getAttributeValue(null, "CodecPrivateData");
            if(s2 != null && s2.length() > 0) {
                byte[] arr_b = Util.getBytesFromHexString(s2);
                byte[][] arr2_b = CodecSpecificDataUtil.splitNalUnits(arr_b);
                if(arr2_b == null) {
                    this.csd.add(arr_b);
                    return;
                }
                for(int v1 = 0; v1 < arr2_b.length; ++v1) {
                    this.csd.add(arr2_b[v1]);
                }
            }
        }
    }

    private final XmlPullParserFactory xmlParserFactory;

    public SmoothStreamingManifest parse(String s, InputStream inputStream0) throws IOException, ParserException {
        try {
            XmlPullParser xmlPullParser0 = this.xmlParserFactory.newPullParser();
            xmlPullParser0.setInput(inputStream0, null);
            return (SmoothStreamingManifest)new SmoothStreamMediaParser(null, s).parse(xmlPullParser0);
        }
        catch(XmlPullParserException xmlPullParserException0) {
            throw new ParserException(xmlPullParserException0);
        }
    }

    @Override  // com.google.android.exoplayer.upstream.UriLoadable$Parser
    public Object parse(String s, InputStream inputStream0) throws ParserException, IOException {
    }
}

