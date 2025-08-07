package com.mapbox.mapboxsdk.style.types;

public class FormattedSection {
    private Number fontScale;
    private String[] fontStack;
    private String text;
    private String textColor;

    public FormattedSection(String s) {
        this(s, null, null, null);
    }

    public FormattedSection(String s, Number number0) {
    }

    public FormattedSection(String s, Number number0, String[] arr_s) {
    }

    public FormattedSection(String s, Number number0, String[] arr_s, String s1) {
    }

    @Deprecated
    public FormattedSection(String s, String[] arr_s) {
        this(s, null, arr_s, null);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Number getFontScale() {
    }

    public String[] getFontStack() {
    }

    public String getText() {
        return this.text;
    }

    public String getTextColor() {
    }

    @Override
    public int hashCode() {
    }

    public void setFontScale(Number number0) {
        this.fontScale = number0;
    }

    public void setFontStack(String[] arr_s) {
    }

    public void setTextColor(int v) {
    }

    void setTextColor(Object object0) {
    }

    public void setTextColor(String s) {
    }

    Object[] toArray() {
    }

    @Override
    public String toString() {
    }
}

