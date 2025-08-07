package androidx.appcompat.widget;

import android.app.SearchManager;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cursoradapter.widget.ResourceCursorAdapter;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;

class SuggestionsAdapter extends ResourceCursorAdapter implements View.OnClickListener {
    static final class ChildViewCache {
        public final TextView ss;
        public final TextView su;
        public final ImageView sw;
        public final ImageView sx;
        public final ImageView sy;

        public ChildViewCache(View view0) {
        }
    }

    private static final boolean DBG;
    private static final String LOG_TAG;
    static final int ly;
    private boolean mClosed;
    private final SearchView rF;
    private static final int rW;
    static final int rX;
    static final int rY;
    static final int rZ;
    private final SearchableInfo rm;
    private final WeakHashMap rs;
    private final SearchManager se;
    private final Context sf;
    private final int sg;
    private int sh;
    private ColorStateList sj;
    private int sk;
    private int sl;
    private int sm;
    private int so;
    private int sp;
    private int sq;

    public SuggestionsAdapter(Context context0, SearchView searchView0, SearchableInfo searchableInfo0, WeakHashMap weakHashMap0) {
    }

    public void Illlllllllllll(int v) {
    }

    private CharSequence Wwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
        Drawable drawable0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.rm.getSearchActivity());
        return drawable0 == null ? this.mContext.getPackageManager().getDefaultActivityIcon() : drawable0;
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0) throws FileNotFoundException {
        int v1;
        Resources resources0;
        String s = uri0.getAuthority();
        if(!TextUtils.isEmpty(s)) {
            try {
                resources0 = this.mContext.getPackageManager().getResourcesForApplication(s);
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
                throw new FileNotFoundException("No package found for authority: " + uri0);
            }
            List list0 = uri0.getPathSegments();
            if(list0 != null) {
                int v = list0.size();
                if(v == 1) {
                    try {
                        v1 = Integer.parseInt(((String)list0.get(0)));
                        goto label_15;
                    }
                    catch(NumberFormatException unused_ex) {
                        throw new FileNotFoundException("Single path segment is not a resource ID: " + uri0);
                    }
                }
                if(v == 2) {
                    v1 = resources0.getIdentifier(((String)list0.get(1)), ((String)list0.get(0)), s);
                label_15:
                    if(v1 != 0) {
                        return resources0.getDrawable(v1);
                    }
                    throw new FileNotFoundException("No resource found for: " + uri0);
                }
                throw new FileNotFoundException("More than two path segments: " + uri0);
            }
            throw new FileNotFoundException("No path: " + uri0);
        }
        throw new FileNotFoundException("No authority: " + uri0);
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentName componentName0) {
    }

    private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, Drawable drawable0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, CharSequence charSequence0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Drawable drawable0) {
    }

    Cursor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SearchableInfo searchableInfo0, String s, int v) {
    }

    public int ar() {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public void bindView(View view0, Context context0, Cursor cursor0) {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public void changeCursor(Cursor cursor0) {
    }

    public void close() {
        this.changeCursor(null);
        this.mClosed = true;
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public CharSequence convertToString(Cursor cursor0) {
    }

    private Drawable getActivityIcon(ComponentName componentName0) {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public View getDropDownView(int v, View view0, ViewGroup viewGroup0) {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public boolean hasStableIds() {
    }

    @Override  // androidx.cursoradapter.widget.ResourceCursorAdapter
    public View newView(Context context0, Cursor cursor0, ViewGroup viewGroup0) {
    }

    @Override  // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getCursor());
    }

    @Override  // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getCursor());
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public Cursor runQueryOnBackgroundThread(CharSequence charSequence0) {
    }
}

