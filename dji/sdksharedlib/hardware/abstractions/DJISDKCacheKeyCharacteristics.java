package dji.sdksharedlib.hardware.abstractions;

public class DJISDKCacheKeyCharacteristics {
    public static class AccessType {
        public static final int SET;
        public static final int lNE;
        public static final int lNF;
        public static final int lNG;
        public static final int lNH;

    }

    public static final int eHb;
    public String key;
    public static final int lMn;
    public static final int lMo;
    public Class[] lNA;
    public int lNB;
    private int lNC;
    private int lND;
    private int lNy;
    public DJISDKCacheUpdateType lNz;
    public Class valueType;

    public DJISDKCacheKeyCharacteristics() {
    }

    public DJISDKCacheKeyCharacteristics(String s, int v, DJISDKCacheUpdateType dJISDKCacheUpdateType0, int v1, int v2, int v3, Class[] arr_class) {
    }

    public DJISDKCacheKeyCharacteristics(String s, int v, DJISDKCacheUpdateType dJISDKCacheUpdateType0, Class[] arr_class) {
    }

    private boolean Kkkkkkkkkkkkkkkkkkkkkkk(Object[] arr_object) {
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkkkkk(Object[] arr_object) {
        if(this.lNA == null) {
            return arr_object.length == 0 ? this.fl(null) : this.fl(arr_object[0]);
        }
        return this.Kkkkkkkkkkkkkkkkkkkkkkk(arr_object);
    }

    public void Tb(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheUpdateType dJISDKCacheUpdateType0, int v1, int v2, int v3, Class[] arr_class) {
    }

    public boolean dSk() {
        return (this.lNy & 1) == 1;
    }

    public boolean dSl() {
    }

    public boolean dSm() {
    }

    public boolean dSn() {
    }

    public boolean dSo() {
    }

    public int dSp() {
    }

    public int dSq() {
    }

    public int dSr() {
    }

    private boolean fl(Object object0) {
    }
}

