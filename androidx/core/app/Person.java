package androidx.core.app;

import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;

public class Person {
    public static class Builder {
        IconCompat Kz;
        boolean OV;
        boolean OW;
        String mKey;
        CharSequence mName;
        String mUri;

        public Builder() {
        }

        Builder(Person person0) {
            this.mName = person0.mName;
            this.Kz = person0.Kz;
            this.mUri = person0.mUri;
            this.mKey = person0.mKey;
            this.OV = person0.OV;
            this.OW = person0.OW;
        }

        public Builder Illllllllll(boolean z) {
        }

        public Builder Illlllllllll(boolean z) {
        }

        public Builder Www(CharSequence charSequence0) {
        }

        public Builder Wwwwwwwwwwwww(String s) {
        }

        public Builder Wwwwwwwwwwwwww(String s) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconCompat iconCompat0) {
        }

        public Person fu() {
            return new Person(this);
        }
    }

    IconCompat Kz;
    private static final String OM;
    private static final String OO;
    private static final String OP;
    private static final String OQ;
    private static final String OS;
    private static final String OT;
    boolean OV;
    boolean OW;
    String mKey;
    CharSequence mName;
    String mUri;

    Person(Builder person$Builder0) {
    }

    public static Person Wwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
    }

    public static Person Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.app.Person person0) {
    }

    public static Person Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PersistableBundle persistableBundle0) {
    }

    public IconCompat eV() {
    }

    public PersistableBundle fr() {
    }

    public Builder fs() {
    }

    public android.app.Person ft() {
    }

    public String getKey() {
    }

    public CharSequence getName() {
        return this.mName;
    }

    public String getUri() {
    }

    public boolean isBot() {
    }

    public boolean isImportant() {
        return this.OW;
    }

    public Bundle toBundle() {
    }
}

