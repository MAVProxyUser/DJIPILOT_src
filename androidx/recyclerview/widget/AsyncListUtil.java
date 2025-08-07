package androidx.recyclerview.widget;

import android.util.SparseBooleanArray;
import android.util.SparseIntArray;

public class AsyncListUtil {
    public static abstract class DataCallback {
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v) {
        }

        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arg1, int arg2, int arg3);

        public abstract int mJ();

        public int mK() {
        }
    }

    public static abstract class ViewCallback {
        public static final int aAK;
        public static final int aAL;
        public static final int aAM;

        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwww(int[] arg1);

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, int v) {
        }

        public abstract void aL(int arg1);

        public abstract void mL();
    }

    static final boolean DEBUG;
    static final String TAG;
    int aAA;
    int aAB;
    final SparseIntArray aAC;
    private final MainThreadCallback aAD;
    private final BackgroundCallback aAE;
    final Class aAn;
    final int aAo;
    final DataCallback aAp;
    final ViewCallback aAq;
    final TileList aAr;
    final MainThreadCallback aAs;
    final BackgroundCallback aAt;
    final int[] aAu;
    final int[] aAv;
    final int[] aAw;
    boolean aAx;
    private int aAy;
    int aAz;

    public AsyncListUtil(Class class0, int v, DataCallback asyncListUtil$DataCallback0, ViewCallback asyncListUtil$ViewCallback0) {
        this.aAu = new int[2];
        this.aAv = new int[2];
        this.aAw = new int[2];
        this.aAy = 0;
        this.aAz = 0;
        this.aAA = 0;
        this.aAB = this.aAA;
        this.aAC = new SparseIntArray();
        this.aAD = new MainThreadCallback() {
            final AsyncListUtil aAF;

            {
                AsyncListUtil.this = asyncListUtil0;
                super();
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$MainThreadCallback
            public void O00000000(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$MainThreadCallback
            public void O000000000(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$MainThreadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Tile tileList$Tile0) {
            }

            private boolean aF(int v) {
                return v == AsyncListUtil.this.aAB;
            }

            private void mH() {
                for(int v = 0; v < AsyncListUtil.this.aAr.size(); ++v) {
                    Tile tileList$Tile0 = AsyncListUtil.this.aAr.cc(v);
                    AsyncListUtil.this.aAt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(tileList$Tile0);
                }
                AsyncListUtil.this.aAr.clear();
            }
        };
        this.aAE = new BackgroundCallback() {
            private int Uj;
            final AsyncListUtil aAF;
            private Tile aAG;
            final SparseBooleanArray aAH;
            private int aAI;
            private int aAJ;
            private int aAz;

            @Override  // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
            public void O0000000(int v, int v1) {
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tile tileList$Tile0) {
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tile tileList$Tile0) {
                tileList$Tile0.aIP = this.aAG;
                this.aAG = tileList$Tile0;
            }

            @Override  // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
            public void aG(int v) {
            }

            private int aH(int v) {
            }

            private boolean aI(int v) {
            }

            private void aJ(int v) {
            }

            private void aK(int v) {
                while(this.aAH.size() >= 10) {
                    int v1 = this.aAH.keyAt(0);
                    int v2 = this.aAH.keyAt(this.aAH.size() - 1);
                    int v3 = this.aAI - v1;
                    int v4 = v2 - this.aAJ;
                    if(v3 > 0 && (v3 >= v4 || v == 2)) {
                        this.aJ(v1);
                    }
                    else {
                        if(v4 <= 0 || v3 >= v4 && v != 1) {
                            return;
                        }
                        this.aJ(v2);
                    }
                }
            }

            private void log(String s, Object[] arr_object) {
            }

            private Tile mI() {
                Tile tileList$Tile0 = this.aAG;
                if(tileList$Tile0 != null) {
                    this.aAG = tileList$Tile0.aIP;
                    return tileList$Tile0;
                }
                return new Tile(this.aAF.aAn, this.aAF.aAo);
            }
        };
        this.aAn = class0;
        this.aAo = v;
        this.aAp = asyncListUtil$DataCallback0;
        this.aAq = asyncListUtil$ViewCallback0;
        this.aAr = new TileList(this.aAo);
        MessageThreadUtil messageThreadUtil0 = new MessageThreadUtil();
        this.aAs = messageThreadUtil0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aAD);
        this.aAt = messageThreadUtil0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aAE);
        this.refresh();
    }

    public Object getItem(int v) {
    }

    public int getItemCount() {
    }

    void log(String s, Object[] arr_object) {
    }

    private boolean mE() {
    }

    public void mF() {
    }

    void mG() {
    }

    public void refresh() {
    }
}

