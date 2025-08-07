package com.bumptech.glide.load.model;

import com.bumptech.glide.util.LruCache;
import java.util.Queue;

public class ModelCache {
    static final class ModelKey {
        private Object bqG;
        private static final Queue bxP;
        private int height;
        private int width;

        static {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
        }

        static ModelKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
        }

        @Override
        public boolean equals(Object object0) {
            return ((object0 instanceof ModelKey)) && this.width == ((ModelKey)object0).width && this.height == ((ModelKey)object0).height && (this.bqG.equals(((ModelKey)object0).bqG));
        }

        @Override
        public int hashCode() {
        }

        public void release() {
        }
    }

    private static final int DEFAULT_SIZE;
    private final LruCache bxN;

    public ModelCache() {
    }

    public ModelCache(int v) {
        this.bxN = new LruCache(v) {
            final ModelCache bxO;

            {
                ModelCache.this = modelCache0;
                super(v);
            }

            @Override  // com.bumptech.glide.util.LruCache
            public void Wwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
            }

            protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModelKey modelCache$ModelKey0, Object object0) {
            }
        };
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1, Object object1) {
    }
}

