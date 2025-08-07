package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Html;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.util.Preconditions;
import java.util.ArrayList;

public final class ShareCompat {
    public static class IntentBuilder {
        private CharSequence Pk;
        private ArrayList Pl;
        private ArrayList Pm;
        private ArrayList Pn;
        private ArrayList Po;
        private final Context mContext;
        private final Intent mIntent;

        private IntentBuilder(Context context0, ComponentName componentName0) {
        }

        public IntentBuilder Kkkkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0) {
            this.mIntent.putExtra("android.intent.extra.TEXT", charSequence0);
            return this;
        }

        public IntentBuilder Kkkkkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0) {
        }

        public IntentBuilder Uuu(int v) {
        }

        public IntentBuilder Wwwwww(String s) {
        }

        public IntentBuilder Wwwwwww(String s) {
        }

        public IntentBuilder Wwwwwwww(String s) {
        }

        public IntentBuilder Wwwwwwwww(String s) {
        }

        public IntentBuilder Wwwwwwwwww(String s) {
            this.mIntent.putExtra("android.intent.extra.HTML_TEXT", s);
            if(!this.mIntent.hasExtra("android.intent.extra.TEXT")) {
                this.Kkkkkkkkkkkkkkkkkkkkkkkk(Html.fromHtml(s));
            }
            return this;
        }

        public IntentBuilder Wwwwwwwwwww(String s) {
        }

        public static IntentBuilder Wwwwwwwwwwwwwwwwww(Activity activity0) {
            return IntentBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Context)Preconditions.checkNotNull(activity0)), activity0.getComponentName());
        }

        public IntentBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }

        public IntentBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0) {
        }

        public IntentBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }

        public IntentBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0) {
        }

        public IntentBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }

        private static IntentBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ComponentName componentName0) {
        }

        public IntentBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }

        public IntentBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ArrayList arrayList0) {
            String[] arr_s = this.mIntent.getStringArrayExtra(s);
            int v = arr_s == null ? 0 : arr_s.length;
            String[] arr_s1 = new String[arrayList0.size() + v];
            arrayList0.toArray(arr_s1);
            if(arr_s != null) {
                System.arraycopy(arr_s, 0, arr_s1, arrayList0.size(), v);
            }
            this.mIntent.putExtra(s, arr_s1);
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s) {
            Intent intent0 = this.getIntent();
            String[] arr_s1 = intent0.getStringArrayExtra(s);
            int v = arr_s1 == null ? 0 : arr_s1.length;
            String[] arr_s2 = new String[arr_s.length + v];
            if(arr_s1 != null) {
                System.arraycopy(arr_s1, 0, arr_s2, 0, v);
            }
            System.arraycopy(arr_s, 0, arr_s2, v, arr_s.length);
            intent0.putExtra(s, arr_s2);
        }

        public IntentBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }

        public Intent fx() {
            return Intent.createChooser(this.getIntent(), this.Pk);
        }

        public void fy() {
        }

        Context getContext() {
        }

        public Intent getIntent() {
        }
    }

    public static class IntentReader {
        private ArrayList Po;
        private final String Pp;
        private final ComponentName Pq;
        private static final String TAG;
        private final Context mContext;
        private final Intent mIntent;

        private IntentReader(Context context0, Intent intent0) {
            this.mContext = (Context)Preconditions.checkNotNull(context0);
            this.mIntent = (Intent)Preconditions.checkNotNull(intent0);
            this.Pp = ShareCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(intent0);
            this.Pq = ShareCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(intent0);
        }

        public Uri Uu(int v) {
        }

        public static IntentReader Wwwwwwwwwwwwwwwww(Activity activity0) {
            return IntentReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Context)Preconditions.checkNotNull(activity0)), activity0.getIntent());
        }

        private static IntentReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Intent intent0) {
            return new IntentReader(context0, intent0);
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, CharSequence charSequence0, int v, int v1) {
        }

        public boolean fA() {
        }

        public boolean fB() {
        }

        public Uri fC() {
            return (Uri)this.mIntent.getParcelableExtra("android.intent.extra.STREAM");
        }

        public int fD() {
        }

        public String[] fE() {
        }

        public String[] fF() {
        }

        public String[] fG() {
        }

        public Drawable fH() {
        }

        public Drawable fI() {
        }

        public CharSequence fJ() {
        }

        public boolean fz() {
        }

        public ComponentName getCallingActivity() {
        }

        public String getCallingPackage() {
            return this.Pp;
        }

        public String getHtmlText() {
        }

        public String getSubject() {
        }

        public CharSequence getText() {
            return this.mIntent.getCharSequenceExtra("android.intent.extra.TEXT");
        }

        public String getType() {
        }
    }

    public static final String EXTRA_CALLING_PACKAGE;
    public static final String Pg;
    public static final String Ph;
    public static final String Pi;
    private static final String Pj;

    public static ComponentName Wwwwwwwwwwwwwwwwwww(Activity activity0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwww(Activity activity0) {
    }

    static ComponentName Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
        String s = intent0.getStringExtra("androidx.core.app.EXTRA_CALLING_PACKAGE");
        return s == null ? intent0.getStringExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE") : s;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, int v, IntentBuilder shareCompat$IntentBuilder0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, IntentBuilder shareCompat$IntentBuilder0) {
    }
}

