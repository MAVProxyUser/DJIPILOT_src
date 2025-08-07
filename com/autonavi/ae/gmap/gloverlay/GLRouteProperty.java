package com.autonavi.ae.gmap.gloverlay;

public class GLRouteProperty {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EAMapRouteTexture extends Enum {
        private static final EAMapRouteTexture[] $VALUES;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_AMBLE;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_ARROW;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_CHARGE;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_CONGESTED;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_DEFAULT;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_FASTER;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_FERRY;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_FREE;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_JAM;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_LIMIT;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_NAVI;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_NONAVI;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_NUMBER;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_OPEN;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_SLOWER;
        public static final enum EAMapRouteTexture AMAP_ROUTE_TEXTURE_WRONG;

        static {
        }

        private EAMapRouteTexture(String s, int v) {
        }

        public static EAMapRouteTexture valueOf(String s) {
        }

        public static EAMapRouteTexture[] values() {
        }
    }

    public EAMapRouteTexture euRouteTexture;
    public boolean isCanCovered;
    public boolean isLineExtract;
    public boolean isUseCap;
    public boolean isUseColor;
    public int mBgColor;
    public int mBgResId;
    public int mBorderLineWidth;
    public float mCapX1;
    public float mCapX2;
    public float mCapY1;
    public float mCapY2;
    public int mFilledColor;
    public int mFilledResId;
    public float mGLStart;
    public int mLineWidth;
    public boolean mShowArrow;
    public int mSimple3DFillResId;
    public float mSimple3DGLStart;
    public float mSimple3DTextureLen;
    public float mSimple3DX1;
    public float mSimple3DX2;
    public float mSimple3DY1;
    public float mSimple3DY2;
    public float mTextureLen;
    public float mX1;
    public float mX2;
    public float mY1;
    public float mY2;
    public boolean mbTexPreMulAlpha;

}

