package com.drew.imaging.jpeg;

import java.util.Collection;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class JpegSegmentType extends Enum {
    public static final enum JpegSegmentType APP0;
    public static final enum JpegSegmentType APP1;
    public static final enum JpegSegmentType APP2;
    public static final enum JpegSegmentType APP3;
    public static final enum JpegSegmentType APP4;
    public static final enum JpegSegmentType APP5;
    public static final enum JpegSegmentType APP6;
    public static final enum JpegSegmentType APP7;
    public static final enum JpegSegmentType APP8;
    public static final enum JpegSegmentType APP9;
    public static final enum JpegSegmentType APPA;
    public static final enum JpegSegmentType APPB;
    public static final enum JpegSegmentType APPC;
    public static final enum JpegSegmentType APPD;
    public static final enum JpegSegmentType APPE;
    public static final enum JpegSegmentType APPF;
    public static final enum JpegSegmentType COM;
    public static final enum JpegSegmentType DAC;
    public static final enum JpegSegmentType DHP;
    public static final enum JpegSegmentType DHT;
    public static final enum JpegSegmentType DNL;
    public static final enum JpegSegmentType DQT;
    public static final enum JpegSegmentType DRI;
    public static final enum JpegSegmentType EXP;
    public static final enum JpegSegmentType JPG;
    public static final enum JpegSegmentType SOF0;
    public static final enum JpegSegmentType SOF1;
    public static final enum JpegSegmentType SOF10;
    public static final enum JpegSegmentType SOF11;
    public static final enum JpegSegmentType SOF13;
    public static final enum JpegSegmentType SOF14;
    public static final enum JpegSegmentType SOF15;
    public static final enum JpegSegmentType SOF2;
    public static final enum JpegSegmentType SOF3;
    public static final enum JpegSegmentType SOF5;
    public static final enum JpegSegmentType SOF6;
    public static final enum JpegSegmentType SOF7;
    public static final enum JpegSegmentType SOF9;
    public static final enum JpegSegmentType SOI;
    public final byte byteValue;
    public final boolean canContainMetadata;
    public static final Collection canContainMetadataTypes;
    private static final JpegSegmentType[] hpb;

    static {
    }

    private JpegSegmentType(String s, int v, byte b, boolean z) {
        super(s, v);
        this.byteValue = b;
        this.canContainMetadata = z;
    }

    public static JpegSegmentType fromByte(byte b) {
    }

    public static JpegSegmentType valueOf(String s) {
    }

    public static JpegSegmentType[] values() {
    }
}

