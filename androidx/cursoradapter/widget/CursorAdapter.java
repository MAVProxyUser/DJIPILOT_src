package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;

public abstract class CursorAdapter extends BaseAdapter implements Filterable, CursorFilterClient {
    class ChangeObserver extends ContentObserver {
        final CursorAdapter adi;

        ChangeObserver(CursorAdapter cursorAdapter0) {
        }

        @Override  // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
        }

        @Override  // android.database.ContentObserver
        public void onChange(boolean z) {
        }
    }

    class MyDataSetObserver extends DataSetObserver {
        final CursorAdapter adi;

        MyDataSetObserver(CursorAdapter cursorAdapter0) {
        }

        @Override  // android.database.DataSetObserver
        public void onChanged() {
        }

        @Override  // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public static final int FLAG_AUTO_REQUERY;
    public static final int FLAG_REGISTER_CONTENT_OBSERVER;
    protected Cursor Oooooooooo;
    protected boolean ada;
    protected boolean adb;
    protected int adc;
    protected ChangeObserver ade;
    protected DataSetObserver adf;
    protected CursorFilter adg;
    protected FilterQueryProvider adh;
    protected Context mContext;

    public CursorAdapter(Context context0, Cursor cursor0) {
    }

    public CursorAdapter(Context context0, Cursor cursor0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, cursor0, v);
    }

    public CursorAdapter(Context context0, Cursor cursor0, boolean z) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, cursor0, (z ? 1 : 2));
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Cursor cursor0, int v) {
    }

    public abstract void bindView(View arg1, Context arg2, Cursor arg3);

    @Override  // androidx.cursoradapter.widget.CursorFilter$CursorFilterClient
    public void changeCursor(Cursor cursor0) {
    }

    @Override  // androidx.cursoradapter.widget.CursorFilter$CursorFilterClient
    public CharSequence convertToString(Cursor cursor0) {
    }

    @Override  // android.widget.Adapter
    public int getCount() {
    }

    @Override  // androidx.cursoradapter.widget.CursorFilter$CursorFilterClient
    public Cursor getCursor() {
    }

    @Override  // android.widget.BaseAdapter
    public View getDropDownView(int v, View view0, ViewGroup viewGroup0) {
    }

    @Override  // android.widget.Filterable
    public Filter getFilter() {
    }

    public FilterQueryProvider getFilterQueryProvider() {
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
    }

    @Override  // android.widget.BaseAdapter
    public boolean hasStableIds() {
        return true;
    }

    protected void init(Context context0, Cursor cursor0, boolean z) {
    }

    public View newDropDownView(Context context0, Cursor cursor0, ViewGroup viewGroup0) {
        return this.newView(context0, cursor0, viewGroup0);
    }

    public abstract View newView(Context arg1, Cursor arg2, ViewGroup arg3);

    protected void onContentChanged() {
    }

    @Override  // androidx.cursoradapter.widget.CursorFilter$CursorFilterClient
    public Cursor runQueryOnBackgroundThread(CharSequence charSequence0) {
    }

    public void setFilterQueryProvider(FilterQueryProvider filterQueryProvider0) {
    }

    public Cursor swapCursor(Cursor cursor0) {
    }
}

