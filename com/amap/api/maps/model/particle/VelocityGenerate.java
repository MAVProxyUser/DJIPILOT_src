package com.amap.api.maps.model.particle;

import com.autonavi.amap.mapcore.AbstractNativeInstance;

public abstract class VelocityGenerate extends AbstractNativeInstance {
    protected final int TYPE_DEFAULT;
    protected final int TYPE_RANDOMVELOCITYBETWEENTWOCONSTANTS;
    protected int type;

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void finalize() throws Throwable {
    }

    public abstract float getX();

    public abstract float getY();

    public abstract float getZ();
}

