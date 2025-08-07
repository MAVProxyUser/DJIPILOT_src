package com.google.android.exoplayer.text.webvtt;

import android.text.Layout.Alignment;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class WebvttCueParser {
    static final class StartTag {
        public final String name;
        public final int position;

        public StartTag(String s, int v) {
        }
    }

    private static final char CHAR_AMPERSAND;
    private static final char CHAR_GREATER_THAN;
    private static final char CHAR_LESS_THAN;
    private static final char CHAR_SEMI_COLON;
    private static final char CHAR_SLASH;
    private static final char CHAR_SPACE;
    private static final Pattern COMMENT;
    public static final Pattern CUE_HEADER_PATTERN;
    private static final Pattern CUE_SETTING_PATTERN;
    private static final String ENTITY_AMPERSAND;
    private static final String ENTITY_GREATER_THAN;
    private static final String ENTITY_LESS_THAN;
    private static final String ENTITY_NON_BREAK_SPACE;
    private static final String SPACE;
    private static final int STYLE_BOLD;
    private static final int STYLE_ITALIC;
    private static final String TAG;
    private static final String TAG_BOLD;
    private static final String TAG_CLASS;
    private static final String TAG_ITALIC;
    private static final String TAG_LANG;
    private static final String TAG_UNDERLINE;
    private static final String TAG_VOICE;
    private final StringBuilder textBuilder;

    static {
    }

    public WebvttCueParser() {
        this.textBuilder = new StringBuilder();
    }

    private static void applyEntity(String s, SpannableStringBuilder spannableStringBuilder0) {
    }

    private static void applySpansForTag(StartTag webvttCueParser$StartTag0, SpannableStringBuilder spannableStringBuilder0) {
    }

    private static int findEndOfTag(String s, int v) {
    }

    public static Matcher findNextCueHeader(ParsableByteArray parsableByteArray0) {
    }

    private static boolean isSupportedTag(String s) {
    }

    private static boolean parseCue(Matcher matcher0, ParsableByteArray parsableByteArray0, Builder webvttCue$Builder0, StringBuilder stringBuilder0) {
    }

    static void parseCueSettingsList(String s, Builder webvttCue$Builder0) {
        Matcher matcher0 = WebvttCueParser.CUE_SETTING_PATTERN.matcher(s);
        while(matcher0.find()) {
            String s1 = matcher0.group(1);
            String s2 = matcher0.group(2);
            try {
                if("line".equals(s1)) {
                    WebvttCueParser.parseLineAttribute(s2, webvttCue$Builder0);
                    continue;
                }
                if("align".equals(s1)) {
                    webvttCue$Builder0.setTextAlignment(WebvttCueParser.parseTextAlignment(s2));
                    continue;
                }
                if("position".equals(s1)) {
                    WebvttCueParser.parsePositionAttribute(s2, webvttCue$Builder0);
                    continue;
                }
                if("size".equals(s1)) {
                    webvttCue$Builder0.setWidth(WebvttParserUtil.parsePercentage(s2));
                    continue;
                }
                Log.w("WebvttCueParser", "Unknown cue setting " + s1 + ":" + s2);
            }
            catch(NumberFormatException unused_ex) {
                Log.w("WebvttCueParser", "Skipping bad cue setting: " + matcher0.group());
            }
        }
    }

    static void parseCueText(String s, Builder webvttCue$Builder0) {
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        Stack stack0 = new Stack();
        int v = 0;
        while(v < s.length()) {
            int v1 = s.charAt(v);
            switch(v1) {
                case 38: {
                    goto label_9;
                }
                case 60: {
                    goto label_25;
                }
            }
            spannableStringBuilder0.append(((char)v1));
            ++v;
            continue;
        label_9:
            ++v;
            int v2 = s.indexOf(59, v);
            int v3 = s.indexOf(0x20, v);
            if(v2 == -1) {
                v2 = v3;
            }
            else if(v3 != -1) {
                v2 = Math.min(v2, v3);
            }
            if(v2 != -1) {
                WebvttCueParser.applyEntity(s.substring(v, v2), spannableStringBuilder0);
                if(v2 == v3) {
                    spannableStringBuilder0.append(" ");
                }
                v = v2 + 1;
                continue;
            }
            spannableStringBuilder0.append('&');
            continue;
        label_25:
            int v4 = v + 1;
            if(v4 < s.length()) {
                int v5 = 1;
                int v6 = s.charAt(v4) == 0x2F ? 1 : 0;
                v4 = WebvttCueParser.findEndOfTag(s, v4);
                int v7 = v4 - 2;
                int v8 = s.charAt(v7) == 0x2F ? 1 : 0;
                if(v6 != 0) {
                    v5 = 2;
                }
                if(v8 == 0) {
                    v7 = v4 - 1;
                }
                String[] arr_s = WebvttCueParser.tokenizeTag(s.substring(v + v5, v7));
                if(arr_s != null && (WebvttCueParser.isSupportedTag(arr_s[0]))) {
                    if(v6 != 0) {
                        while(!stack0.isEmpty()) {
                            StartTag webvttCueParser$StartTag0 = (StartTag)stack0.pop();
                            WebvttCueParser.applySpansForTag(webvttCueParser$StartTag0, spannableStringBuilder0);
                            if(webvttCueParser$StartTag0.name.equals(arr_s[0])) {
                                break;
                            }
                        }
                    }
                    else if(v8 == 0) {
                        stack0.push(new StartTag(arr_s[0], spannableStringBuilder0.length()));
                    }
                }
            }
            v = v4;
        }
        while(!stack0.isEmpty()) {
            WebvttCueParser.applySpansForTag(((StartTag)stack0.pop()), spannableStringBuilder0);
        }
        webvttCue$Builder0.setText(spannableStringBuilder0);
    }

    private static void parseLineAttribute(String s, Builder webvttCue$Builder0) throws NumberFormatException {
    }

    boolean parseNextValidCue(ParsableByteArray parsableByteArray0, Builder webvttCue$Builder0) {
    }

    private static int parsePositionAnchor(String s) {
    }

    private static void parsePositionAttribute(String s, Builder webvttCue$Builder0) throws NumberFormatException {
        int v = s.indexOf(44);
        if(v == -1) {
            webvttCue$Builder0.setPositionAnchor(0x80000000);
        }
        else {
            webvttCue$Builder0.setPositionAnchor(WebvttCueParser.parsePositionAnchor(s.substring(v + 1)));
            s = s.substring(0, v);
        }
        webvttCue$Builder0.setPosition(WebvttParserUtil.parsePercentage(s));
    }

    private static Layout.Alignment parseTextAlignment(String s) {
    }

    private static String[] tokenizeTag(String s) {
    }
}

