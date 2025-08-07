package com.google.android.exoplayer.text.ttml;

import android.text.SpannableStringBuilder;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

final class TtmlNode {
    public static final String ATTR_ID;
    public static final String ATTR_TTS_BACKGROUND_COLOR;
    public static final String ATTR_TTS_COLOR;
    public static final String ATTR_TTS_FONT_FAMILY;
    public static final String ATTR_TTS_FONT_SIZE;
    public static final String ATTR_TTS_FONT_STYLE;
    public static final String ATTR_TTS_FONT_WEIGHT;
    public static final String ATTR_TTS_TEXT_ALIGN;
    public static final String ATTR_TTS_TEXT_DECORATION;
    public static final String BOLD;
    public static final String CENTER;
    public static final String END;
    public static final String ITALIC;
    public static final String LEFT;
    public static final String LINETHROUGH;
    public static final String NO_LINETHROUGH;
    public static final String NO_UNDERLINE;
    public static final String RIGHT;
    public static final String START;
    public static final String TAG_BODY;
    public static final String TAG_BR;
    public static final String TAG_DIV;
    public static final String TAG_HEAD;
    public static final String TAG_LAYOUT;
    public static final String TAG_METADATA;
    public static final String TAG_P;
    public static final String TAG_REGION;
    public static final String TAG_SMPTE_DATA;
    public static final String TAG_SMPTE_IMAGE;
    public static final String TAG_SMPTE_INFORMATION;
    public static final String TAG_SPAN;
    public static final String TAG_STYLE;
    public static final String TAG_STYLING;
    public static final String TAG_TT;
    public static final long UNDEFINED_TIME;
    public static final String UNDERLINE;
    private List children;
    private int end;
    public final long endTimeUs;
    public final boolean isTextNode;
    private int start;
    public final long startTimeUs;
    public final TtmlStyle style;
    private String[] styleIds;
    public final String tag;
    public final String text;

    private TtmlNode(String s, String s1, long v, long v1, TtmlStyle ttmlStyle0, String[] arr_s) {
        this.tag = s;
        this.text = s1;
        this.style = ttmlStyle0;
        this.styleIds = arr_s;
        this.isTextNode = s1 != null;
        this.startTimeUs = v;
        this.endTimeUs = v1;
    }

    public void addChild(TtmlNode ttmlNode0) {
    }

    public static TtmlNode buildNode(String s, long v, long v1, TtmlStyle ttmlStyle0, String[] arr_s) {
    }

    public static TtmlNode buildTextNode(String s) {
    }

    public TtmlNode getChild(int v) {
        List list0 = this.children;
        if(list0 != null) {
            return (TtmlNode)list0.get(v);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getChildCount() {
        return this.children == null ? 0 : this.children.size();
    }

    private void getEventTimes(TreeSet treeSet0, boolean z) {
    }

    public long[] getEventTimesUs() {
    }

    public String[] getStyleIds() {
    }

    public CharSequence getText(long v, Map map0) {
    }

    public boolean isActive(long v) {
    }

    private void traverseForStyle(SpannableStringBuilder spannableStringBuilder0, Map map0) {
    }

    private SpannableStringBuilder traverseForText(long v, SpannableStringBuilder spannableStringBuilder0, boolean z) {
        this.start = spannableStringBuilder0.length();
        this.end = this.start;
        if((this.isTextNode) && (z)) {
            spannableStringBuilder0.append(this.text);
            return spannableStringBuilder0;
        }
        if(("br".equals(this.tag)) && (z)) {
            spannableStringBuilder0.append('\n');
            return spannableStringBuilder0;
        }
        if(!"metadata".equals(this.tag) && (this.isActive(v))) {
            boolean z1 = "p".equals(this.tag);
            for(int v1 = 0; v1 < this.getChildCount(); ++v1) {
                this.getChild(v1).traverseForText(v, spannableStringBuilder0, (z) || (z1));
            }
            if(z1) {
                TtmlRenderUtil.endParagraph(spannableStringBuilder0);
            }
            this.end = spannableStringBuilder0.length();
        }
        return spannableStringBuilder0;
    }
}

