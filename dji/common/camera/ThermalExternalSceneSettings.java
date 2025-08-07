package dji.common.camera;

public class ThermalExternalSceneSettings {
    public interface Callback {
        void onUpdate(ThermalExternalSceneSettings arg1);
    }

    private float atmosphericTemp;
    private float atmosphericTransCoefficient;
    private float bckgrndTemp;
    private float sceneEmissivity;
    private float windowReflectedTemp;
    private float windowReflection;
    private float windowTemp;
    private float windowTransCoefficient;

    public ThermalExternalSceneSettings() {
    }

    public ThermalExternalSceneSettings(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof ThermalExternalSceneSettings))) {
            return this == object0 ? true : this.atmosphericTemp == ((ThermalExternalSceneSettings)object0).atmosphericTemp && this.atmosphericTransCoefficient == ((ThermalExternalSceneSettings)object0).atmosphericTransCoefficient && this.bckgrndTemp == ((ThermalExternalSceneSettings)object0).bckgrndTemp && this.sceneEmissivity == ((ThermalExternalSceneSettings)object0).sceneEmissivity && this.windowReflection == ((ThermalExternalSceneSettings)object0).windowReflection && this.windowReflectedTemp == ((ThermalExternalSceneSettings)object0).windowReflectedTemp && this.windowTemp == ((ThermalExternalSceneSettings)object0).windowTemp && this.windowTransCoefficient == ((ThermalExternalSceneSettings)object0).windowTransCoefficient;
        }
        return false;
    }

    public float getAtmosphericTemperature() {
        return this.atmosphericTemp;
    }

    public float getAtmosphericTransmissionCoefficient() {
        return this.atmosphericTransCoefficient;
    }

    public float getBackgroundTemperature() {
        return this.bckgrndTemp;
    }

    public float getSceneEmissivity() {
    }

    public float getWindowReflectedTemperature() {
    }

    public float getWindowReflection() {
    }

    public float getWindowTemperature() {
    }

    public float getWindowTransmissionCoefficient() {
    }

    @Override
    public int hashCode() {
    }
}

