package com.google.android.exoplayer;

import android.os.Handler;
import com.google.android.exoplayer.upstream.Allocator;
import com.google.android.exoplayer.upstream.NetworkLock;
import java.util.HashMap;
import java.util.List;

public final class DefaultLoadControl implements LoadControl {
    public interface EventListener {
        void onLoadingChanged(boolean arg1);
    }

    static class LoaderState {
        public final int bufferSizeContribution;
        public int bufferState;
        public boolean loading;
        public long nextLoadPositionUs;

        public LoaderState(int v) {
        }
    }

    private static final int ABOVE_HIGH_WATERMARK;
    private static final int BELOW_LOW_WATERMARK;
    private static final int BETWEEN_WATERMARKS;
    public static final float DEFAULT_HIGH_BUFFER_LOAD;
    public static final int DEFAULT_HIGH_WATERMARK_MS;
    public static final float DEFAULT_LOW_BUFFER_LOAD;
    public static final int DEFAULT_LOW_WATERMARK_MS;
    private final Allocator allocator;
    private int bufferState;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private boolean fillingBuffers;
    private final float highBufferLoad;
    private final long highWatermarkUs;
    private final HashMap loaderStates;
    private final List loaders;
    private final float lowBufferLoad;
    private final long lowWatermarkUs;
    private long maxLoadStartPositionUs;
    private boolean streamingPrioritySet;
    private int targetBufferSize;

    public DefaultLoadControl(Allocator allocator0) {
    }

    public DefaultLoadControl(Allocator allocator0, Handler handler0, EventListener defaultLoadControl$EventListener0) {
    }

    public DefaultLoadControl(Allocator allocator0, Handler handler0, EventListener defaultLoadControl$EventListener0, int v, int v1, float f, float f1) {
    }

    static EventListener access$000(DefaultLoadControl defaultLoadControl0) {
    }

    @Override  // com.google.android.exoplayer.LoadControl
    public Allocator getAllocator() {
    }

    private int getBufferState(int v) {
    }

    private int getLoaderBufferState(long v, long v1) {
    }

    private void notifyLoadingChanged(boolean z) {

        class com.google.android.exoplayer.DefaultLoadControl.1 implements Runnable {
            final boolean val$loading;

            com.google.android.exoplayer.DefaultLoadControl.1(DefaultLoadControl defaultLoadControl0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.google.android.exoplayer.LoadControl
    public void register(Object object0, int v) {
    }

    @Override  // com.google.android.exoplayer.LoadControl
    public void trimAllocator() {
    }

    @Override  // com.google.android.exoplayer.LoadControl
    public void unregister(Object object0) {
    }

    @Override  // com.google.android.exoplayer.LoadControl
    public boolean update(Object object0, long v, long v1, boolean z) {
    }

    private void updateControlState() {
        boolean z;
        int v1 = this.bufferState;
        int v3 = 0;
        int v4 = 0;
        for(int v2 = 0; true; ++v2) {
            int v5 = 1;
            if(v2 >= this.loaders.size()) {
                break;
            }
            Object object0 = this.loaders.get(v2);
            LoaderState defaultLoadControl$LoaderState0 = (LoaderState)this.loaderStates.get(object0);
            v3 |= defaultLoadControl$LoaderState0.loading;
            if(defaultLoadControl$LoaderState0.nextLoadPositionUs == -1L) {
                v5 = 0;
            }
            v4 |= v5;
            v1 = Math.max(v1, defaultLoadControl$LoaderState0.bufferState);
        }
        if(!this.loaders.isEmpty() && (v3 != 0 || v4 != 0)) {
            switch(v1) {
                case 1: {
                    z = this.fillingBuffers;
                    break;
                }
                case 2: {
                    z = true;
                    break;
                }
                default: {
                    z = false;
                }
            }
        }
        else {
            z = false;
        }
        this.fillingBuffers = z;
        if((this.fillingBuffers) && !this.streamingPrioritySet) {
            NetworkLock.instance.add(0);
            this.streamingPrioritySet = true;
            this.notifyLoadingChanged(true);
        }
        else if(!this.fillingBuffers && (this.streamingPrioritySet) && v3 == 0) {
            NetworkLock.instance.remove(0);
            this.streamingPrioritySet = false;
            this.notifyLoadingChanged(false);
        }
        this.maxLoadStartPositionUs = -1L;
        if(this.fillingBuffers) {
            for(int v = 0; v < this.loaders.size(); ++v) {
                Object object1 = this.loaders.get(v);
                long v6 = ((LoaderState)this.loaderStates.get(object1)).nextLoadPositionUs;
                if(v6 != -1L && (this.maxLoadStartPositionUs == -1L || v6 < this.maxLoadStartPositionUs)) {
                    this.maxLoadStartPositionUs = v6;
                }
            }
        }
    }
}

