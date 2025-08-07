package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

public abstract class PagerAdapter {
    private final DataSetObservable aUI;
    private DataSetObserver aUJ;
    public static final int aUK;
    public static final int aUL;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    public Parcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        return null;
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataSetObserver dataSetObserver0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0, ClassLoader classLoader0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
    }

    public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, Object arg2);

    public CharSequence cv(int v) {
        return null;
    }

    public float cw(int v) {
    }

    public abstract int getCount();

    public int getItemPosition(Object object0) {
        return -1;
    }

    public void notifyDataSetChanged() {
    }

    public void o(View view0) {
    }

    @Deprecated
    public void p(View view0) {
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver0) {
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver0) {
    }
}

