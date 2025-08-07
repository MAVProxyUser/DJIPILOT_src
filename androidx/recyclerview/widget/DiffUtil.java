package androidx.recyclerview.widget;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class DiffUtil {
    public static abstract class Callback {
        public abstract boolean Il(int arg1, int arg2);

        public abstract boolean Ill(int arg1, int arg2);

        public Object Illl(int v, int v1) {
            return null;
        }

        public abstract int mm();

        public abstract int mn();
    }

    public static class DiffResult {
        private static final int FLAG_IGNORE;
        public static final int NO_POSITION;
        private static final int aBI;
        private static final int aBJ;
        private static final int aBK;
        private static final int aBL;
        private static final int aBM;
        private static final int aBN;
        private final List aBO;
        private final int[] aBP;
        private final int[] aBQ;
        private final Callback aBR;
        private final int aBS;
        private final int aBT;
        private final boolean aBU;

        DiffResult(Callback diffUtil$Callback0, List list0, int[] arr_v, int[] arr_v1, boolean z) {
        }

        private void Wwwwwwwwwwww(int v, int v1, int v2) {
        }

        private void Wwwwwwwwwwwww(int v, int v1, int v2) {
            if(this.aBP[v - 1] != 0) {
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, v2, false);
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ListUpdateCallback listUpdateCallback0, int v, int v1, int v2) {
            if(!this.aBU) {
                listUpdateCallback0.Illlllllllllllll(v, v1);
                return;
            }
            for(int v3 = v1 - 1; v3 >= 0; --v3) {
                int v4 = v2 + v3;
                int v5 = this.aBP[v4] & 0x1F;
            alab1:
                switch(v5) {
                    case 0: {
                        listUpdateCallback0.Illlllllllllllll(v + v3, 1);
                        Iterator iterator0 = list0.iterator();
                        while(true) {
                            if(!iterator0.hasNext()) {
                                break alab1;
                            }
                            Object object0 = iterator0.next();
                            --((PostponedUpdate)object0).aBW;
                        }
                    }
                    case 4: 
                    case 8: {
                        int v6 = this.aBP[v4] >> 5;
                        PostponedUpdate diffUtil$PostponedUpdate0 = DiffResult.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, v6, false);
                        listUpdateCallback0.IIlllllllll(v + v3, diffUtil$PostponedUpdate0.aBW - 1);
                        if(v5 == 4) {
                            listUpdateCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diffUtil$PostponedUpdate0.aBW - 1, 1, this.aBR.Illl(v4, v6));
                        }
                        break;
                    }
                    case 16: {
                        list0.add(new PostponedUpdate(v4, v + v3, true));
                        break;
                    }
                    default: {
                        throw new IllegalStateException("unknown flag for pos " + v4 + " " + Long.toBinaryString(v5));
                    }
                }
            }
        }

        private static PostponedUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, boolean z) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ListUpdateCallback listUpdateCallback0, int v, int v1, int v2) {
            if(!this.aBU) {
                listUpdateCallback0.Illllllllllllllll(v, v1);
                return;
            }
            for(int v3 = v1 - 1; v3 >= 0; --v3) {
                int v4 = v2 + v3;
                int v5 = this.aBQ[v4] & 0x1F;
            alab1:
                switch(v5) {
                    case 0: {
                        listUpdateCallback0.Illllllllllllllll(v, 1);
                        Iterator iterator0 = list0.iterator();
                        while(true) {
                            if(!iterator0.hasNext()) {
                                break alab1;
                            }
                            Object object0 = iterator0.next();
                            ++((PostponedUpdate)object0).aBW;
                        }
                    }
                    case 4: 
                    case 8: {
                        int v6 = this.aBQ[v4] >> 5;
                        listUpdateCallback0.IIlllllllll(DiffResult.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, v6, true).aBW, v);
                        if(v5 == 4) {
                            listUpdateCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, 1, this.aBR.Illl(v6, v4));
                        }
                        break;
                    }
                    case 16: {
                        list0.add(new PostponedUpdate(v4, v, false));
                        break;
                    }
                    default: {
                        throw new IllegalStateException("unknown flag for pos " + v4 + " " + Long.toBinaryString(v5));
                    }
                }
            }
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListUpdateCallback listUpdateCallback0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Adapter recyclerView$Adapter0) {
        }

        public int aR(int v) {
        }

        public int aS(int v) {
        }

        private void mT() {
        }

        private void mU() {
        }

        List mV() {
        }
    }

    public static abstract class ItemCallback {
        public Object Wwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
        }

        public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2);

        public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2);
    }

    static class PostponedUpdate {
        int aBV;
        int aBW;
        boolean aBX;

        public PostponedUpdate(int v, int v1, boolean z) {
        }
    }

    static class Range {
        int aBY;
        int aBZ;
        int aCa;
        int aCb;

        public Range() {
        }

        public Range(int v, int v1, int v2, int v3) {
        }
    }

    static class Snake {
        boolean aBX;
        boolean aCc;
        int size;
        int x;
        int y;

    }

    private static final Comparator aBH;

    static {
    }

    public static DiffResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback diffUtil$Callback0) {
    }

    public static DiffResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback diffUtil$Callback0, boolean z) {
    }

    private static Snake Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback diffUtil$Callback0, int v, int v1, int v2, int v3, int[] arr_v, int[] arr_v1, int v4) {
    }

    final class androidx.recyclerview.widget.DiffUtil.1 implements Comparator {
        androidx.recyclerview.widget.DiffUtil.1() {
            super();
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Snake diffUtil$Snake0, Snake diffUtil$Snake1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

}

