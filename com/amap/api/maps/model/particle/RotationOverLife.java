package com.amap.api.maps.model.particle;

import com.autonavi.amap.mapcore.AbstractNativeInstance;

public abstract class RotationOverLife extends AbstractNativeInstance {
    protected final int TYPE_CONSTANTROTATIONOVERLIFE;
    protected final int TYPE_DEFAULT;
    protected int type;

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void finalize() throws Throwable {
    }

    public abstract float getRotate();
}

