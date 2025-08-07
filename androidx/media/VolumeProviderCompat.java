package androidx.media;

public abstract class VolumeProviderCompat {
    public static abstract class Callback {
        public abstract void onVolumeChanged(VolumeProviderCompat arg1);
    }

    public @interface ControlType {
    }

    public static final int VOLUME_CONTROL_ABSOLUTE;
    public static final int VOLUME_CONTROL_FIXED;
    public static final int VOLUME_CONTROL_RELATIVE;
    private final int avt;
    private Callback avu;
    private Object avv;
    private int mCurrentVolume;
    private final int mMaxVolume;

    public VolumeProviderCompat(int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback volumeProviderCompat$Callback0) {
    }

    public final int getCurrentVolume() {
    }

    public final int getMaxVolume() {
    }

    public final int getVolumeControl() {
    }

    public Object lr() {

        class androidx.media.VolumeProviderCompat.1 implements Delegate {
            final VolumeProviderCompat avw;

            androidx.media.VolumeProviderCompat.1(VolumeProviderCompat volumeProviderCompat0) {
            }

            @Override  // androidx.media.VolumeProviderCompatApi21$Delegate
            public void onAdjustVolume(int v) {
            }

            @Override  // androidx.media.VolumeProviderCompatApi21$Delegate
            public void onSetVolumeTo(int v) {
            }
        }

    }

    public void onAdjustVolume(int v) {
    }

    public void onSetVolumeTo(int v) {
    }

    public final void setCurrentVolume(int v) {
    }
}

