package androidx.paging;

import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class PagedList extends AbstractList {
    public static abstract class BoundaryCallback {
        public void Kkkkkkkkkkk(Object object0) {
        }

        public void Kkkkkkkkkkkk(Object object0) {
        }

        public void lR() {
        }
    }

    public static final class Builder {
        private final DataSource awS;
        private final Config axg;
        private BoundaryCallback axi;
        private Executor axj;
        private Executor aya;
        private Object ayb;

        public Builder(DataSource dataSource0, int v) {
        }

        public Builder(DataSource dataSource0, Config pagedList$Config0) {
        }

        public Builder Kkkkkkkkkk(Object object0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Executor executor0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Executor executor0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundaryCallback pagedList$BoundaryCallback0) {
        }

        public PagedList lS() {
        }
    }

    public static abstract class Callback {
        public abstract void Illllllllllllll(int arg1, int arg2);

        public abstract void Illlllllllllllll(int arg1, int arg2);

        public abstract void Illllllllllllllll(int arg1, int arg2);
    }

    public static class Config {
        public static final class androidx.paging.PagedList.Config.Builder {
            static final int ayh;
            private int ayi;
            private int ayj;
            private int ayk;
            private boolean ayl;
            private int mMaxSize;

            public androidx.paging.PagedList.Config.Builder O0000(boolean z) {
            }

            public androidx.paging.PagedList.Config.Builder av(int v) {
            }

            public androidx.paging.PagedList.Config.Builder aw(int v) {
            }

            public androidx.paging.PagedList.Config.Builder ax(int v) {
                this.ayk = v;
                return this;
            }

            public androidx.paging.PagedList.Config.Builder ay(int v) {
            }

            public Config lT() {
                if(this.ayj < 0) {
                    this.ayj = this.ayi;
                }
                if(this.ayk < 0) {
                    this.ayk = this.ayi * 3;
                }
                if(!this.ayl && this.ayj == 0) {
                    throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0.");
                }
                if(this.mMaxSize != 0x7FFFFFFF && this.mMaxSize < this.ayi + this.ayj * 2) {
                    throw new IllegalArgumentException("Maximum size must be at least pageSize + 2*prefetchDist, pageSize=" + this.ayi + ", prefetchDist=" + this.ayj + ", maxSize=" + this.mMaxSize);
                }
                return new Config(this.ayi, this.ayj, this.ayl, this.ayk, this.mMaxSize);
            }
        }

        public static final int ayc;
        public final int ayd;
        public final int aye;
        public final boolean ayf;
        public final int ayg;
        public final int maxSize;

        Config(int v, int v1, boolean z, int v2, int v3) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LoadState extends Enum {
        public static final enum LoadState DONE;
        public static final enum LoadState ERROR;
        public static final enum LoadState IDLE;
        public static final enum LoadState LOADING;
        public static final enum LoadState RETRYABLE_ERROR;
        private static final LoadState[] aym;

        static {
        }

        private LoadState(String s, int v) {
        }

        public static LoadState valueOf(String s) {
        }

        public static LoadState[] values() {
        }
    }

    public interface LoadStateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType arg1, LoadState arg2, Throwable arg3);
    }

    static abstract class LoadStateManager {
        private LoadState ayn;
        private Throwable ayo;
        private LoadState ayp;
        private Throwable ayq;
        private LoadState ayr;
        private Throwable ays;

        LoadStateManager() {
            this.ayn = LoadState.IDLE;
            this.ayo = null;
            this.ayp = LoadState.IDLE;
            this.ayq = null;
            this.ayr = LoadState.IDLE;
            this.ays = null;
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType pagedList$LoadType0, LoadState pagedList$LoadState0, Throwable throwable0) {
        }

        protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType arg1, LoadState arg2, Throwable arg3);

        public LoadState lU() {
        }

        public LoadState lV() {
        }

        public LoadState lW() {
            return this.ayr;
        }

        public Throwable lX() {
        }

        public Throwable lY() {
        }

        public Throwable lZ() {
            return this.ays;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LoadType extends Enum {
        public static final enum LoadType END;
        public static final enum LoadType REFRESH;
        public static final enum LoadType START;
        private static final LoadType[] ayt;

        static {
        }

        private LoadType(String s, int v) {
        }

        public static LoadType valueOf(String s) {
        }

        public static LoadType[] values() {
            return (LoadType[])LoadType.ayt.clone();
        }
    }

    final Executor awo;
    final LoadStateManager awt;
    final Executor axF;
    final PagedStorage axG;
    int axH;
    Object axI;
    final int axJ;
    boolean axK;
    boolean axL;
    private int axM;
    private int axN;
    private final AtomicBoolean axO;
    private final ArrayList axP;
    final Config axg;
    final BoundaryCallback axi;
    final ArrayList mListeners;

    PagedList(PagedStorage pagedStorage0, Executor executor0, Executor executor1, BoundaryCallback pagedList$BoundaryCallback0, Config pagedList$Config0) {
    }

    void Illllllll(int v, int v1) {
    }

    void Illlllllll(int v, int v1) {
        if(v1 != 0) {
            for(int v2 = this.axP.size() - 1; v2 >= 0; --v2) {
                Callback pagedList$Callback0 = (Callback)((WeakReference)this.axP.get(v2)).get();
                if(pagedList$Callback0 != null) {
                    pagedList$Callback0.Illllllllllllll(v, v1);
                }
            }
        }
    }

    void Illllllllll(int v, int v1) {
    }

    void O00000(boolean z) {

        class androidx.paging.PagedList.3 implements Runnable {
            final PagedList axQ;
            final boolean axX;
            final boolean axY;

            androidx.paging.PagedList.3(boolean z, boolean z1) {
                PagedList.this = pagedList0;
                this.axX = z;
                this.axY = z1;
                super();
            }

            @Override
            public void run() {
                PagedList.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.axX, this.axY);
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadStateListener pagedList$LoadStateListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadStateListener pagedList$LoadStateListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2) {

        class androidx.paging.PagedList.2 implements Runnable {
            final PagedList axQ;
            final boolean axU;
            final boolean axV;
            final boolean axW;

            androidx.paging.PagedList.2(PagedList pagedList0, boolean z, boolean z1, boolean z2) {
            }

            @Override
            public void run() {
                if(this.axU) {
                    this.axQ.axi.lR();
                }
                if(this.axV) {
                    this.axQ.axK = true;
                }
                if(this.axW) {
                    this.axQ.axL = true;
                }
                this.axQ.O00000(false);
            }
        }

    }

    static PagedList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSource dataSource0, Executor executor0, Executor executor1, BoundaryCallback pagedList$BoundaryCallback0, Config pagedList$Config0, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback pagedList$Callback0) {
    }

    abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList arg1, Callback arg2);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Callback pagedList$Callback0) {
    }

    abstract void ap(int arg1);

    public void as(int v) {
    }

    void au(int v) {
    }

    public void detach() {
        this.axO.set(true);
    }

    @Override
    public Object get(int v) {
    }

    public int getLoadedCount() {
    }

    public boolean isDetached() {
    }

    public boolean isImmutable() {
    }

    public abstract DataSource lC();

    public abstract Object lD();

    public List lO() {
        return this.isImmutable() ? this : new SnapshotPagedList(this);
    }

    public Config lP() {
        return this.axg;
    }

    public int lQ() {
    }

    abstract boolean ly();

    public void retry() {
    }

    @Override
    public int size() {
    }

    class androidx.paging.PagedList.4 {
        static final int[] axZ;

        static {
            androidx.paging.PagedList.4.axZ = new int[LoadType.values().length];
            try {
                androidx.paging.PagedList.4.axZ[LoadType.REFRESH.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.paging.PagedList.4.axZ[LoadType.START.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.paging.PagedList.4.axZ[LoadType.END.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }


    class androidx.paging.PagedList.1 extends LoadStateManager {
        final PagedList axQ;

        androidx.paging.PagedList.1() {
            PagedList.this = pagedList0;
            super();
        }

        @Override  // androidx.paging.PagedList$LoadStateManager
        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadType pagedList$LoadType0, LoadState pagedList$LoadState0, Throwable throwable0) {

            class androidx.paging.PagedList.1.1 implements Runnable {
                final LoadType axR;
                final LoadState axS;
                final androidx.paging.PagedList.1 axT;
                final Throwable val$error;

                androidx.paging.PagedList.1.1(androidx.paging.PagedList.1 pagedList$10, LoadType pagedList$LoadType0, LoadState pagedList$LoadState0, Throwable throwable0) {
                }

                @Override
                public void run() {
                    for(int v = PagedList.this.mListeners.size() - 1; v >= 0; --v) {
                        LoadStateListener pagedList$LoadStateListener0 = (LoadStateListener)((WeakReference)PagedList.this.mListeners.get(v)).get();
                        if(pagedList$LoadStateListener0 == null) {
                            PagedList.this.mListeners.remove(v);
                        }
                        else {
                            pagedList$LoadStateListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.axR, this.axS, this.val$error);
                        }
                    }
                }
            }

        }
    }

}

