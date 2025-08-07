package com.amap.api.maps.model.particle;

import com.autonavi.amap.mapcore.AbstractNativeInstance;

public abstract class ColorGenerate extends AbstractNativeInstance {
    protected final int TYPE_DEFAULT;
    protected final int TYPE_RANDOMCOLORBETWEENTWOCONSTANTS;
    protected int type;

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void finalize() throws Throwable {
    }

    public abstract float[] getColor();
}

