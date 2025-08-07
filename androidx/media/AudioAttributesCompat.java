package androidx.media;

import android.os.Bundle;
import android.util.SparseIntArray;
import androidx.versionedparcelable.VersionedParcelable;

public class AudioAttributesCompat implements VersionedParcelable {
    public @interface AttributeContentType {
    }

    public @interface AttributeUsage {
    }

    static abstract class AudioManagerHidden {
        public static final int STREAM_ACCESSIBILITY;
        public static final int STREAM_BLUETOOTH_SCO;
        public static final int STREAM_SYSTEM_ENFORCED;
        public static final int atq;

    }

    public static class Builder {
        private int atr;
        private int ats;
        private int att;
        private int mFlags;

        public Builder() {
        }

        public Builder(AudioAttributesCompat audioAttributesCompat0) {
        }

        public Builder aj(int v) {
        }

        public Builder ak(int v) {
        }

        public Builder al(int v) {
        }

        public Builder am(int v) {
        }

        Builder an(int v) {
        }

        public AudioAttributesCompat lm() {
        }
    }

    public static final int CONTENT_TYPE_MOVIE;
    public static final int CONTENT_TYPE_MUSIC;
    public static final int CONTENT_TYPE_SONIFICATION;
    public static final int CONTENT_TYPE_SPEECH;
    public static final int CONTENT_TYPE_UNKNOWN;
    public static final int FLAG_AUDIBILITY_ENFORCED;
    public static final int FLAG_HW_AV_SYNC;
    static final int FLAG_LOW_LATENCY;
    static final int FLAG_SCO;
    static final int FLAG_SECURE;
    private static final String TAG;
    public static final int USAGE_ALARM;
    public static final int USAGE_ASSISTANCE_ACCESSIBILITY;
    public static final int USAGE_ASSISTANCE_NAVIGATION_GUIDANCE;
    public static final int USAGE_ASSISTANCE_SONIFICATION;
    public static final int USAGE_ASSISTANT;
    public static final int USAGE_GAME;
    public static final int USAGE_MEDIA;
    public static final int USAGE_NOTIFICATION;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_DELAYED;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_INSTANT;
    public static final int USAGE_NOTIFICATION_COMMUNICATION_REQUEST;
    public static final int USAGE_NOTIFICATION_EVENT;
    public static final int USAGE_NOTIFICATION_RINGTONE;
    public static final int USAGE_UNKNOWN;
    public static final int USAGE_VOICE_COMMUNICATION;
    public static final int USAGE_VOICE_COMMUNICATION_SIGNALLING;
    private static final int asW;
    private static final int asX;
    private static final int asY;
    private static final SparseIntArray asZ;
    static boolean ata;
    private static final int[] atb;
    static final int atc;
    static final int atd;
    static final int ate;
    static final int atf;
    static final int atg;
    static final int ath;
    static final int ati;
    static final int atj;
    static final String atk;
    static final String atl;
    static final String atm;
    static final String atn;
    static final String ato;
    AudioAttributesImpl atp;

    static {
    }

    AudioAttributesCompat() {
    }

    AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl0) {
        this.atp = audioAttributesImpl0;
    }

    public static AudioAttributesCompat Kkkkkkkkkkkkkkkkkkk(Object object0) {
    }

    public static void O0000000(boolean z) {
    }

    public static AudioAttributesCompat Wwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, AudioAttributesCompat audioAttributesCompat0) {
        return AudioAttributesCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, audioAttributesCompat0.getFlags(), audioAttributesCompat0.getUsage());
    }

    static String ah(int v) {
    }

    static int ai(int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Object gD() {
    }

    public int getContentType() {
    }

    public int getFlags() {
    }

    public int getUsage() {
        return this.atp.getUsage();
    }

    public int getVolumeControlStream() {
        return this.atp.getVolumeControlStream();
    }

    @Override
    public int hashCode() {
    }

    public int lk() {
    }

    int ll() {
    }

    public Bundle toBundle() {
    }

    @Override
    public String toString() {
    }
}

