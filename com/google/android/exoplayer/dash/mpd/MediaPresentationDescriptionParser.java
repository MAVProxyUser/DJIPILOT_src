package com.google.android.exoplayer.dash.mpd;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.drm.DrmInitData.SchemeInitData;
import com.google.android.exoplayer.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer.upstream.UriLoadable.Parser;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.MimeTypes;
import com.google.android.exoplayer.util.ParserUtil;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class MediaPresentationDescriptionParser extends DefaultHandler implements Parser {
    public static final class ContentProtectionsBuilder implements Comparator {
        private ArrayList adaptationSetProtections;
        private ArrayList currentRepresentationProtections;
        private ArrayList representationProtections;
        private boolean representationProtectionsSet;

        public void addAdaptationSetProtection(ContentProtection contentProtection0) {
        }

        public void addRepresentationProtection(ContentProtection contentProtection0) {
        }

        public ArrayList build() {
        }

        public int compare(ContentProtection contentProtection0, ContentProtection contentProtection1) {
            return contentProtection0.schemeUriId.compareTo(contentProtection1.schemeUriId);
        }

        @Override
        public int compare(Object object0, Object object1) {
        }

        public void endRepresentation() {
            boolean z = true;
            if(this.representationProtectionsSet) {
                ArrayList arrayList1 = this.currentRepresentationProtections;
                if(arrayList1 == null) {
                    if(this.representationProtections != null) {
                        z = false;
                    }
                    Assertions.checkState(z);
                }
                else {
                    Collections.sort(arrayList1, this);
                    Assertions.checkState(this.currentRepresentationProtections.equals(this.representationProtections));
                }
            }
            else {
                ArrayList arrayList0 = this.currentRepresentationProtections;
                if(arrayList0 != null) {
                    Collections.sort(arrayList0, this);
                }
                this.representationProtections = this.currentRepresentationProtections;
                this.representationProtectionsSet = true;
            }
            this.currentRepresentationProtections = null;
        }

        private void maybeAddContentProtection(List list0, ContentProtection contentProtection0) {
            if(!list0.contains(contentProtection0)) {
                for(int v = 0; v < list0.size(); ++v) {
                    Assertions.checkState(((boolean)(((ContentProtection)list0.get(v)).schemeUriId.equals(contentProtection0.schemeUriId) ^ 1)));
                }
                list0.add(contentProtection0);
            }
        }
    }

    private static final Pattern FRAME_RATE_PATTERN;
    private static final String TAG;
    private final String contentId;
    private final XmlPullParserFactory xmlParserFactory;

    static {
    }

    public MediaPresentationDescriptionParser() {
    }

    public MediaPresentationDescriptionParser(String s) {
        this.contentId = s;
        try {
            this.xmlParserFactory = XmlPullParserFactory.newInstance();
            return;
        }
        catch(XmlPullParserException xmlPullParserException0) {
            throw new RuntimeException("Couldn\'t create XmlPullParserFactory instance", xmlPullParserException0);
        }
    }

    protected AdaptationSet buildAdaptationSet(int v, int v1, List list0, List list1) {
    }

    protected ContentProtection buildContentProtection(String s, UUID uUID0, SchemeInitData drmInitData$SchemeInitData0) {
    }

    protected Format buildFormat(String s, String s1, int v, int v1, float f, int v2, int v3, int v4, String s2, String s3) {
        return new Format(s, s1, v, v1, f, v2, v3, v4, s2, s3);
    }

    protected MediaPresentationDescription buildMediaPresentationDescription(long v, long v1, long v2, boolean z, long v3, long v4, UtcTimingElement utcTimingElement0, String s, List list0) {
    }

    protected Period buildPeriod(String s, long v, List list0) {
        return new Period(s, v, list0);
    }

    protected RangedUri buildRangedUri(String s, String s1, long v, long v1) {
    }

    protected Representation buildRepresentation(String s, int v, Format format0, SegmentBase segmentBase0) {
    }

    protected SegmentList buildSegmentList(RangedUri rangedUri0, long v, long v1, int v2, long v3, List list0, List list1) {
    }

    protected SegmentTemplate buildSegmentTemplate(RangedUri rangedUri0, long v, long v1, int v2, long v3, List list0, UrlTemplate urlTemplate0, UrlTemplate urlTemplate1, String s) {
    }

    protected SegmentTimelineElement buildSegmentTimelineElement(long v, long v1) {
    }

    protected SingleSegmentBase buildSingleSegmentBase(RangedUri rangedUri0, long v, long v1, String s, long v2, long v3) {
        return new SingleSegmentBase(rangedUri0, v, v1, s, v2, v3);
    }

    protected UtcTimingElement buildUtcTimingElement(String s, String s1) {
    }

    private static int checkContentTypeConsistency(int v, int v1) {
    }

    private static String checkLanguageConsistency(String s, String s1) {
    }

    protected int getContentType(Representation representation0) {
        String s = representation0.format.mimeType;
        if(TextUtils.isEmpty(s)) {
            return -1;
        }
        if(MimeTypes.isVideo(s)) {
            return 0;
        }
        if(MimeTypes.isAudio(s)) {
            return 1;
        }
        if(!MimeTypes.isText(s) && !"application/ttml+xml".equals(s)) {
            if("application/mp4".equals(s)) {
                String s1 = representation0.format.codecs;
                return !"stpp".equals(s1) && !"wvtt".equals(s1) ? -1 : 2;
            }
            return -1;
        }
        return 2;
    }

    public MediaPresentationDescription parse(String s, InputStream inputStream0) throws IOException, ParserException {
    }

    @Override  // com.google.android.exoplayer.upstream.UriLoadable$Parser
    public Object parse(String s, InputStream inputStream0) throws ParserException, IOException {
    }

    protected AdaptationSet parseAdaptationSet(XmlPullParser xmlPullParser0, String s, SegmentBase segmentBase0) throws XmlPullParserException, IOException {
    }

    protected void parseAdaptationSetChild(XmlPullParser xmlPullParser0) throws XmlPullParserException, IOException {
    }

    protected int parseAudioChannelConfiguration(XmlPullParser xmlPullParser0) throws XmlPullParserException, IOException {
    }

    protected static String parseBaseUrl(XmlPullParser xmlPullParser0, String s) throws XmlPullParserException, IOException {
    }

    protected ContentProtection parseContentProtection(XmlPullParser xmlPullParser0) throws XmlPullParserException, IOException {
        String s = xmlPullParser0.getAttributeValue(null, "schemeIdUri");
        UUID uUID0 = null;
        SchemeInitData drmInitData$SchemeInitData0 = null;
        int v = 0;
        do {
            xmlPullParser0.next();
            if((ParserUtil.isStartTag(xmlPullParser0, "cenc:pssh")) && xmlPullParser0.next() == 4) {
                v = 1;
                SchemeInitData drmInitData$SchemeInitData1 = new SchemeInitData("video/mp4", Base64.decode(xmlPullParser0.getText(), 0));
                drmInitData$SchemeInitData0 = drmInitData$SchemeInitData1;
                uUID0 = PsshAtomUtil.parseUuid(drmInitData$SchemeInitData1.data);
            }
        }
        while(!ParserUtil.isEndTag(xmlPullParser0, "ContentProtection"));
        if(v != 0 && uUID0 == null) {
            Log.w("MediaPresentationDescriptionParser", "Skipped unsupported ContentProtection element");
            return null;
        }
        return this.buildContentProtection(s, uUID0, drmInitData$SchemeInitData0);
    }

    protected int parseContentType(XmlPullParser xmlPullParser0) {
    }

    protected static long parseDateTime(XmlPullParser xmlPullParser0, String s, long v) throws ParseException {
    }

    protected static long parseDuration(XmlPullParser xmlPullParser0, String s, long v) {
    }

    protected static float parseFrameRate(XmlPullParser xmlPullParser0, float f) {
    }

    protected RangedUri parseInitialization(XmlPullParser xmlPullParser0, String s) {
    }

    protected static int parseInt(XmlPullParser xmlPullParser0, String s) {
        return MediaPresentationDescriptionParser.parseInt(xmlPullParser0, s, -1);
    }

    protected static int parseInt(XmlPullParser xmlPullParser0, String s, int v) {
    }

    protected static long parseLong(XmlPullParser xmlPullParser0, String s) {
    }

    protected static long parseLong(XmlPullParser xmlPullParser0, String s, long v) {
    }

    protected MediaPresentationDescription parseMediaPresentationDescription(XmlPullParser xmlPullParser0, String s) throws XmlPullParserException, IOException, ParseException {
    }

    protected Pair parsePeriod(XmlPullParser xmlPullParser0, String s, long v) throws XmlPullParserException, IOException {
        String s1 = xmlPullParser0.getAttributeValue(null, "id");
        long v1 = MediaPresentationDescriptionParser.parseDuration(xmlPullParser0, "start", v);
        long v2 = MediaPresentationDescriptionParser.parseDuration(xmlPullParser0, "duration", -1L);
        ArrayList arrayList0 = new ArrayList();
        int v3 = 0;
        SegmentBase segmentBase0 = null;
        do {
            xmlPullParser0.next();
            if(!ParserUtil.isStartTag(xmlPullParser0, "BaseURL")) {
                if(ParserUtil.isStartTag(xmlPullParser0, "AdaptationSet")) {
                    arrayList0.add(this.parseAdaptationSet(xmlPullParser0, s, segmentBase0));
                }
                else if(ParserUtil.isStartTag(xmlPullParser0, "SegmentBase")) {
                    segmentBase0 = this.parseSegmentBase(xmlPullParser0, s, null);
                }
                else if(ParserUtil.isStartTag(xmlPullParser0, "SegmentList")) {
                    segmentBase0 = this.parseSegmentList(xmlPullParser0, s, null);
                }
                else if(ParserUtil.isStartTag(xmlPullParser0, "SegmentTemplate")) {
                    segmentBase0 = this.parseSegmentTemplate(xmlPullParser0, s, null);
                }
            }
            else if(v3 == 0) {
                s = MediaPresentationDescriptionParser.parseBaseUrl(xmlPullParser0, s);
                v3 = 1;
            }
        }
        while(!ParserUtil.isEndTag(xmlPullParser0, "Period"));
        return Pair.create(this.buildPeriod(s1, v1, arrayList0), Long.valueOf(v2));
    }

    protected RangedUri parseRangedUrl(XmlPullParser xmlPullParser0, String s, String s1, String s2) {
    }

    protected Representation parseRepresentation(XmlPullParser xmlPullParser0, String s, String s1, String s2, int v, int v1, float f, int v2, int v3, String s3, SegmentBase segmentBase0, ContentProtectionsBuilder mediaPresentationDescriptionParser$ContentProtectionsBuilder0) throws XmlPullParserException, IOException {
        String s8;
        SegmentBase segmentBase2;
        int v10;
        String s4 = xmlPullParser0.getAttributeValue(null, "id");
        int v4 = MediaPresentationDescriptionParser.parseInt(xmlPullParser0, "bandwidth");
        String s5 = MediaPresentationDescriptionParser.parseString(xmlPullParser0, "mimeType", s1);
        String s6 = MediaPresentationDescriptionParser.parseString(xmlPullParser0, "codecs", s2);
        int v5 = MediaPresentationDescriptionParser.parseInt(xmlPullParser0, "width", v);
        int v6 = MediaPresentationDescriptionParser.parseInt(xmlPullParser0, "height", v1);
        float f1 = MediaPresentationDescriptionParser.parseFrameRate(xmlPullParser0, f);
        int v7 = MediaPresentationDescriptionParser.parseInt(xmlPullParser0, "audioSamplingRate", v3);
        int v8 = 0;
        String s7 = s;
        int v9 = v2;
        SegmentBase segmentBase1 = segmentBase0;
        while(true) {
            xmlPullParser0.next();
            if(ParserUtil.isStartTag(xmlPullParser0, "BaseURL")) {
                if(v8 != 0) {
                    goto label_36;
                }
                v10 = v9;
                segmentBase2 = segmentBase1;
                s8 = MediaPresentationDescriptionParser.parseBaseUrl(xmlPullParser0, s7);
                v8 = 1;
            }
            else {
                if(ParserUtil.isStartTag(xmlPullParser0, "AudioChannelConfiguration")) {
                    v9 = this.parseAudioChannelConfiguration(xmlPullParser0);
                }
                else if(ParserUtil.isStartTag(xmlPullParser0, "SegmentBase")) {
                    segmentBase1 = this.parseSegmentBase(xmlPullParser0, s7, ((SingleSegmentBase)segmentBase1));
                }
                else if(ParserUtil.isStartTag(xmlPullParser0, "SegmentList")) {
                    segmentBase1 = this.parseSegmentList(xmlPullParser0, s7, ((SegmentList)segmentBase1));
                }
                else if(ParserUtil.isStartTag(xmlPullParser0, "SegmentTemplate")) {
                    segmentBase1 = this.parseSegmentTemplate(xmlPullParser0, s7, ((SegmentTemplate)segmentBase1));
                }
                else if(ParserUtil.isStartTag(xmlPullParser0, "ContentProtection")) {
                    ContentProtection contentProtection0 = this.parseContentProtection(xmlPullParser0);
                    if(contentProtection0 != null) {
                        mediaPresentationDescriptionParser$ContentProtectionsBuilder0.addAdaptationSetProtection(contentProtection0);
                    }
                }
            label_36:
                s8 = s7;
                v10 = v9;
                segmentBase2 = segmentBase1;
            }
            if(ParserUtil.isEndTag(xmlPullParser0, "Representation")) {
                break;
            }
            v9 = v10;
            s7 = s8;
            segmentBase1 = segmentBase2;
        }
        Format format0 = this.buildFormat(s4, s5, v5, v6, f1, v10, v7, v4, s3, s6);
        String s9 = this.contentId;
        if(segmentBase2 == null) {
            segmentBase2 = new SingleSegmentBase(s8);
        }
        return this.buildRepresentation(s9, -1, format0, segmentBase2);
    }

    protected SingleSegmentBase parseSegmentBase(XmlPullParser xmlPullParser0, String s, SingleSegmentBase segmentBase$SingleSegmentBase0) throws XmlPullParserException, IOException {
    }

    protected SegmentList parseSegmentList(XmlPullParser xmlPullParser0, String s, SegmentList segmentBase$SegmentList0) throws XmlPullParserException, IOException {
    }

    protected SegmentTemplate parseSegmentTemplate(XmlPullParser xmlPullParser0, String s, SegmentTemplate segmentBase$SegmentTemplate0) throws XmlPullParserException, IOException {
    }

    protected List parseSegmentTimeline(XmlPullParser xmlPullParser0) throws XmlPullParserException, IOException {
    }

    protected RangedUri parseSegmentUrl(XmlPullParser xmlPullParser0, String s) {
    }

    protected static String parseString(XmlPullParser xmlPullParser0, String s, String s1) {
    }

    protected UrlTemplate parseUrlTemplate(XmlPullParser xmlPullParser0, String s, UrlTemplate urlTemplate0) {
    }

    protected UtcTimingElement parseUtcTiming(XmlPullParser xmlPullParser0) {
    }
}

