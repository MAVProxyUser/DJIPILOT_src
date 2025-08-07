package com.loc;

import java.util.List;

public final class cb {
    public static final class a {
        public byte a;
        public String b;
        public da c;
        public da d;
        public da e;
        public List f;
        public List g;

        public static boolean a(da da0, da da1) {
            if(da0 != null && da1 != null) {
                if(((da0 instanceof dc)) && ((da1 instanceof dc))) {
                    return ((dc)da0).j == ((dc)da1).j && ((dc)da0).k == ((dc)da1).k;
                }
                if(((da0 instanceof db)) && ((da1 instanceof db))) {
                    return ((db)da0).l == ((db)da1).l && ((db)da0).k == ((db)da1).k && ((db)da0).j == ((db)da1).j;
                }
                return ((da0 instanceof dd)) && ((da1 instanceof dd)) ? ((dd)da0).j == ((dd)da1).j && ((dd)da0).k == ((dd)da1).k : ((da0 instanceof de)) && ((da1 instanceof de)) && ((de)da0).j == ((de)da1).j && ((de)da0).k == ((de)da1).k;
            }
            return (da0 == null ? 1 : 0) == (da1 == null ? 1 : 0);
        }

        public final void a() {
        }

        @Override
        public final String toString() {
            return "CellInfo{radio=" + ((int)this.a) + ", operator=\'" + this.b + '\'' + ", mainCell=" + this.c + ", mainOldInterCell=" + this.d + ", mainNewInterCell=" + this.e + ", cells=" + this.f + ", historyMainCellList=" + this.g + '}';
        }
    }

    private da a;
    private da b;
    private dg c;
    private a d;
    private final List e;

    final a a(dg dg0, boolean z, byte b, String s, List list0) {
    }
}

