package dji.common.camera;

public class ExposureSettings {
    public interface Callback {
        void onUpdate(ExposureSettings arg1);
    }

    private Aperture aperture;
    private ExposureCompensation exposureCompensation;
    private int iso;
    private ShutterSpeed shutterSpeed;

    public ExposureSettings(Aperture settingsDefinitions$Aperture0, ShutterSpeed settingsDefinitions$ShutterSpeed0, int v, ExposureCompensation settingsDefinitions$ExposureCompensation0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Aperture getAperture() {
    }

    public ExposureCompensation getExposureCompensation() {
        return this.exposureCompensation;
    }

    public int getISO() {
        return this.iso;
    }

    public ShutterSpeed getShutterSpeed() {
        return this.shutterSpeed;
    }

    @Override
    public int hashCode() {
    }
}

