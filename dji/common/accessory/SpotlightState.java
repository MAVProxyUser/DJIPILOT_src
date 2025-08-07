package dji.common.accessory;

public class SpotlightState {
    public static final class Builder {
        private int brightness;
        private float temperature;

        static int access$000(Builder spotlightState$Builder0) {
        }

        public SpotlightState build() {
        }

        public Builder powerPercentage(int v) {
        }

        public Builder temperature(float f) {
        }
    }

    public interface Callback {
        void onUpdate(SpotlightState arg1);
    }

    private final int brightness;
    private final float temperature;

    private SpotlightState(Builder spotlightState$Builder0) {
        this.brightness = Builder.access$000(spotlightState$Builder0);
        this.temperature = spotlightState$Builder0.temperature;
    }

    SpotlightState(Builder spotlightState$Builder0, dji.common.accessory.SpotlightState.1 spotlightState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getBrightness() {
    }

    public float getTemperature() {
    }

    @Override
    public int hashCode() {
    }

    class dji.common.accessory.SpotlightState.1 {
    }

}

