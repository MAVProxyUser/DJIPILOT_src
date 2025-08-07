package com.google.android.exoplayer.text.ttml;

import android.text.Layout.Alignment;

final class TtmlStyle {
    public static final short FONT_SIZE_UNIT_EM;
    public static final short FONT_SIZE_UNIT_PERCENT;
    public static final short FONT_SIZE_UNIT_PIXEL;
    private static final short OFF;
    private static final short ON;
    public static final short STYLE_BOLD;
    public static final short STYLE_BOLD_ITALIC;
    public static final short STYLE_ITALIC;
    public static final short STYLE_NORMAL;
    public static final short UNSPECIFIED;
    private int backgroundColor;
    private boolean backgroundColorSpecified;
    private short bold;
    private int color;
    private boolean colorSpecified;
    private String fontFamily;
    private float fontSize;
    private short fontSizeUnit;
    private String id;
    private TtmlStyle inheritableStyle;
    private short italic;
    private short linethrough;
    private Layout.Alignment textAlign;
    private short underline;

    public TtmlStyle chain(TtmlStyle ttmlStyle0) {
    }

    public int getBackgroundColor() {
    }

    public int getColor() {
    }

    public String getFontFamily() {
    }

    public float getFontSize() {
    }

    public short getFontSizeUnit() {
    }

    public String getId() {
    }

    public short getStyle() {
    }

    public Layout.Alignment getTextAlign() {
        return this.textAlign;
    }

    public boolean hasBackgroundColorSpecified() {
    }

    public boolean hasColorSpecified() {
    }

    private TtmlStyle inherit(TtmlStyle ttmlStyle0, boolean z) {
    }

    public TtmlStyle inherit(TtmlStyle ttmlStyle0) {
    }

    public boolean isLinethrough() {
    }

    public boolean isUnderline() {
    }

    public TtmlStyle setBackgroundColor(int v) {
    }

    public TtmlStyle setBold(boolean z) {
    }

    public TtmlStyle setColor(int v) {
    }

    public TtmlStyle setFontFamily(String s) {
    }

    public TtmlStyle setFontSize(float f) {
    }

    public TtmlStyle setFontSizeUnit(short v) {
    }

    public TtmlStyle setId(String s) {
    }

    public TtmlStyle setItalic(boolean z) {
    }

    public TtmlStyle setLinethrough(boolean z) {
    }

    public TtmlStyle setTextAlign(Layout.Alignment layout$Alignment0) {
    }

    public TtmlStyle setUnderline(boolean z) {
    }
}

