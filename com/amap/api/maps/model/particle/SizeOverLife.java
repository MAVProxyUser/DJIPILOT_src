package com.amap.api.maps.model.particle;

import com.autonavi.amap.mapcore.AbstractNativeInstance;

public abstract class SizeOverLife extends AbstractNativeInstance {
    public final int DEFAULT_SIZE;
    protected final int TYPE_CURVESIZEOVERLIFE;
    protected final int TYPE_DEFAULT;
    protected int type;

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void finalize() throws Throwable {
    }

    public abstract float getSizeX(float arg1);

    public abstract float getSizeY(float arg1);

    public abstract float getSizeZ(float arg1);
}

