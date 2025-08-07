package androidx.core.app;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public final class RemoteInput {
    public static final class Builder {
        private final String Pb;
        private CharSequence[] Pc;
        private boolean Pd;
        private int Pe;
        private final Set Pf;
        private final Bundle mExtras;
        private CharSequence mLabel;

        public Builder(String s) {
        }

        public Builder Illlllllll(boolean z) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0) {
        }

        public Builder Uuuu(int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
            if(bundle0 != null) {
                this.mExtras.putAll(bundle0);
            }
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence[] arr_charSequence) {
            this.Pc = arr_charSequence;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z) {
        }

        public RemoteInput fw() {
        }

        public Bundle getExtras() {
            return this.mExtras;
        }
    }

    public @interface EditChoicesBeforeSending {
    }

    public @interface Source {
    }

    public static final int EDIT_CHOICES_BEFORE_SENDING_AUTO;
    public static final int EDIT_CHOICES_BEFORE_SENDING_DISABLED;
    public static final int EDIT_CHOICES_BEFORE_SENDING_ENABLED;
    public static final String EXTRA_RESULTS_DATA;
    private static final String OZ;
    private static final String Pa;
    private final String Pb;
    private final CharSequence[] Pc;
    private final boolean Pd;
    private final int Pe;
    private final Set Pf;
    public static final String RESULTS_CLIP_LABEL;
    public static final int SOURCE_CHOICE;
    public static final int SOURCE_FREE_FORM_INPUT;
    private static final String TAG;
    private final Bundle mExtras;
    private final CharSequence mLabel;

    RemoteInput(String s, CharSequence charSequence0, CharSequence[] arr_charSequence, boolean z, int v, Bundle bundle0, Set set0) {
    }

    private static String Wwwwwwwwwwww(String s) {
    }

    private static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
    }

    static android.app.RemoteInput Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteInput remoteInput0) {
    }

    static android.app.RemoteInput[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteInput[] arr_remoteInput) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteInput remoteInput0, Intent intent0, Map map0) {
        if(Build.VERSION.SDK_INT >= 26) {
            android.app.RemoteInput.addDataResultToIntent(RemoteInput.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteInput0), intent0, map0);
            return;
        }
        if(Build.VERSION.SDK_INT >= 16) {
            Intent intent1 = RemoteInput.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intent0);
            if(intent1 == null) {
                intent1 = new Intent();
            }
            for(Object object0: map0.entrySet()) {
                String s = (String)((Map.Entry)object0).getKey();
                Uri uri0 = (Uri)((Map.Entry)object0).getValue();
                if(s == null) {
                    continue;
                }
                Bundle bundle0 = intent1.getBundleExtra("android.remoteinput.dataTypeResultsData" + s);
                if(bundle0 == null) {
                    bundle0 = new Bundle();
                }
                bundle0.putString(remoteInput0.getResultKey(), uri0.toString());
                intent1.putExtra("android.remoteinput.dataTypeResultsData" + s, bundle0);
            }
            intent0.setClipData(ClipData.newIntent("android.remoteinput.results", intent1));
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteInput[] arr_remoteInput, Intent intent0, Bundle bundle0) {
    }

    public boolean getAllowFreeFormInput() {
        return this.Pd;
    }

    public Set getAllowedDataTypes() {
    }

    public CharSequence[] getChoices() {
        return this.Pc;
    }

    public static Map getDataResultsFromIntent(Intent intent0, String s) {
        if(Build.VERSION.SDK_INT >= 26) {
            return android.app.RemoteInput.getDataResultsFromIntent(intent0, s);
        }
        if(Build.VERSION.SDK_INT >= 16) {
            Intent intent1 = RemoteInput.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intent0);
            if(intent1 == null) {
                return null;
            }
            Map map0 = new HashMap();
            for(Object object0: intent1.getExtras().keySet()) {
                String s1 = (String)object0;
                if(!s1.startsWith("android.remoteinput.dataTypeResultsData")) {
                    continue;
                }
                String s2 = s1.substring(39);
                if(s2.isEmpty()) {
                    continue;
                }
                String s3 = intent1.getBundleExtra(s1).getString(s);
                if(s3 == null || (s3.isEmpty())) {
                    continue;
                }
                map0.put(s2, Uri.parse(s3));
            }
            return map0.isEmpty() ? null : map0;
        }
        return null;
    }

    public int getEditChoicesBeforeSending() {
    }

    public Bundle getExtras() {
    }

    public CharSequence getLabel() {
    }

    public String getResultKey() {
    }

    public static Bundle getResultsFromIntent(Intent intent0) {
        if(Build.VERSION.SDK_INT >= 20) {
            return android.app.RemoteInput.getResultsFromIntent(intent0);
        }
        if(Build.VERSION.SDK_INT >= 16) {
            Intent intent1 = RemoteInput.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(intent0);
            return intent1 == null ? null : ((Bundle)intent1.getExtras().getParcelable("android.remoteinput.resultsData"));
        }
        return null;
    }

    public static int getResultsSource(Intent intent0) {
    }

    public boolean isDataOnly() {
    }

    public static void setResultsSource(Intent intent0, int v) {
    }
}

