package com.google.android.exoplayer.text.eia608;

import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.util.ParsableBitArray;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.ArrayList;

public final class Eia608Parser {
    private static final int[] BASIC_CHARACTER_SET;
    private static final int COUNTRY_CODE;
    private static final int PAYLOAD_TYPE_CC;
    private static final int PROVIDER_CODE;
    private static final int[] SPECIAL_CHARACTER_SET;
    private static final int[] SPECIAL_ES_FR_CHARACTER_SET;
    private static final int[] SPECIAL_PT_DE_CHARACTER_SET;
    private static final int USER_DATA_TYPE_CODE;
    private static final int USER_ID;
    private final ArrayList captions;
    private final ParsableBitArray seiBuffer;
    private final StringBuilder stringBuilder;

    static {
    }

    Eia608Parser() {
        this.seiBuffer = new ParsableBitArray();
        this.stringBuilder = new StringBuilder();
        this.captions = new ArrayList();
    }

    private void addBufferedText() {
    }

    private void addCtrl(byte b, byte b1) {
    }

    private void backspace() {
    }

    boolean canParse(String s) {
    }

    private static char getChar(byte b) {
    }

    private static char getExtendedEsFrChar(byte b) {
    }

    private static char getExtendedPtDeChar(byte b) {
    }

    private static char getSpecialChar(byte b) {
    }

    public static boolean isSeiMessageEia608(int v, int v1, ParsableByteArray parsableByteArray0) {
    }

    ClosedCaptionList parse(SampleHolder sampleHolder0) {
    }
}

