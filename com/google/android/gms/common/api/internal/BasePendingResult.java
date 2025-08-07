package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult.StatusListener;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.base.zap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public abstract class BasePendingResult extends PendingResult {
    public static class CallbackHandler extends zap {
        public CallbackHandler() {
            this(Looper.getMainLooper());
        }

        public CallbackHandler(Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }

        public final void zaa(ResultCallback resultCallback0, Result result0) {
        }
    }

    final class zaa {
        private final BasePendingResult zaeb;

        private zaa(BasePendingResult basePendingResult0) {
        }

        zaa(BasePendingResult basePendingResult0, com.google.android.gms.common.api.internal.zap zap0) {
        }

        @Override
        protected final void finalize() throws Throwable {
            BasePendingResult.zab(BasePendingResult.zaa(this.zaeb));
            super.finalize();
        }
    }

    private zaa mResultGuardian;
    private Status mStatus;
    private Result zacj;
    static final ThreadLocal zadn;
    private final Object zado;
    private final CallbackHandler zadp;
    private final WeakReference zadq;
    private final CountDownLatch zadr;
    private final ArrayList zads;
    private ResultCallback zadt;
    private final AtomicReference zadu;
    private volatile boolean zadv;
    private boolean zadw;
    private boolean zadx;
    private ICancelToken zady;
    private volatile zacm zadz;
    private boolean zaea;

    static {
    }

    BasePendingResult() {
    }

    protected BasePendingResult(Looper looper0) {
    }

    protected BasePendingResult(GoogleApiClient googleApiClient0) {
    }

    protected BasePendingResult(CallbackHandler basePendingResult$CallbackHandler0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final void addStatusListener(StatusListener pendingResult$StatusListener0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final Result await() {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final Result await(long v, TimeUnit timeUnit0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public void cancel() {
    }

    protected abstract Result createFailedResult(Status arg1);

    private final Result get() {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public boolean isCanceled() {
    }

    public final boolean isReady() {
        return this.zadr.getCount() == 0L;
    }

    protected final void setCancelToken(ICancelToken iCancelToken0) {
    }

    public final void setResult(Result result0) {
        Object object0 = this.zado;
        synchronized(object0) {
            if(!this.zadx && !this.zadw) {
                this.isReady();
                boolean z = true;
                Preconditions.checkState(!this.isReady(), "Results have already been set");
                if(this.zadv) {
                    z = false;
                }
                Preconditions.checkState(z, "Result has already been consumed");
                this.zaa(result0);
                return;
            }
            BasePendingResult.zab(result0);
            return;
        }
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback resultCallback0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback resultCallback0, long v, TimeUnit timeUnit0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public TransformedResult then(ResultTransform resultTransform0) {
    }

    static Result zaa(BasePendingResult basePendingResult0) {
    }

    private final void zaa(Result result0) {
    }

    public final void zaa(zacs zacs0) {
    }

    public static void zab(Result result0) {
    }

    public final void zab(Status status0) {
    }

    @Override  // com.google.android.gms.common.api.PendingResult
    public final Integer zam() {
    }

    public final boolean zat() {
    }

    public final void zau() {
    }
}

