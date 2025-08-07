package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.ArrayList;
import java.util.List;

public class DataFlycGetPushNewUnlimitState extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ValidWhiteListAreaType extends Enum {
        private static final ValidWhiteListAreaType[] $VALUES;
        public static final enum ValidWhiteListAreaType CIRCLE;
        public static final enum ValidWhiteListAreaType NON;
        public static final enum ValidWhiteListAreaType OTHER;
        public static final enum ValidWhiteListAreaType POLYGON;
        private int data;

        static {
        }

        private ValidWhiteListAreaType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ValidWhiteListAreaType find(int v) {
        }

        public int value() {
        }

        public static ValidWhiteListAreaType valueOf(String s) {
            return (ValidWhiteListAreaType)Enum.valueOf(ValidWhiteListAreaType.class, s);
        }

        public static ValidWhiteListAreaType[] values() {
        }
    }

    public static class WhiteListPushCircle {
        public int mHeightLimit;
        public double mLat;
        public double mLng;
        public int mRadius;

    }

    public static class WhiteListPushPolygon {
        public int mHeightLimit;
        public List mLats;
        public List mLngs;
        public int mPointNum;

        public WhiteListPushPolygon() {
            this.mLats = new ArrayList();
            this.mLngs = new ArrayList();
        }
    }

    private static final int LENGTH_HEADER;
    private static DataFlycGetPushNewUnlimitState instance;
    private boolean isCurDataChanged;
    private List mUnlockAreaIds;
    private List mUnlockCountryCode;
    private WhiteListPushCircle mWhiteListPushCircle;
    private WhiteListPushPolygon mWhiteListPushPolygon;

    private DataFlycGetPushNewUnlimitState() {
        this.isCurDataChanged = false;
        this.mUnlockAreaIds = new ArrayList();
        this.mUnlockCountryCode = new ArrayList();
        this.mWhiteListPushCircle = new WhiteListPushCircle();
        this.mWhiteListPushPolygon = new WhiteListPushPolygon();
        this.isPushLosed = true;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private void extractUnlockAreaIds() {
    }

    private void extractUnlockCountryCodes() {
        if(!this.isCurDataChanged) {
            return;
        }
        this.mUnlockCountryCode.clear();
        int v = this.getUnlockCountryNum();
        int v1 = this.getUnlockAreaNum() * 4 + 5;
        for(int v2 = 0; v2 < v && v1 < this._recData.length; ++v2) {
            int v3 = (int)(((Integer)this.get(v1, 2, Integer.class)));
            this.mUnlockCountryCode.add(Integer.valueOf(v3));
            v1 += 2;
        }
    }

    private void extractWhiteListPushData() {
    }

    public int getHeightLimit() {
        return ((int)(((Integer)this.get(1, 2, Integer.class)))) >> 1;
    }

    public static DataFlycGetPushNewUnlimitState getInstance() {
    }

    public List getUnlockAreaIds() {
    }

    public int getUnlockAreaNum() {
    }

    public List getUnlockCountryCode() {
    }

    public int getUnlockCountryNum() {
    }

    public ValidWhiteListAreaType getValidWhiteListType() {
    }

    public int getVersion() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public WhiteListPushCircle getWhiteListPushCircle() {
        return this.mWhiteListPushCircle;
    }

    public WhiteListPushPolygon getWhiteListPushPolygon() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isUnlockHeightLimit() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void post() {
        this.extractUnlockAreaIds();
        this.extractUnlockCountryCodes();
        this.extractWhiteListPushData();
        super.post();
    }
}

