package com.amap.api.maps.model.particle;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.autonavi.amap.mapcore.AbstractNativeInstance;
import com.autonavi.base.amap.mapcore.AMapNativeParticleSystem;

public class ParticleOverLifeModule extends AbstractNativeInstance implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private static final int TYPE_COLOR;
    private static final int TYPE_ROTATE;
    private static final int TYPE_SCALE;
    private static final int TYPE_VEL;
    private ColorGenerate colorGenerate;
    private boolean isNeedReloadColorGenerate;
    private boolean isNeedReloadRotationOverLife;
    private boolean isNeedReloadSizeOverLife;
    private boolean isNeedReloadVelocityGenerate;
    private VelocityGenerate overLife;
    private RotationOverLife rotateOverLife;
    private SizeOverLife sizeOverLife;
    private VelocityGenerate velocityOverLife;

    static {
    }

    public ParticleOverLifeModule() {
        this.overLife = null;
        this.velocityOverLife = null;
        this.isNeedReloadVelocityGenerate = false;
        this.isNeedReloadRotationOverLife = false;
        this.isNeedReloadSizeOverLife = false;
        this.isNeedReloadColorGenerate = false;
        this.createNativeInstace();
    }

    protected ParticleOverLifeModule(Parcel parcel0) {
        this.overLife = null;
        this.velocityOverLife = null;
        this.isNeedReloadVelocityGenerate = false;
        this.isNeedReloadRotationOverLife = false;
        this.isNeedReloadSizeOverLife = false;
        this.isNeedReloadColorGenerate = false;
        this.nativeInstance = parcel0.readLong();
    }

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void finalize() throws Throwable {
    }

    public void setColorGenerate(ColorGenerate colorGenerate0) {
    }

    public void setRotateOverLife(RotationOverLife rotationOverLife0) {
    }

    public void setSizeOverLife(SizeOverLife sizeOverLife0) {
        this.sizeOverLife = sizeOverLife0;
        if(this.nativeInstance != 0L) {
            SizeOverLife sizeOverLife1 = this.sizeOverLife;
            if(sizeOverLife1 != null) {
                if(sizeOverLife1.getNativeInstance() == 0L) {
                    this.sizeOverLife.createNativeInstace();
                }
                AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, this.sizeOverLife.getNativeInstance(), 2);
                return;
            }
            AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, 0L, 2);
            return;
        }
        this.isNeedReloadSizeOverLife = true;
    }

    public void setVelocityOverLife(VelocityGenerate velocityGenerate0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.maps.model.particle.ParticleOverLifeModule.1 implements Parcelable.Creator {
        public ParticleOverLifeModule a(Parcel parcel0) {
        }

        public ParticleOverLifeModule[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

