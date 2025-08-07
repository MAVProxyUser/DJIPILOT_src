package com.autonavi.ae.gmap.maploader;

public final class Pools {
    public interface Pool {
        Object acquire();

        void destory();

        boolean release(Object arg1);
    }

    public static class SimplePool implements Pool {
        private final Object[] mPool;
        private int mPoolSize;

        public SimplePool(int v) {
        }

        @Override  // com.autonavi.ae.gmap.maploader.Pools$Pool
        public Object acquire() {
        }

        @Override  // com.autonavi.ae.gmap.maploader.Pools$Pool
        public void destory() {
            for(int v = 0; true; ++v) {
                Object[] arr_object = this.mPool;
                if(v >= arr_object.length) {
                    return;
                }
                arr_object[v] = null;
            }
        }

        private boolean isInPool(Object object0) {
        }

        @Override  // com.autonavi.ae.gmap.maploader.Pools$Pool
        public boolean release(Object object0) {
        }
    }

    public static class SynchronizedPool extends SimplePool {
        private final Object mLock;

        public SynchronizedPool(int v) {
        }

        @Override  // com.autonavi.ae.gmap.maploader.Pools$SimplePool
        public Object acquire() {
        }

        @Override  // com.autonavi.ae.gmap.maploader.Pools$SimplePool
        public boolean release(Object object0) {
        }
    }

}

