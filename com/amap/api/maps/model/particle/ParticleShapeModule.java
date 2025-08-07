package com.amap.api.maps.model.particle;

import com.autonavi.amap.mapcore.AbstractNativeInstance;
import com.autonavi.base.amap.mapcore.AMapNativeParticleSystem;

public abstract class ParticleShapeModule extends AbstractNativeInstance {
    protected final int TYPE_DEFAULT;
    protected final int TYPE_RECT;
    protected final int TYPE_SINGLEPOINT;
    protected boolean isUseRatio;
    protected int type;

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void finalize() throws Throwable {
        super.finalize();
        if(this.nativeInstance != 0L) {
            AMapNativeParticleSystem.nativeReleaseParticleShapeModule(this.nativeInstance);
            this.nativeInstance = 0L;
        }
    }

    public abstract float[] getPoint();

    public boolean isUseRatio() {
    }
}

