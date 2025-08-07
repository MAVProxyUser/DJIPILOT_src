package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import androidx.core.util.DebugUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class Loader {
    public final class ForceLoadContentObserver extends ContentObserver {
        final Loader asF;

        public ForceLoadContentObserver(Loader loader0) {
        }

        @Override  // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override  // android.database.ContentObserver
        public void onChange(boolean z) {
        }
    }

    public interface OnLoadCanceledListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Loader arg1);
    }

    public interface OnLoadCompleteListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Loader arg1, Object arg2);
    }

    OnLoadCanceledListener asA;
    boolean asB;
    boolean asC;
    boolean asD;
    boolean asE;
    OnLoadCompleteListener asz;
    Context mContext;
    int mId;
    boolean mStarted;

    public Loader(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLoadCanceledListener loader$OnLoadCanceledListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, OnLoadCompleteListener loader$OnLoadCompleteListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLoadCanceledListener loader$OnLoadCanceledListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLoadCompleteListener loader$OnLoadCompleteListener0) {
        OnLoadCompleteListener loader$OnLoadCompleteListener1 = this.asz;
        if(loader$OnLoadCompleteListener1 != null) {
            if(loader$OnLoadCompleteListener1 == loader$OnLoadCompleteListener0) {
                this.asz = null;
                return;
            }
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        throw new IllegalStateException("No listener register");
    }

    public void abandon() {
    }

    public boolean cancelLoad() {
    }

    public void commitContentChanged() {
    }

    public String dataToString(Object object0) {
        StringBuilder stringBuilder0 = new StringBuilder(0x40);
        DebugUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, stringBuilder0);
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public void deliverCancellation() {
    }

    public void deliverResult(Object object0) {
    }

    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    public void forceLoad() {
    }

    public Context getContext() {
    }

    public int getId() {
    }

    public boolean isAbandoned() {
        return this.asB;
    }

    public boolean isReset() {
    }

    public boolean isStarted() {
    }

    protected void onAbandon() {
    }

    protected boolean onCancelLoad() {
    }

    public void onContentChanged() {
    }

    protected void onForceLoad() {
    }

    protected void onReset() {
    }

    protected void onStartLoading() {
    }

    protected void onStopLoading() {
    }

    public void reset() {
    }

    public void rollbackContentChanged() {
    }

    public final void startLoading() {
    }

    public void stopLoading() {
    }

    public boolean takeContentChanged() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(0x40);
        DebugUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, stringBuilder0);
        stringBuilder0.append(" id=");
        stringBuilder0.append(this.mId);
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }
}

