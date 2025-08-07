package androidx.lifecycle;

class FullLifecycleObserverAdapter implements LifecycleEventObserver {
    private final FullLifecycleObserver aqM;
    private final LifecycleEventObserver aqN;

    FullLifecycleObserverAdapter(FullLifecycleObserver fullLifecycleObserver0, LifecycleEventObserver lifecycleEventObserver0) {
    }

    @Override  // androidx.lifecycle.LifecycleEventObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0, Event lifecycle$Event0) {
        switch(androidx.lifecycle.FullLifecycleObserverAdapter.1.aqO[lifecycle$Event0.ordinal()]) {
            case 1: {
                this.aqM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0);
                goto label_14;
            }
            case 2: {
                this.aqM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0);
                goto label_14;
            }
            case 3: {
                this.aqM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0);
                goto label_14;
            }
            case 4: {
                this.aqM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0);
                goto label_14;
            }
            case 5: {
                this.aqM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0);
                goto label_14;
            }
            case 6: {
                this.aqM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0);
            label_14:
                LifecycleEventObserver lifecycleEventObserver0 = this.aqN;
                if(lifecycleEventObserver0 != null) {
                    lifecycleEventObserver0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0, lifecycle$Event0);
                }
                return;
            }
            case 7: {
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            }
            default: {
                goto label_14;
            }
        }
    }

    class androidx.lifecycle.FullLifecycleObserverAdapter.1 {
        static final int[] aqO;

        static {
        }
    }

}

