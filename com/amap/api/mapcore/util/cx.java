package com.amap.api.mapcore.util;

import android.opengl.GLES20;
import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.particle.ColorGenerate;
import com.amap.api.maps.model.particle.ParticleEmissionModule;
import com.amap.api.maps.model.particle.ParticleOverLifeModule;
import com.amap.api.maps.model.particle.ParticleOverlayOptions;
import com.amap.api.maps.model.particle.ParticleShapeModule;
import com.amap.api.maps.model.particle.VelocityGenerate;
import com.autonavi.amap.api.mapcore.overlays.IParticleLatyer;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate;
import com.autonavi.base.amap.mapcore.AMapNativeParticleSystem;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.util.List;

public class cx implements IParticleLatyer, IOverlayDelegate {
    float a;
    int b;
    int c;
    private long d;
    private de e;
    private r f;
    private boolean g;
    private float h;
    private String i;
    private BitmapDescriptor j;
    private boolean k;
    private List l;
    private int m;
    private ParticleOverlayOptions n;
    private boolean o;
    private float p;
    private float q;
    private float[] r;
    private float[] s;
    private float[] t;

    public cx(r r0) {
    }

    private int a() {
    }

    private int a(boolean z, BitmapDescriptor bitmapDescriptor0) {
    }

    private void a(x x0) {
    }

    public void a(ParticleOverlayOptions particleOverlayOptions0) {
    }

    private void b() {
        List list0 = this.l;
        if(list0 != null) {
            for(Object object0: list0) {
                x x0 = (x)object0;
                if(x0 == null) {
                    continue;
                }
                r r0 = this.f;
                if(r0 == null) {
                    continue;
                }
                r0.a(x0);
            }
            this.l.clear();
        }
    }

    private int c() {
        int[] arr_v = {0};
        GLES20.glGenTextures(1, arr_v, 0);
        return arr_v[0];
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean calMapFPoint() throws RemoteException {
        return false;
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean checkInBounds() {
        return true;
    }

    private void d() {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer, com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public void draw(MapConfig mapConfig0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public int getCurrentParticleNum() {
        return this.d == 0L ? 0 : AMapNativeParticleSystem.getCurrentParticleNum(this.d);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.overlays.IOverlayDelegate
    public boolean isDrawFinish() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() throws RemoteException {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void pause() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setCustomTexture(BitmapDescriptor bitmapDescriptor0) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setDuration(long v) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setLoop(boolean z) {
        ParticleOverlayOptions particleOverlayOptions0 = this.n;
        if(particleOverlayOptions0 != null) {
            particleOverlayOptions0.setLoop(z);
        }
        long v = this.d;
        if(v != 0L) {
            AMapNativeParticleSystem.setLoop(v, z);
            return;
        }
        if(this.n != null) {
            synchronized(this) {
                this.o = true;
                return;
            }
        }
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setMaxParticles(int v) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setParticleEmission(ParticleEmissionModule particleEmissionModule0) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setParticleLifeTime(long v) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setParticleOverLifeModule(ParticleOverLifeModule particleOverLifeModule0) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setParticleShapeModule(ParticleShapeModule particleShapeModule0) {
        ParticleOverlayOptions particleOverlayOptions0 = this.n;
        if(particleOverlayOptions0 != null) {
            particleOverlayOptions0.setParticleShapeModule(particleShapeModule0);
        }
        if(this.d != 0L && particleShapeModule0 != null) {
            if(particleShapeModule0.getNativeInstance() == 0L) {
                particleShapeModule0.createNativeInstace();
            }
            AMapNativeParticleSystem.setParticleShapeModule(this.d, particleShapeModule0.getNativeInstance());
            return;
        }
        if(this.n != null) {
            synchronized(this) {
                this.o = true;
                return;
            }
        }
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setParticleStartSpeed(VelocityGenerate velocityGenerate0) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setPreWram(boolean z) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setStartColor(ColorGenerate colorGenerate0) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void setStartParticleSize(int v, int v1) {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer, com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void start() {
    }

    @Override  // com.autonavi.amap.api.mapcore.overlays.IParticleLatyer
    public void stop() {
    }
}

