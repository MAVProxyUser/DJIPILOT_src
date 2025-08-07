package androidx.media;

import android.os.Bundle;

class AudioAttributesImplBase implements AudioAttributesImpl {
    int atr;
    int ats;
    int att;
    int mFlags;

    AudioAttributesImplBase() {
    }

    AudioAttributesImplBase(int v, int v1, int v2, int v3) {
        this.atr = 0;
        this.ats = 0;
        this.mFlags = 0;
        this.att = -1;
        this.ats = v;
        this.mFlags = v1;
        this.atr = v2;
        this.att = v3;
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
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getUsage() {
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

    @Override  // androidx.media.AudioAttributesImpl
    public Bundle toBundle() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AudioAttributesCompat:");
        if(this.att != -1) {
            stringBuilder0.append(" stream=");
            stringBuilder0.append(this.att);
            stringBuilder0.append(" derived");
        }
        stringBuilder0.append(" usage=");
        stringBuilder0.append(AudioAttributesCompat.ah(this.atr));
        stringBuilder0.append(" content=");
        stringBuilder0.append(this.ats);
        stringBuilder0.append(" flags=0x");
        stringBuilder0.append(Integer.toHexString(this.mFlags).toUpperCase());
        return stringBuilder0.toString();
    }
}

