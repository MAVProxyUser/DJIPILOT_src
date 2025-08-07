package androidx.core.content.pm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.os.PersistableBundle;
import androidx.core.app.Person;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Set;

public class ShortcutInfoCompat {
    public static class Builder {
        private final ShortcutInfoCompat Qm;

        public Builder(Context context0, ShortcutInfo shortcutInfo0) {
        }

        public Builder(Context context0, String s) {
        }

        public Builder(ShortcutInfoCompat shortcutInfoCompat0) {
        }

        public Builder Illllllll(boolean z) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Intent[]{intent0});
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentName componentName0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconCompat iconCompat0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Person person0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Set set0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent[] arr_intent) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Person[] arr_person) {
            this.Qm.Qi = arr_person;
            return this;
        }

        public Builder Xxxxxxxxxx(int v) {
        }

        public Builder fM() {
        }

        public Builder fN() {
        }

        public ShortcutInfoCompat fO() {
        }
    }

    IconCompat Kz;
    private static final String Qa;
    private static final String Qb;
    private static final String Qc;
    Intent[] Qd;
    ComponentName Qe;
    CharSequence Qf;
    CharSequence Qg;
    boolean Qh;
    Person[] Qi;
    Set Qj;
    boolean Qk;
    int Ql;
    Context mContext;
    String mId;
    CharSequence mLabel;

    Intent Wwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
        intent0.putExtra("android.intent.extra.shortcut.INTENT", this.Qd[this.Qd.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.mLabel.toString());
        if(this.Kz != null) {
            Drawable drawable0 = null;
            if(this.Qh) {
                PackageManager packageManager0 = this.mContext.getPackageManager();
                ComponentName componentName0 = this.Qe;
                if(componentName0 != null) {
                    try {
                        drawable0 = packageManager0.getActivityIcon(componentName0);
                    }
                    catch(PackageManager.NameNotFoundException unused_ex) {
                    }
                }
                if(drawable0 == null) {
                    drawable0 = this.mContext.getApplicationInfo().loadIcon(packageManager0);
                }
            }
            this.Kz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intent0, drawable0, this.mContext);
        }
        return intent0;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PersistableBundle persistableBundle0) {
    }

    static Person[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PersistableBundle persistableBundle0) {
        if(persistableBundle0 != null && (persistableBundle0.containsKey("extraPersonCount"))) {
            int v = persistableBundle0.getInt("extraPersonCount");
            Person[] arr_person = new Person[v];
            for(int v1 = 0; v1 < v; ++v1) {
                arr_person[v1] = Person.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(persistableBundle0.getPersistableBundle("extraPerson_" + (v1 + 1)));
            }
            return arr_person;
        }
        return null;
    }

    public IconCompat eV() {
    }

    public ShortcutInfo fK() {
    }

    private PersistableBundle fL() {
    }

    public ComponentName getActivity() {
    }

    public Set getCategories() {
    }

    public CharSequence getDisabledMessage() {
    }

    public String getId() {
        return this.mId;
    }

    public Intent getIntent() {
    }

    public Intent[] getIntents() {
    }

    public CharSequence getLongLabel() {
    }

    public int getRank() {
        return this.Ql;
    }

    public CharSequence getShortLabel() {
    }
}

