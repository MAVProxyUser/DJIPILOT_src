package androidx.fragment.app;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

class FragmentTransition {
    static class FragmentContainerTransition {
        public BackStackRecord apA;
        public Fragment apv;
        public boolean apw;
        public BackStackRecord apx;
        public Fragment apy;
        public boolean apz;

    }

    private static final int[] aoX;
    private static final FragmentTransitionImpl aoY;
    private static final FragmentTransitionImpl aoZ;

    static {
    }

    static ArrayMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, ArrayMap arrayMap0, Object object0, FragmentContainerTransition fragmentTransition$FragmentContainerTransition0) {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, ViewGroup viewGroup0, View view0, ArrayMap arrayMap0, FragmentContainerTransition fragmentTransition$FragmentContainerTransition0, ArrayList arrayList0, ArrayList arrayList1, Object object0, Object object1) {

        final class androidx.fragment.app.FragmentTransition.4 implements Runnable {
            final Object apb;
            final FragmentTransitionImpl apc;
            final View apd;
            final Fragment ape;
            final ArrayList apf;
            final Fragment apj;
            final boolean apl;
            final ArrayMap apq;
            final Object apr;
            final FragmentContainerTransition aps;
            final ArrayList apt;
            final Rect apu;

            androidx.fragment.app.FragmentTransition.4(FragmentTransitionImpl fragmentTransitionImpl0, ArrayMap arrayMap0, Object object0, FragmentContainerTransition fragmentTransition$FragmentContainerTransition0, ArrayList arrayList0, View view0, Fragment fragment0, Fragment fragment1, boolean z, ArrayList arrayList1, Object object1, Rect rect0) {
            }

            @Override
            public void run() {
                ArrayMap arrayMap0 = FragmentTransition.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.apc, this.apq, this.apr, this.aps);
                if(arrayMap0 != null) {
                    Collection collection0 = arrayMap0.values();
                    this.apf.addAll(collection0);
                    this.apf.add(this.apd);
                }
                FragmentTransition.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ape, this.apj, this.apl, arrayMap0, false);
                Object object0 = this.apr;
                if(object0 != null) {
                    this.apc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, this.apt, this.apf);
                    View view0 = FragmentTransition.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayMap0, this.aps, this.apb, this.apl);
                    if(view0 != null) {
                        this.apc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, this.apu);
                    }
                }
            }
        }

    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, Fragment fragment0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackStackRecord backStackRecord0, SparseArray sparseArray0, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManagerImpl fragmentManagerImpl0, int v, FragmentContainerTransition fragmentTransition$FragmentContainerTransition0, View view0, ArrayMap arrayMap0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayMap arrayMap0, FragmentContainerTransition fragmentTransition$FragmentContainerTransition0, Object object0, boolean z) {
    }

    private static ArrayMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ArrayList arrayList0, ArrayList arrayList1, int v1, int v2) {
    }

    private static ArrayMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, ArrayMap arrayMap0, Object object0, FragmentContainerTransition fragmentTransition$FragmentContainerTransition0) {
    }

    private static FragmentContainerTransition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentContainerTransition fragmentTransition$FragmentContainerTransition0, SparseArray sparseArray0, int v) {
    }

    private static FragmentTransitionImpl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Fragment fragment1) {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, ViewGroup viewGroup0, View view0, ArrayMap arrayMap0, FragmentContainerTransition fragmentTransition$FragmentContainerTransition0, ArrayList arrayList0, ArrayList arrayList1, Object object0, Object object1) {

        final class androidx.fragment.app.FragmentTransition.3 implements Runnable {
            final FragmentTransitionImpl apc;
            final Fragment ape;
            final Fragment apj;
            final boolean apl;
            final ArrayMap apm;
            final View apn;
            final Rect apo;

            androidx.fragment.app.FragmentTransition.3(Fragment fragment0, Fragment fragment1, boolean z, ArrayMap arrayMap0, View view0, FragmentTransitionImpl fragmentTransitionImpl0, Rect rect0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, Fragment fragment0, Fragment fragment1, boolean z) {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, Fragment fragment0, boolean z) {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, Object object0, Object object1, Object object2, Fragment fragment0, boolean z) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayMap arrayMap0, String s) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, Object object0, Fragment fragment0, ArrayList arrayList0, View view0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayMap arrayMap0, ArrayMap arrayMap1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackStackRecord backStackRecord0, SparseArray sparseArray0, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackStackRecord backStackRecord0, Op backStackRecord$Op0, SparseArray sparseArray0, boolean z, boolean z1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Fragment fragment1, boolean z, ArrayMap arrayMap0, boolean z1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManagerImpl fragmentManagerImpl0, int v, FragmentContainerTransition fragmentTransition$FragmentContainerTransition0, View view0, ArrayMap arrayMap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManagerImpl fragmentManagerImpl0, ArrayList arrayList0, ArrayList arrayList1, int v, int v1, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, ViewGroup viewGroup0, Fragment fragment0, View view0, ArrayList arrayList0, Object object0, ArrayList arrayList1, Object object1, ArrayList arrayList2) {
        OneShotPreDrawListener.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, new Runnable(object0, fragmentTransitionImpl0, view0, fragment0, arrayList0, arrayList1, arrayList2, object1) {
            final ArrayList apa;
            final Object apb;
            final FragmentTransitionImpl apc;
            final View apd;
            final Fragment ape;
            final ArrayList apf;
            final ArrayList apg;
            final Object aph;

            @Override
            public void run() {
            }
        });
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, Object object0, Fragment fragment0, ArrayList arrayList0) {

        final class androidx.fragment.app.FragmentTransition.1 implements Runnable {
            final ArrayList apa;

            androidx.fragment.app.FragmentTransition.1(ArrayList arrayList0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, Object object0, Object object1, ArrayMap arrayMap0, boolean z, BackStackRecord backStackRecord0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayMap arrayMap0, Collection collection0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentTransitionImpl fragmentTransitionImpl0, List list0) {
    }

    private static FragmentTransitionImpl ku() {
    }

    static boolean kv() {
        return FragmentTransition.aoY != null || FragmentTransition.aoZ != null;
    }
}

