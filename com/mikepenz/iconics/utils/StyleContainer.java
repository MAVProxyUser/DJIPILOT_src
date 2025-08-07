package com.mikepenz.iconics.utils;

import android.text.ParcelableSpan;
import android.text.style.CharacterStyle;
import com.mikepenz.iconics.typeface.ITypeface;
import kotlin.jvm.internal.Intrinsics;

public final class StyleContainer {
    private int endIndex;
    private int flags;
    private String iwq;
    private ITypeface iwr;
    private ParcelableSpan iws;
    private CharacterStyle iwt;
    private int startIndex;

    public StyleContainer(int v, int v1, ParcelableSpan parcelableSpan0) {
    }

    public StyleContainer(int v, int v1, ParcelableSpan parcelableSpan0, int v2) {
    }

    public StyleContainer(int v, int v1, CharacterStyle characterStyle0) {
    }

    public StyleContainer(int v, int v1, CharacterStyle characterStyle0, int v2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(characterStyle0, "style");
        super();
        this.flags = 33;
        this.startIndex = v;
        this.endIndex = v1;
        this.iwt = characterStyle0;
        this.flags = v2;
    }

    public StyleContainer(int v, int v1, String s, ITypeface iTypeface0) {
    }

    public StyleContainer(int v, int v1, String s, ITypeface iTypeface0, int v2) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ITypeface iTypeface0) {
        this.iwr = iTypeface0;
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParcelableSpan parcelableSpan0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharacterStyle characterStyle0) {
    }

    public final String cEt() {
    }

    public final ITypeface cEu() {
    }

    public final ParcelableSpan cEv() {
    }

    public final CharacterStyle cEw() {
        return this.iwt;
    }

    public final int getEndIndex() {
        return this.endIndex;
    }

    public final int getFlags() {
    }

    public final int getStartIndex() {
    }

    public final void sJ(String s) {
    }

    public final void setEndIndex(int v) {
    }

    public final void setFlags(int v) {
    }

    public final void setStartIndex(int v) {
    }
}

