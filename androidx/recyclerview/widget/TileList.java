package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

class TileList {
    public static class Tile {
        public int aAz;
        public final Object[] aIN;
        public int aIO;
        Tile aIP;

        public Tile(Class class0, int v) {
            this.aIN = (Object[])Array.newInstance(class0, v);
        }

        boolean ce(int v) {
        }

        Object cf(int v) {
        }
    }

    final int aAo;
    private final SparseArray aIL;
    Tile aIM;

    public TileList(int v) {
    }

    public Tile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tile tileList$Tile0) {
    }

    public Object cb(int v) {
    }

    public Tile cc(int v) {
    }

    public Tile cd(int v) {
        Tile tileList$Tile0 = (Tile)this.aIL.get(v);
        if(this.aIM == tileList$Tile0) {
            this.aIM = null;
        }
        this.aIL.delete(v);
        return tileList$Tile0;
    }

    public void clear() {
    }

    public int size() {
    }
}

