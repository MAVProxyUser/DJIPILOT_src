package dji.midware.tlv;

import android.util.SparseArray;

public class DJIMapBasePack {
    public static class MapBaseItem {
        public float ljE;
        public long offset;
        public int type;

        public MapBaseItem() {
        }

        public MapBaseItem(int v, float f, long v1) {
        }

        public static MapBaseItem dHd() {
        }

        public int length() {
        }

        @Override
        public String toString() {
        }
    }

    public int ljA;
    public int ljB;
    protected final SparseArray ljC;
    public short ljD;
    public DJISTLVBasePack ljz;

    public MapBaseItem RU(int v) {
        return (MapBaseItem)this.ljC.get(v);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBaseItem dJIMapBasePack$MapBaseItem0) {
        synchronized(this) {
            this.ljC.put(this.dHc(), dJIMapBasePack$MapBaseItem0);
        }
    }

    public static DJIMapBasePack dHb() {
    }

    public int dHc() {
    }

    @Override
    public String toString() {
    }
}

