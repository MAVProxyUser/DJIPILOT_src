package dji.common.camera;

public class FocusAssistantSettings {
    private boolean enabledAF;
    private boolean enabledMF;

    public FocusAssistantSettings(boolean z, boolean z1) {
        this.enabledAF = z;
        this.enabledMF = z1;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public boolean isEnabledAF() {
    }

    public boolean isEnabledMF() {
        return this.enabledMF;
    }
}

