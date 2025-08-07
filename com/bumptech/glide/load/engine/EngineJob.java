package com.bumptech.glide.load.engine;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Util;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

class EngineJob implements EngineRunnableManager {
    static class EngineResourceFactory {
        public EngineResource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0, boolean z) {
            return new EngineResource(resource0, z);
        }
    }

    static class MainThreadCallback implements Handler.Callback {
        private MainThreadCallback() {
        }

        MainThreadCallback(com.bumptech.glide.load.engine.EngineJob.1 engineJob$10) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
            if(1 != message0.what && 2 != message0.what) {
                return false;
            }
            EngineJob engineJob0 = (EngineJob)message0.obj;
            if(1 == message0.what) {
                EngineJob.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(engineJob0);
                return true;
            }
            EngineJob.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(engineJob0);
            return true;
        }
    }

    private final boolean bqR;
    private boolean bqc;
    private final ExecutorService brq;
    private final ExecutorService brr;
    private final EngineJobListener bvg;
    private final Key bvl;
    private static final EngineResourceFactory bvm;
    private static final Handler bvn;
    private static final int bvo;
    private static final int bvp;
    private final List bvq;
    private final EngineResourceFactory bvr;
    private Resource bvs;
    private boolean bvt;
    private boolean bvu;
    private Set bvv;
    private EngineRunnable bvw;
    private EngineResource bvx;
    private Exception exception;
    private volatile Future future;

    static {
    }

    public EngineJob(Key key0, ExecutorService executorService0, ExecutorService executorService1, boolean z, EngineJobListener engineJobListener0) {
    }

    public EngineJob(Key key0, ExecutorService executorService0, ExecutorService executorService1, boolean z, EngineJobListener engineJobListener0, EngineResourceFactory engineJob$EngineResourceFactory0) {
    }

    private void BE() {
    }

    private void BF() {
    }

    @Override  // com.bumptech.glide.request.ResourceCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
        this.bvs = resource0;
        EngineJob.bvn.obtainMessage(1, this).sendToTarget();
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceCallback resourceCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceCallback resourceCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EngineJob engineJob0) {
    }

    @Override  // com.bumptech.glide.load.engine.EngineRunnable$EngineRunnableManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EngineRunnable engineRunnable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceCallback resourceCallback0) {
    }

    @Override  // com.bumptech.glide.request.ResourceCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EngineJob engineJob0) {
        engineJob0.BE();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EngineRunnable engineRunnable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceCallback resourceCallback0) {
        Util.DS();
        if(this.bvt) {
            resourceCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bvx);
            return;
        }
        if(this.bvu) {
            resourceCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.exception);
            return;
        }
        this.bvq.add(resourceCallback0);
    }

    void cancel() {
        if(!this.bvu && !this.bvt && !this.bqc) {
            this.bvw.cancel();
            Future future0 = this.future;
            if(future0 != null) {
                future0.cancel(true);
            }
            this.bqc = true;
            this.bvg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.bvl);
        }
    }

    boolean isCancelled() {
    }

    class com.bumptech.glide.load.engine.EngineJob.1 {
    }

}

