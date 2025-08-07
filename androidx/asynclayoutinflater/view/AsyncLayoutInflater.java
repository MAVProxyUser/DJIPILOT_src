package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pools.SynchronizedPool;
import java.util.concurrent.ArrayBlockingQueue;

public final class AsyncLayoutInflater {
    static class BasicInflater extends LayoutInflater {
        private static final String[] sClassPrefixList;

        static {
        }

        BasicInflater(Context context0) {
            super(context0);
        }

        @Override  // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context0) {
        }

        @Override  // android.view.LayoutInflater
        protected View onCreateView(String s, AttributeSet attributeSet0) throws ClassNotFoundException {
        }
    }

    static class InflateRequest {
        AsyncLayoutInflater uT;
        ViewGroup uU;
        int uV;
        OnInflateFinishedListener uW;
        View view;

    }

    static class InflateThread extends Thread {
        private static final InflateThread uX;
        private ArrayBlockingQueue uY;
        private SynchronizedPool uZ;

        static {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InflateRequest asyncLayoutInflater$InflateRequest0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InflateRequest asyncLayoutInflater$InflateRequest0) {
        }

        public void aL() {
            InflateRequest asyncLayoutInflater$InflateRequest0;
            try {
                asyncLayoutInflater$InflateRequest0 = (InflateRequest)this.uY.take();
            }
            catch(InterruptedException interruptedException0) {
                Log.w("AsyncLayoutInflater", interruptedException0);
                return;
            }
            try {
                asyncLayoutInflater$InflateRequest0.view = asyncLayoutInflater$InflateRequest0.uT.QQOOOOOOOOO.inflate(asyncLayoutInflater$InflateRequest0.uV, asyncLayoutInflater$InflateRequest0.uU, false);
            }
            catch(RuntimeException runtimeException0) {
                Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", runtimeException0);
            }
            Message.obtain(asyncLayoutInflater$InflateRequest0.uT.mHandler, 0, asyncLayoutInflater$InflateRequest0).sendToTarget();
        }

        public InflateRequest aM() {
            InflateRequest asyncLayoutInflater$InflateRequest0 = (InflateRequest)this.uZ.acquire();
            return asyncLayoutInflater$InflateRequest0 == null ? new InflateRequest() : asyncLayoutInflater$InflateRequest0;
        }

        public static InflateThread getInstance() {
        }

        @Override
        public void run() {
        }
    }

    public interface OnInflateFinishedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, int arg2, ViewGroup arg3);
    }

    LayoutInflater QQOOOOOOOOO;
    private static final String TAG;
    Handler mHandler;
    InflateThread uQ;
    private Handler.Callback uR;

    public AsyncLayoutInflater(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ViewGroup viewGroup0, OnInflateFinishedListener asyncLayoutInflater$OnInflateFinishedListener0) {
        if(asyncLayoutInflater$OnInflateFinishedListener0 != null) {
            InflateRequest asyncLayoutInflater$InflateRequest0 = this.uQ.aM();
            asyncLayoutInflater$InflateRequest0.uT = this;
            asyncLayoutInflater$InflateRequest0.uV = v;
            asyncLayoutInflater$InflateRequest0.uU = viewGroup0;
            asyncLayoutInflater$InflateRequest0.uW = asyncLayoutInflater$OnInflateFinishedListener0;
            this.uQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(asyncLayoutInflater$InflateRequest0);
            return;
        }
        throw new NullPointerException("callback argument may not be null!");
    }

    class androidx.asynclayoutinflater.view.AsyncLayoutInflater.1 implements Handler.Callback {
        final AsyncLayoutInflater uS;

        androidx.asynclayoutinflater.view.AsyncLayoutInflater.1(AsyncLayoutInflater asyncLayoutInflater0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

