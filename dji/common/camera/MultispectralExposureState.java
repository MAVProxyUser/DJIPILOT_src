package dji.common.camera;

import java.util.Objects;

public class MultispectralExposureState {
    public interface Callback {
        void onUpdate(MultispectralExposureState[] arg1);
    }

    private float sensorGain;
    private ShutterSpeed shutterSpeed;
    private SpectrumBand spectrumBand;

    public MultispectralExposureState(SpectrumBand settingsDefinitions$SpectrumBand0, ShutterSpeed settingsDefinitions$ShutterSpeed0, float f) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getSensorGain() {
    }

    public ShutterSpeed getShutterSpeed() {
    }

    public SpectrumBand getSpectrumBand() {
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.getSpectrumBand(), this.getShutterSpeed(), this.getSensorGain()});
    }

    @Override
    public String toString() {
        return "{spectrumBand=" + this.spectrumBand + ", shutterSpeed=" + this.shutterSpeed + ", sensorGain=" + this.sensorGain + '}';
    }
}

