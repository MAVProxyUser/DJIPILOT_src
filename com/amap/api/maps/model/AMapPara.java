package com.amap.api.maps.model;

public class AMapPara {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LineCapType extends Enum {
        private static final LineCapType[] $VALUES;
        public static final enum LineCapType LineCapArrow;
        public static final enum LineCapType LineCapButt;
        public static final enum LineCapType LineCapRound;
        public static final enum LineCapType LineCapSquare;
        private int type;

        static {
        }

        private LineCapType(String s, int v, int v1) {
        }

        public int getTypeValue() {
        }

        public static LineCapType valueOf(int v) {
        }

        public static LineCapType valueOf(String s) {
            return (LineCapType)Enum.valueOf(LineCapType.class, s);
        }

        public static LineCapType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LineJoinType extends Enum {
        private static final LineJoinType[] $VALUES;
        public static final enum LineJoinType LineJoinBevel;
        public static final enum LineJoinType LineJoinMiter;
        public static final enum LineJoinType LineJoinRound;
        private int type;

        static {
        }

        private LineJoinType(String s, int v, int v1) {
        }

        public int getTypeValue() {
        }

        public static LineJoinType valueOf(int v) {
        }

        public static LineJoinType valueOf(String s) {
        }

        public static LineJoinType[] values() {
        }
    }

    public static final int DOTTEDLINE_TYPE_CIRCLE;
    public static final int DOTTEDLINE_TYPE_DEFAULT;
    public static final int DOTTEDLINE_TYPE_SQUARE;

}

