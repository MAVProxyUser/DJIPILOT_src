package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.executor.Prioritized;
import com.bumptech.glide.request.ResourceCallback;

class EngineRunnable implements Prioritized, Runnable {
    interface EngineRunnableManager extends ResourceCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EngineRunnable arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Stage extends Enum {
        public static final enum Stage bvK;
        public static final enum Stage bvL;
        private static final Stage[] bvM;

        static {
            Stage.bvK = new Stage("CACHE", 0);
            Stage.bvL = new Stage("SOURCE", 1);
            Stage.bvM = new Stage[]{Stage.bvK, Stage.bvL};
        }

        private Stage(String s, int v) {
        }

        public static Stage valueOf(String s) {
        }

        public static Stage[] values() {
        }
    }

    private static final String TAG;
    private volatile boolean bqc;
    private final EngineRunnableManager bvH;
    private final DecodeJob bvI;
    private Stage bvJ;
    private final Priority priority;

    public EngineRunnable(EngineRunnableManager engineRunnable$EngineRunnableManager0, DecodeJob decodeJob0, Priority priority0) {
    }

    private Resource BA() throws Exception {
    }

    private boolean BI() {
    }

    private Resource BJ() throws Exception {
    }

    private Resource BK() throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    public void cancel() {
    }

    @Override  // com.bumptech.glide.load.engine.executor.Prioritized
    public int getPriority() {
        return this.priority.ordinal();
    }

    @Override
    public void run() {
    }
}

