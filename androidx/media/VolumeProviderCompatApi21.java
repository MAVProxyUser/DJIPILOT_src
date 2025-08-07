package androidx.media;

import android.media.VolumeProvider;

class VolumeProviderCompatApi21 {
    public interface Delegate {
        void onAdjustVolume(int arg1);

        void onSetVolumeTo(int arg1);
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, Delegate volumeProviderCompatApi21$Delegate0) {

        final class androidx.media.VolumeProviderCompatApi21.1 extends VolumeProvider {
            final Delegate avx;

            androidx.media.VolumeProviderCompatApi21.1(int v, int v1, int v2, Delegate volumeProviderCompatApi21$Delegate0) {
                this.avx = volumeProviderCompatApi21$Delegate0;
                super(v, v1, v2);
            }

            @Override  // android.media.VolumeProvider
            public void onAdjustVolume(int v) {
            }

            @Override  // android.media.VolumeProvider
            public void onSetVolumeTo(int v) {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v) {
    }
}

