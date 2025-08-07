package androidx.constraintlayout.solver;

final class Pools {
    interface Pool {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arg1, int arg2);

        Object acquire();

        boolean release(Object arg1);
    }

    static class SimplePool implements Pool {
        private final Object[] mPool;
        private int mPoolSize;

        SimplePool(int v) {
        }

        @Override  // androidx.constraintlayout.solver.Pools$Pool
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v) {
            if(v > arr_object.length) {
                v = arr_object.length;
            }
            for(int v1 = 0; v1 < v; ++v1) {
                Object object0 = arr_object[v1];
                int v2 = this.mPoolSize;
                Object[] arr_object1 = this.mPool;
                if(v2 < arr_object1.length) {
                    arr_object1[v2] = object0;
                    this.mPoolSize = v2 + 1;
                }
            }
        }

        @Override  // androidx.constraintlayout.solver.Pools$Pool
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

        @Override  // androidx.constraintlayout.solver.Pools$Pool
        public boolean release(Object object0) {
        }
    }

    private static final boolean DEBUG;

}

