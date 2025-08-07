package com.bumptech.glide.load.engine;

import android.os.MessageQueue.IdleHandler;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.cache.DiskCache.Factory;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.MemoryCache.ResourceRemovedListener;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.provider.DataLoadProvider;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Util;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class Engine implements EngineJobListener, ResourceListener, ResourceRemovedListener {
    static class EngineJobFactory {
        private final ExecutorService brq;
        private final ExecutorService brr;
        private final EngineJobListener bvg;

        public EngineJobFactory(ExecutorService executorService0, ExecutorService executorService1, EngineJobListener engineJobListener0) {
        }

        public EngineJob Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0, boolean z) {
        }
    }

    static class LazyDiskCacheProvider implements DiskCacheProvider {
        private volatile DiskCache buN;
        private final Factory bvh;

        public LazyDiskCacheProvider(Factory diskCache$Factory0) {
        }

        @Override  // com.bumptech.glide.load.engine.DecodeJob$DiskCacheProvider
        public DiskCache BC() {
        }
    }

    public static class LoadStatus {
        private final EngineJob bvi;
        private final ResourceCallback bvj;

        public LoadStatus(ResourceCallback resourceCallback0, EngineJob engineJob0) {
            this.bvj = resourceCallback0;
            this.bvi = engineJob0;
        }

        public void cancel() {
        }
    }

    static class RefQueueIdleHandler implements MessageQueue.IdleHandler {
        private final Map bvc;
        private final ReferenceQueue bvk;

        public RefQueueIdleHandler(Map map0, ReferenceQueue referenceQueue0) {
        }

        @Override  // android.os.MessageQueue$IdleHandler
        public boolean queueIdle() {
        }
    }

    static class ResourceWeakReference extends WeakReference {
        private final Key bvl;

        public ResourceWeakReference(Key key0, EngineResource engineResource0, ReferenceQueue referenceQueue0) {
        }

        static Key Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceWeakReference engine$ResourceWeakReference0) {
            return engine$ResourceWeakReference0.bvl;
        }
    }

    private static final String TAG;
    private final Map buY;
    private final EngineKeyFactory buZ;
    private final MemoryCache bva;
    private final EngineJobFactory bvb;
    private final Map bvc;
    private final ResourceRecycler bvd;
    private final LazyDiskCacheProvider bve;
    private ReferenceQueue bvf;

    public Engine(MemoryCache memoryCache0, Factory diskCache$Factory0, ExecutorService executorService0, ExecutorService executorService1) {
    }

    Engine(MemoryCache memoryCache0, Factory diskCache$Factory0, ExecutorService executorService0, ExecutorService executorService1, Map map0, EngineKeyFactory engineKeyFactory0, Map map1, EngineJobFactory engine$EngineJobFactory0, ResourceRecycler resourceRecycler0) {
    }

    private ReferenceQueue BD() {
    }

    private EngineResource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
        Resource resource0 = this.bva.Wwwwwwwwwwwwwwwwwwwwwwww(key0);
        if(resource0 == null) {
            return null;
        }
        return (resource0 instanceof EngineResource) ? ((EngineResource)resource0) : new EngineResource(resource0, true);
    }

    @Override  // com.bumptech.glide.load.engine.cache.MemoryCache$ResourceRemovedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0) {
        Util.DS();
        if((resource0 instanceof EngineResource)) {
            ((EngineResource)resource0).release();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    private EngineResource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0, boolean z) {
    }

    @Override  // com.bumptech.glide.load.engine.EngineResource$ResourceListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0, EngineResource engineResource0) {
    }

    private EngineResource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v, Key key0) {
    }

    public LoadStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0, int v, int v1, DataFetcher dataFetcher0, DataLoadProvider dataLoadProvider0, Transformation transformation0, ResourceTranscoder resourceTranscoder0, Priority priority0, boolean z, DiskCacheStrategy diskCacheStrategy0, ResourceCallback resourceCallback0) {
    }

    @Override  // com.bumptech.glide.load.engine.EngineJobListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0, EngineResource engineResource0) {
    }

    @Override  // com.bumptech.glide.load.engine.EngineJobListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EngineJob engineJob0, Key key0) {
    }

    public void clearDiskCache() {
    }
}

