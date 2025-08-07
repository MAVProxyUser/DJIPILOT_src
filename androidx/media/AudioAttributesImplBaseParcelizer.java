package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel0) {
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase0, VersionedParcel versionedParcel0) {
        versionedParcel0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(false, false);
        versionedParcel0.Sss(audioAttributesImplBase0.atr, 1);
        versionedParcel0.Sss(audioAttributesImplBase0.ats, 2);
        versionedParcel0.Sss(audioAttributesImplBase0.mFlags, 3);
        versionedParcel0.Sss(audioAttributesImplBase0.att, 4);
    }
}

