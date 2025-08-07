package dji.common.camera;

public class WhiteBalance {
    private final int colorTemperature;
    private final WhiteBalancePreset whiteBalancePreset;

    public WhiteBalance(WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0) {
        this.whiteBalancePreset = settingsDefinitions$WhiteBalancePreset0;
        this.colorTemperature = 0;
    }

    public WhiteBalance(WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0, int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getColorTemperature() {
        return this.colorTemperature;
    }

    public WhiteBalancePreset getWhiteBalancePreset() {
    }

    @Override
    public int hashCode() {
    }
}

