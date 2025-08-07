package androidx.core.util;

public final class Pools {
    public interface Pool {
        Object acquire();

        boolean release(Object arg1);
    }

    public static class SimplePool implements Pool {
        private final Object[] mPool;
        private int mPoolSize;

        public SimplePool(int v) {
            if(v > 0) {
                this.mPool = new Object[v];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override  // androidx.core.util.Pools$Pool
        public Object acquire() {
            int v = this.mPoolSize;
            if(v > 0) {
                Object object0 = this.mPool[v - 1];
                this.mPool[v - 1] = null;
                this.mPoolSize = v - 1;
                return object0;
            }
            return null;
        }

        private boolean isInPool(Object object0) {
        }

        @Override  // androidx.core.util.Pools$Pool
        public boolean release(Object object0) {
            if(!this.isInPool(object0)) {
                int v = this.mPoolSize;
                Object[] arr_object = this.mPool;
                if(v < arr_object.length) {
                    arr_object[v] = object0;
                    this.mPoolSize = v + 1;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("Already in the pool!");
        }
    }

    public static class SynchronizedPool extends SimplePool {
        private final Object mLock;

        public SynchronizedPool(int v) {
            super(v);
            this.mLock = new Object();
        }

        @Override  // androidx.core.util.Pools$SimplePool
        public Object acquire() {
        }

        @Override  // androidx.core.util.Pools$SimplePool
        public boolean release(Object object0) {
            Object object1 = this.mLock;
            synchronized(object1) {
                return super.release(object0);
            }
        }
    }

}

