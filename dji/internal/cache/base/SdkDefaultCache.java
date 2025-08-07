package dji.internal.cache.base;

import java.util.Map;
import java.util.Set;

public abstract class SdkDefaultCache extends SdkBaseCache {
    protected Map jpg;
    protected Map jph;
    protected Map jpi;

    protected void Kkkkkkkkk(Object object0, Object object1) {
    }

    public void Kkkkkkkkkk(Object object0, Object object1) {
    }

    public void Kkkkkkkkkkk(Object object0, Object object1) {
    }

    protected void Kkkkkkkkkkkk(Object object0, Object object1) {
        SdkCacheObject sdkCacheObject0 = (SdkCacheObject)this.jpi.get(object0);
        if(sdkCacheObject0 == null) {
            sdkCacheObject0 = new SdkCacheObject();
        }
        Object object2 = sdkCacheObject0.getValue();
        if(sdkCacheObject0.eP(object1)) {
            Set set0 = this.eO(object0);
            if(set0 != null) {
                for(Object object3: set0) {
                    ((OnChangeListener)object3).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, object1, object2);
                }
            }
        }
    }

    @Override  // dji.internal.cache.base.SdkBaseCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, OnChangeListener sdkBaseCache$OnChangeListener0) {
    }

    @Override  // dji.internal.cache.base.SdkBaseCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnChangeListener sdkBaseCache$OnChangeListener0) {
    }

    @Override  // dji.internal.cache.base.SdkBaseCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, OnChangeListener sdkBaseCache$OnChangeListener0) {
    }

    @Override  // dji.internal.cache.base.SdkBaseCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ReadResultCallback sdkBaseCache$ReadResultCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, SdkCacheObject sdkCacheObject0) {
    }

    @Override  // dji.internal.cache.base.SdkBaseCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, WriteResultCallback sdkBaseCache$WriteResultCallback0) {
    }

    @Override  // dji.internal.cache.base.SdkBaseCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, OnChangeListener sdkBaseCache$OnChangeListener0) {
        for(int v = 0; v < arr_object.length; ++v) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_object[v], sdkBaseCache$OnChangeListener0);
        }
    }

    protected void clearCache() {
    }

    @Override  // dji.internal.cache.base.SdkBaseCache
    public Set eO(Object object0) {
        return (Set)this.jpg.get(object0);
    }

    public SdkCacheObject eT(Object object0) {
    }

    @Override  // dji.internal.cache.base.SdkBaseCache
    public Object getValue(Object object0) {
    }
}

