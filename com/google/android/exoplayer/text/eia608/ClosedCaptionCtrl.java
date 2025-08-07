package com.google.android.exoplayer.text.eia608;

final class ClosedCaptionCtrl extends ClosedCaption {
    public static final byte BACKSPACE;
    public static final byte CARRIAGE_RETURN;
    public static final byte END_OF_CAPTION;
    public static final byte ERASE_DISPLAYED_MEMORY;
    public static final byte ERASE_NON_DISPLAYED_MEMORY;
    public static final byte MID_ROW_CHAN_1;
    public static final byte MID_ROW_CHAN_2;
    public static final byte MISC_CHAN_1;
    public static final byte MISC_CHAN_2;
    public static final byte RESUME_CAPTION_LOADING;
    public static final byte RESUME_DIRECT_CAPTIONING;
    public static final byte ROLL_UP_CAPTIONS_2_ROWS;
    public static final byte ROLL_UP_CAPTIONS_3_ROWS;
    public static final byte ROLL_UP_CAPTIONS_4_ROWS;
    public static final byte TAB_OFFSET_CHAN_1;
    public static final byte TAB_OFFSET_CHAN_2;
    public final byte cc1;
    public final byte cc2;

    protected ClosedCaptionCtrl(byte b, byte b1) {
    }

    public boolean isMidRowCode() {
    }

    public boolean isMiscCode() {
    }

    public boolean isPreambleAddressCode() {
        return this.cc1 >= 16 && this.cc1 <= 0x1F && (this.cc2 >= 0x40 && this.cc2 <= 0x7F);
    }

    public boolean isRepeatable() {
    }

    public boolean isTabOffsetCode() {
    }
}

