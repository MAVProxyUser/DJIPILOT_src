package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public abstract class FragmentTransitionImpl {
    public abstract Object Kkkkkkkkkkkkkkkkkkkkkkk(Object arg1);

    public abstract Object Kkkkkkkkkkkkkkkkkkkkkkkk(Object arg1);

    public abstract boolean Kkkkkkkkkkkkkkkkkkkkkkkkk(Object arg1);

    public static boolean Wwwwwwwwwwwwwwwwwwwwwww(List list0) {
    }

    ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, View arg2);

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Rect rect0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, View arg2);

    public abstract Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2, Object arg3);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Rect arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, View arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, View arg2, ArrayList arg3);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, ArrayList arg2, ArrayList arg3);

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, String s) {
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(!s.equals(map$Entry0.getValue())) {
                continue;
            }
            return (String)map$Entry0.getKey();
        }
        return null;
    }

    protected static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, View view0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, View view0, int v) {
    }

    public abstract Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2, Object arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ArrayList arrayList0, ArrayList arrayList1, ArrayList arrayList2, Map map0) {

        class androidx.fragment.app.FragmentTransitionImpl.1 implements Runnable {
            final int apE;
            final ArrayList apF;
            final ArrayList apG;
            final FragmentTransitionImpl apH;
            final ArrayList apf;
            final ArrayList apt;

            androidx.fragment.app.FragmentTransitionImpl.1(FragmentTransitionImpl fragmentTransitionImpl0, int v, ArrayList arrayList0, ArrayList arrayList1, ArrayList arrayList2, ArrayList arrayList3) {
            }

            @Override
            public void run() {
                for(int v = 0; v < this.apE; ++v) {
                    ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)this.apf.get(v)), ((String)this.apF.get(v)));
                    ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)this.apt.get(v)), ((String)this.apG.get(v)));
                }
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ArrayList arrayList0, Map map0) {

        class androidx.fragment.app.FragmentTransitionImpl.2 implements Runnable {
            final FragmentTransitionImpl apH;
            final Map apI;
            final ArrayList apf;

            androidx.fragment.app.FragmentTransitionImpl.2(FragmentTransitionImpl fragmentTransitionImpl0, ArrayList arrayList0, Map map0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup arg1, Object arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, ArrayList arrayList0, Map map0) {

        class androidx.fragment.app.FragmentTransitionImpl.3 implements Runnable {
            final FragmentTransitionImpl apH;
            final Map apI;
            final ArrayList apf;

            androidx.fragment.app.FragmentTransitionImpl.3(FragmentTransitionImpl fragmentTransitionImpl0, ArrayList arrayList0, Map map0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, View arg2, ArrayList arg3);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2, ArrayList arg3, Object arg4, ArrayList arg5, Object arg6, ArrayList arg7);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, ArrayList arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, ArrayList arg2, ArrayList arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, View view0) {
        if(view0.getVisibility() == 0) {
            if((view0 instanceof ViewGroup)) {
                if(ViewGroupCompat.Wwwwwwwwwwwwwwwwwwwwwwwww(((ViewGroup)view0))) {
                    arrayList0.add(((ViewGroup)view0));
                    return;
                }
                int v = ((ViewGroup)view0).getChildCount();
                for(int v1 = 0; v1 < v; ++v1) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, ((ViewGroup)view0).getChildAt(v1));
                }
            }
            else {
                arrayList0.add(view0);
            }
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, View view0) {
    }
}

