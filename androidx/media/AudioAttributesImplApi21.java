package androidx.media;

import android.media.AudioAttributes;
import android.os.Bundle;
import java.lang.reflect.Method;

class AudioAttributesImplApi21 implements AudioAttributesImpl {
    private static final String TAG;
    AudioAttributes atu;
    int atv;
    static Method atw;

    AudioAttributesImplApi21() {
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes0) {
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes0, int v) {
    }

    public static AudioAttributesImpl Wwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getContentType() {
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getFlags() {
        return this.atu.getFlags();
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getUsage() {
        return this.atu.getUsage();
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getVolumeControlStream() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int lk() {
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int ll() {
    }

    @Override  // androidx.media.AudioAttributesImpl
    public Object ln() {
    }

    static Method lo() {
    }

    @Override  // androidx.media.AudioAttributesImpl
    public Bundle toBundle() {
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("androidx.media.audio_attrs.FRAMEWORKS", this.atu);
        int v = this.atv;
        if(v != -1) {
            bundle0.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", v);
        }
        return bundle0;
    }

    @Override
    public String toString() {
    }
}

