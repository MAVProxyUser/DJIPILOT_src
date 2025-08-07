package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.os.CancellationSignal;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class CursorLoader extends AsyncTaskLoader {
    Cursor Oooooooooo;
    final ForceLoadContentObserver asu;
    String asv;
    String[] asw;
    String asx;
    CancellationSignal asy;
    String[] mProjection;
    Uri mUri;

    public CursorLoader(Context context0) {
        super(context0);
        this.asu = new ForceLoadContentObserver(this);
    }

    public CursorLoader(Context context0, Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1) {
    }

    @Override  // androidx.loader.content.AsyncTaskLoader
    public void cancelLoadInBackground() {
    }

    public void deliverResult(Cursor cursor0) {
    }

    @Override  // androidx.loader.content.Loader
    public void deliverResult(Object object0) {
        this.deliverResult(((Cursor)object0));
    }

    @Override  // androidx.loader.content.AsyncTaskLoader
    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    public String[] getProjection() {
    }

    public String getSelection() {
    }

    public String[] getSelectionArgs() {
    }

    public String getSortOrder() {
        return this.asx;
    }

    public Uri getUri() {
    }

    public Cursor loadInBackground() {
    }

    @Override  // androidx.loader.content.AsyncTaskLoader
    public Object loadInBackground() {
    }

    public void onCanceled(Cursor cursor0) {
    }

    @Override  // androidx.loader.content.AsyncTaskLoader
    public void onCanceled(Object object0) {
    }

    @Override  // androidx.loader.content.Loader
    protected void onReset() {
    }

    @Override  // androidx.loader.content.Loader
    protected void onStartLoading() {
    }

    @Override  // androidx.loader.content.Loader
    protected void onStopLoading() {
    }

    public void setProjection(String[] arr_s) {
        this.mProjection = arr_s;
    }

    public void setSelection(String s) {
        this.asv = s;
    }

    public void setSelectionArgs(String[] arr_s) {
    }

    public void setSortOrder(String s) {
    }

    public void setUri(Uri uri0) {
    }
}

