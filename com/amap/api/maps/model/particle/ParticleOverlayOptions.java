package com.amap.api.maps.model.particle;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.maps.model.BaseOptions;
import com.amap.api.maps.model.BitmapDescriptor;

public class ParticleOverlayOptions extends BaseOptions implements Parcelable, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private BitmapDescriptor bitmapDescriptor;
    private String bitmapSymbol;
    private long duration;
    private boolean isParticleEmissionModuleUpdate;
    private boolean isParticleOverLifeModuleUpdate;
    private boolean isParticleShapeModuleUpdate;
    private boolean isStartColorUpdate;
    private boolean isStartSpeedUpdate;
    private boolean loop;
    private int maxParticles;
    private ParticleEmissionModule particleEmissionModule;
    private long particleLifeTime;
    private ParticleOverLifeModule particleOverLifeModule;
    private ParticleShapeModule particleShapeModule;
    private ColorGenerate startColor;
    private int startParticleH;
    private int startParticleW;
    private VelocityGenerate startSpeed;
    private final String type;
    private boolean visibile;
    private float zIndex;

    static {
    }

    public ParticleOverlayOptions() {
    }

    protected ParticleOverlayOptions(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public long getDuration() {
    }

    public BitmapDescriptor getIcon() {
    }

    public int getMaxParticles() {
    }

    public ParticleEmissionModule getParticleEmissionModule() {
    }

    public long getParticleLifeTime() {
    }

    public ParticleOverLifeModule getParticleOverLifeModule() {
    }

    public ParticleShapeModule getParticleShapeModule() {
    }

    public ColorGenerate getParticleStartColor() {
        return this.startColor;
    }

    public VelocityGenerate getParticleStartSpeed() {
    }

    public int getStartParticleW() {
    }

    public float getZIndex() {
    }

    public int getstartParticleH() {
        return this.startParticleH;
    }

    public ParticleOverlayOptions icon(BitmapDescriptor bitmapDescriptor0) {
    }

    public boolean isLoop() {
    }

    public boolean isVisibile() {
    }

    public ParticleOverlayOptions setDuration(long v) {
    }

    public ParticleOverlayOptions setLoop(boolean z) {
    }

    public ParticleOverlayOptions setMaxParticles(int v) {
        this.maxParticles = v;
        return this;
    }

    public ParticleOverlayOptions setParticleEmissionModule(ParticleEmissionModule particleEmissionModule0) {
    }

    public ParticleOverlayOptions setParticleLifeTime(long v) {
        this.particleLifeTime = v;
        return this;
    }

    public ParticleOverlayOptions setParticleOverLifeModule(ParticleOverLifeModule particleOverLifeModule0) {
    }

    public ParticleOverlayOptions setParticleShapeModule(ParticleShapeModule particleShapeModule0) {
        this.particleShapeModule = particleShapeModule0;
        this.isParticleShapeModuleUpdate = true;
        return this;
    }

    public ParticleOverlayOptions setParticleStartColor(ColorGenerate colorGenerate0) {
    }

    public ParticleOverlayOptions setParticleStartSpeed(VelocityGenerate velocityGenerate0) {
    }

    public ParticleOverlayOptions setStartParticleSize(int v, int v1) {
    }

    public ParticleOverlayOptions setVisible(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    public ParticleOverlayOptions zIndex(float f) {
        this.zIndex = f;
        return this;
    }

    final class com.amap.api.maps.model.particle.ParticleOverlayOptions.1 implements Parcelable.Creator {
        com.amap.api.maps.model.particle.ParticleOverlayOptions.1() {
            super();
        }

        public ParticleOverlayOptions a(Parcel parcel0) {
        }

        public ParticleOverlayOptions[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

