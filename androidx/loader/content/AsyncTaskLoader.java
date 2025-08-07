package androidx.loader.content;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

public abstract class AsyncTaskLoader extends Loader {
    final class LoadTask extends ModernAsyncTask implements Runnable {
        private final CountDownLatch asr;
        boolean ass;
        final AsyncTaskLoader ast;

        LoadTask(AsyncTaskLoader asyncTaskLoader0) {
        }

        protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void[] arr_void) {
        }

        @Override  // androidx.loader.content.ModernAsyncTask
        protected Object doInBackground(Object[] arr_object) {
        }

        public void lh() {
            try {
                this.asr.await();
            }
            catch(InterruptedException unused_ex) {
            }
        }

        @Override  // androidx.loader.content.ModernAsyncTask
        protected void onCancelled(Object object0) {
            try {
                this.ast.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, object0);
            }
            catch(Throwable throwable0) {
                this.asr.countDown();
                throw throwable0;
            }
            this.asr.countDown();
        }

        @Override  // androidx.loader.content.ModernAsyncTask
        protected void onPostExecute(Object object0) {
        }

        @Override
        public void run() {
        }
    }

    static final boolean DEBUG;
    static final String TAG;
    private final Executor aqF;
    volatile LoadTask asn;
    volatile LoadTask aso;
    long asp;
    long asq;
    Handler mHandler;

    public AsyncTaskLoader(Context context0) {
    }

    private AsyncTaskLoader(Context context0, Executor executor0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadTask asyncTaskLoader$LoadTask0, Object object0) {
        if(this.asn != asyncTaskLoader$LoadTask0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(asyncTaskLoader$LoadTask0, object0);
            return;
        }
        if(this.isAbandoned()) {
            this.onCanceled(object0);
            return;
        }
        this.commitContentChanged();
        this.asq = SystemClock.uptimeMillis();
        this.asn = null;
        this.deliverResult(object0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadTask asyncTaskLoader$LoadTask0, Object object0) {
    }

    public void cancelLoadInBackground() {
    }

    @Override  // androidx.loader.content.Loader
    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    public boolean isLoadInBackgroundCanceled() {
    }

    void lg() {
    }

    public void lh() {
    }

    public abstract Object loadInBackground();

    @Override  // androidx.loader.content.Loader
    protected boolean onCancelLoad() {
    }

    public void onCanceled(Object object0) {
    }

    @Override  // androidx.loader.content.Loader
    protected void onForceLoad() {
    }

    protected Object onLoadInBackground() {
    }

    public void setUpdateThrottle(long v) {
    }
}

