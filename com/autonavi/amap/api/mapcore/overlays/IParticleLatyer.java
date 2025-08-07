package com.autonavi.amap.api.mapcore.overlays;

import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.particle.ColorGenerate;
import com.amap.api.maps.model.particle.ParticleEmissionModule;
import com.amap.api.maps.model.particle.ParticleOverLifeModule;
import com.amap.api.maps.model.particle.ParticleShapeModule;
import com.amap.api.maps.model.particle.VelocityGenerate;

public interface IParticleLatyer {
    void destroy();

    int getCurrentParticleNum();

    void pause();

    void setCustomTexture(BitmapDescriptor arg1);

    void setDuration(long arg1);

    void setLoop(boolean arg1);

    void setMaxParticles(int arg1);

    void setParticleEmission(ParticleEmissionModule arg1);

    void setParticleLifeTime(long arg1);

    void setParticleOverLifeModule(ParticleOverLifeModule arg1);

    void setParticleShapeModule(ParticleShapeModule arg1);

    void setParticleStartSpeed(VelocityGenerate arg1);

    void setPreWram(boolean arg1);

    void setStartColor(ColorGenerate arg1);

    void setStartParticleSize(int arg1, int arg2);

    void setVisible(boolean arg1) throws RemoteException;

    void start();

    void stop();
}

