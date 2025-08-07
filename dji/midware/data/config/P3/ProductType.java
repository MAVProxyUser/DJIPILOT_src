package dji.midware.data.config.P3;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ProductType extends Enum {
    public static final enum ProductType A2;
    public static final enum ProductType A3;
    public static final enum ProductType AG405;
    public static final enum ProductType BigBanana;
    public static final enum ProductType CS60_BATTERY_BOX;
    public static final enum ProductType GD610_DUAL;
    public static final enum ProductType GD610_TRIPLE;
    public static final enum ProductType Grape2;
    public static final enum ProductType KumquatS;
    public static final enum ProductType KumquatX;
    public static final enum ProductType Longan;
    public static final enum ProductType LonganMobile;
    public static final enum ProductType LonganMobile2;
    public static final enum ProductType LonganPro;
    public static final enum ProductType LonganRaw;
    public static final enum ProductType LonganZoom;
    public static final enum ProductType M200;
    public static final enum ProductType M210;
    public static final enum ProductType M210RTK;
    public static final enum ProductType Mammoth;
    public static final enum ProductType N1;
    public static final enum ProductType N3;
    public static final enum ProductType None;
    public static final enum ProductType OTHER;
    public static final enum ProductType Olives;
    public static final enum ProductType Orange;
    public static final enum ProductType Orange2;
    public static final enum ProductType OrangeCV600;
    public static final enum ProductType OrangeRAW;
    public static final enum ProductType P34K;
    public static final enum ProductType P4M;
    public static final enum ProductType PM420;
    public static final enum ProductType PM420PRO;
    public static final enum ProductType PM420PRO_RTK;
    public static final enum ProductType PM430PRO_RTK;
    public static final enum ProductType PM820;
    public static final enum ProductType PM820PRO;
    public static final enum ProductType Pomato;
    public static final enum ProductType PomatoRTK;
    public static final enum ProductType PomatoSDR;
    public static final enum ProductType Potato;
    public static final enum ProductType RM500;
    public static final enum ProductType Tomato;
    public static final enum ProductType WM230;
    public static final enum ProductType WM240;
    public static final enum ProductType WM245;
    public static final enum ProductType WM247;
    private int data;
    private boolean isCompleteMachine;
    private boolean isFromWifi;
    private boolean isGDR;
    private static final ProductType[] kei;
    public static final enum ProductType litchiC;
    public static final enum ProductType litchiS;
    public static final enum ProductType litchiX;
    private String name;

    static {
    }

    private ProductType(String s, int v, int v1, String s1) {
    }

    private ProductType(String s, int v, int v1, String s1, boolean z) {
    }

    private ProductType(String s, int v, int v1, String s1, boolean z, boolean z1) {
    }

    private ProductType(String s, int v, int v1, String s1, boolean z, boolean z1, boolean z2) {
    }

    public boolean _equals(int v) {
    }

    public String _name() {
    }

    public static ProductType find(int v) {
    }

    public boolean isCompleteMachine() {
    }

    public boolean isFromWifi() {
    }

    public boolean isGDR() {
    }

    public static boolean isValidType(ProductType productType0) {
        return productType0 != null && ProductType.None != productType0 && ProductType.OTHER != productType0;
    }

    @Override
    public String toString() {
    }

    public int value() {
        return this.data;
    }

    public static ProductType valueOf(String s) {
    }

    public static ProductType[] values() {
    }
}

