package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public abstract class ResourceCursorAdapter extends CursorAdapter {
    private LayoutInflater QQOOOOOOOOO;
    private int adk;
    private int adl;

    @Deprecated
    public ResourceCursorAdapter(Context context0, int v, Cursor cursor0) {
        super(context0, cursor0);
        this.adl = v;
        this.adk = v;
        this.QQOOOOOOOOO = (LayoutInflater)context0.getSystemService("layout_inflater");
    }

    public ResourceCursorAdapter(Context context0, int v, Cursor cursor0, int v1) {
    }

    public ResourceCursorAdapter(Context context0, int v, Cursor cursor0, boolean z) {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public View newDropDownView(Context context0, Cursor cursor0, ViewGroup viewGroup0) {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public View newView(Context context0, Cursor cursor0, ViewGroup viewGroup0) {
    }

    public void setDropDownViewResource(int v) {
    }

    public void setViewResource(int v) {
    }
}

