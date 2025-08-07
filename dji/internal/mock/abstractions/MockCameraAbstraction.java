package dji.internal.mock.abstractions;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import dji.common.camera.ExposureSettings;
import dji.common.camera.PhotoTimeLapseSettings;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.PhotoAEBCount;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.PictureStylePreset;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.ThermalCustomExternalSceneSettingsProfile;
import dji.common.camera.SettingsDefinitions.ThermalFFCMode;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.ThermalAreaTemperatureAggregations;
import dji.common.camera.ThermalExternalSceneSettings;
import dji.common.camera.WhiteBalance;
import dji.midware.util.RandomUtils;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Func1;

public class MockCameraAbstraction extends DJICameraXTBaseAbstraction {
    private int counter;
    private boolean gmA;
    private boolean isShootingIntervalPhoto;
    private CameraMode jFg;
    private Boolean jFh;
    private int jFi;
    private int jFj;
    private boolean jFk;
    private boolean jFl;
    private Integer jFm;
    private PhotoBurstCount jFn;
    private PhotoTimeIntervalSettings jFo;
    private ExposureMode jFp;
    private long jFq;
    private ExposureSettings jqU;
    private ShootPhotoMode shootPhotoMode;

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Action("TriggerThermalFFC")
    public void Wwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(RandomUtils.dJt().nextInt()), this.AY("ThermalTemperatureData"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalAreaTemperatureAggregations(((float)RandomUtils.dJt().nextInt()), ((float)RandomUtils.dJt().nextInt()), new Point(RandomUtils.dJt().nextInt(), RandomUtils.dJt().nextInt()), ((float)RandomUtils.dJt().nextInt()), new Point(RandomUtils.dJt().nextInt(), RandomUtils.dJt().nextInt())), this.AY("ThermalAreaTemperatureAggregations"));
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    static ExposureMode Wwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
        return mockCameraAbstraction0.jFp;
    }

    static Integer Wwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
        return mockCameraAbstraction0.jFm;
    }

    static Boolean Wwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Setter("ThermalWindowTransmissionCoefficient")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), "ThermalWindowTransmissionCoefficient");
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    static ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, String s) {
        return mockCameraAbstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Setter("ThermalWindowTemperature")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), "ThermalWindowTemperature");
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, String s) {
        return mockCameraAbstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static CameraMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Setter("ThermalSceneEmissivity")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), "ThermalSceneEmissivity");
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, String s) {
        return mockCameraAbstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        mockCameraAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
        mockCameraAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static ExposureSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Setter("ThermalAtmosphericTransmissionCoefficient")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), "ThermalAtmosphericTransmissionCoefficient");
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, String s) {
    }

    static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Integer integer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockCameraAbstraction mockCameraAbstraction0, boolean z) {
        mockCameraAbstraction0.jFl = z;
        return z;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Setter("ThermalAtmosphericTemperature")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), "ThermalAtmosphericTemperature");
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Setter("ThermalMeteringArea")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectF0, this.AY("ThermalMeteringArea"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalAreaTemperatureAggregations(0.0f, 0.0f, new Point(0, 0), 0.0f, new Point(0, 0)), this.AY("ThermalAreaTemperatureAggregations"));
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureSettings exposureSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoTimeLapseSettings photoTimeLapseSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("Aperture")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        int v = this.jqU.getISO();
        ExposureCompensation settingsDefinitions$ExposureCompensation0 = this.jqU.getExposureCompensation();
        this.jqU = new ExposureSettings(settingsDefinitions$Aperture0, this.jqU.getShutterSpeed(), v, settingsDefinitions$ExposureCompensation0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jqU, "ExposureSettings");
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraColor settingsDefinitions$CameraColor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("ExposureCompensation")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation settingsDefinitions$ExposureCompensation0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.jqU = new ExposureSettings(this.jqU.getAperture(), this.jqU.getShutterSpeed(), this.jqU.getISO(), settingsDefinitions$ExposureCompensation0);
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode settingsDefinitions$ExposureMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISO settingsDefinitions$ISO0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAEBCount settingsDefinitions$PhotoAEBCount0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("PhotoBurstCount")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoBurstCount0, this.AY("PhotoBurstCount"));
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("PictureStylePreset")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PictureStylePreset settingsDefinitions$PictureStylePreset0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PictureStylePreset0, "PictureStylePreset");
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShutterSpeed settingsDefinitions$ShutterSpeed0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Setter("ThermalCustomExternalSceneSettingsProfile")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0, "ThermalCustomExternalSceneSettingsProfile");
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalFFCMode settingsDefinitions$ThermalFFCMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalExternalSceneSettings thermalExternalSceneSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WhiteBalance whiteBalance0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public boolean cXO() {
    }

    private void dea() {

        class dji.internal.mock.abstractions.MockCameraAbstraction.1 implements Func1 {
            final MockCameraAbstraction jFr;

            dji.internal.mock.abstractions.MockCameraAbstraction.1(MockCameraAbstraction mockCameraAbstraction0) {
            }

            public Observable QQOOOOOOOO(Long long0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isPlaybackSupported() {
    }
}

