package com.bumptech.glide.load.engine;

import android.os.Looper;
import com.bumptech.glide.load.Key;

class EngineResource implements Resource {
    interface ResourceListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key arg1, EngineResource arg2);
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww;
    private final boolean bqR;
    private ResourceListener bvF;
    private int bvG;
    private Key bvl;
    private final Resource bvs;

    EngineResource(Resource resource0, boolean z) {
    }

    boolean BH() {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0, ResourceListener engineResource$ResourceListener0) {
        this.bvl = key0;
        this.bvF = engineResource$ResourceListener0;
    }

    void acquire() {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwww) {
            if(Looper.getMainLooper().equals(Looper.myLooper())) {
                ++this.bvG;
                return;
            }
            throw new IllegalThreadStateException("Must call acquire on the main thread");
        }
        throw new IllegalStateException("Cannot acquire a recycled resource");
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public Object get() {
        return this.bvs.get();
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public int getSize() {
        return this.bvs.getSize();
    }

    @Override  // com.bumptech.glide.load.engine.Resource
    public void recycle() {
    }

    void release() {
    }
}

