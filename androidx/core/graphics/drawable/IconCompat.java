package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent.ShortcutIconResource;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.core.content.ContextCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

public class IconCompat extends CustomVersionedParcelable {
    public @interface IconType {
    }

    public static final int Sd;
    private static final float Se;
    private static final float Sf;
    private static final float Sg;
    private static final float Sh;
    private static final float Sj;
    private static final int Sk;
    private static final int Sl;
    private static final String Sm;
    private static final String So;
    private static final String Sp;
    private static final String Sq;
    private static final String Sr;
    private static final String St;
    Object Su;
    public Parcelable Sv;
    public int Sw;
    public int Sx;
    static final PorterDuff.Mode Sy;
    public String Sz;
    private static final String TAG;
    public static final int TYPE_ADAPTIVE_BITMAP;
    public static final int TYPE_BITMAP;
    public static final int TYPE_DATA;
    public static final int TYPE_RESOURCE;
    public static final int TYPE_UNKNOWN;
    public static final int TYPE_URI;
    public byte[] mData;
    public ColorStateList mTintList;
    PorterDuff.Mode mTintMode;
    public int mType;

    static {
    }

    public IconCompat() {
    }

    private IconCompat(int v) {
    }

    @Override  // androidx.versionedparcelable.CustomVersionedParcelable
    public void Illlllll(boolean z) {
        this.Sz = this.mTintMode.name();
        switch(this.mType) {
            case -1: {
                if(!z) {
                    this.Sv = (Parcelable)this.Su;
                    return;
                }
                throw new IllegalArgumentException("Can\'t serialize Icon created with IconCompat#createFromIcon");
            }
            case 2: {
                this.mData = ((String)this.Su).getBytes(Charset.forName("UTF-16"));
                return;
            }
            case 3: {
                this.mData = (byte[])this.Su;
                return;
            }
            case 1: 
            case 5: {
                if(z) {
                    Bitmap bitmap0 = (Bitmap)this.Su;
                    ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
                    bitmap0.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream0);
                    this.mData = byteArrayOutputStream0.toByteArray();
                    return;
                }
                this.Sv = (Parcelable)this.Su;
                return;
            }
            case 4: 
            case 6: {
                this.mData = this.Su.toString().getBytes(Charset.forName("UTF-16"));
                return;
            }
            default: {
                return;
            }
        }
    }

    private InputStream Kkkkkkkkkkkkkkkkkkkkkk(Context context0) {
        Uri uri0 = this.getUri();
        String s = uri0.getScheme();
        if(("content".equals(s)) || ("file".equals(s))) {
            return context0.getContentResolver().openInputStream(uri0);
        }
        try {
            return new FileInputStream(new File(((String)this.Su)));
        }
        catch(FileNotFoundException fileNotFoundException0) {
            Log.w("IconCompat", "Unable to load image from path: " + uri0, fileNotFoundException0);
            return null;
        }
        try {
            return context0.getContentResolver().openInputStream(uri0);
        }
        catch(Exception exception0) {
            Log.w("IconCompat", "Unable to load image from URI: " + uri0, exception0);
            return null;
        }
    }

    private Drawable Kkkkkkkkkkkkkkkkkkkkkkk(Context context0) {
    }

    public static IconCompat Kkkkkkkkkkkkkkkkkkkkkkk(String s) {
    }

    public static IconCompat Kkkkkkkkkkkkkkkkkkkkkkkk(String s) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(Context context0) {
        if(this.mType == 2) {
            String s = (String)this.Su;
            if(!s.contains(":")) {
                return;
            }
            String s1 = s.split(":", -1)[1];
            String s2 = s1.split("/", -1)[0];
            String s3 = s1.split("/", -1)[1];
            String s4 = s.split(":", -1)[0];
            int v = IconCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwww(context0, s4).getIdentifier(s3, s2, s4);
            if(this.Sw != v) {
                Log.i("IconCompat", "Id has changed for " + s4 + "/" + s3);
                this.Sw = v;
            }
        }
    }

    public Icon Kkkkkkkkkkkkkkkkkkkkkkkkk(Context context0) {
    }

    public static IconCompat Wwwwwwwwwwwwwww(Context context0, int v) {
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    private static Resources Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
        if("android".equals(s)) {
            return Resources.getSystem();
        }
        PackageManager packageManager0 = context0.getPackageManager();
        try {
            ApplicationInfo applicationInfo0 = packageManager0.getApplicationInfo(s, 0x2000);
            if(applicationInfo0 != null) {
                return packageManager0.getResourcesForApplication(applicationInfo0);
            }
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", s), packageManager$NameNotFoundException0);
            return null;
        }
        return null;
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0) {
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0) {
    }

    private static Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon icon0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon icon0) {
        if(Build.VERSION.SDK_INT >= 28) {
            return icon0.getResId();
        }
        try {
            return (int)(((Integer)icon0.getClass().getMethod("getResId").invoke(icon0)));
        }
        catch(IllegalAccessException illegalAccessException0) {
            Log.e("IconCompat", "Unable to get icon resource", illegalAccessException0);
            return 0;
        }
        catch(InvocationTargetException invocationTargetException0) {
            Log.e("IconCompat", "Unable to get icon resource", invocationTargetException0);
            return 0;
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            Log.e("IconCompat", "Unable to get icon resource", noSuchMethodException0);
            return 0;
        }
    }

    public IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon icon0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon icon0) {
    }

    static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, boolean z) {
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon icon0) {
    }

    public IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PorterDuff.Mode porterDuff$Mode0) {
        this.mTintMode = porterDuff$Mode0;
        return this;
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Icon icon0) {
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, String s, int v) {
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon icon0) {
    }

    public static IconCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0, Drawable drawable0, Context context0) {
        Bitmap bitmap0;
        this.Kkkkkkkkkkkkkkkkkkkkkkkk(context0);
        switch(this.mType) {
            case 1: {
                bitmap0 = (Bitmap)this.Su;
                if(drawable0 != null) {
                    bitmap0 = bitmap0.copy(bitmap0.getConfig(), true);
                }
                break;
            }
            case 2: {
                try {
                    Context context1 = context0.createPackageContext(this.getResPackage(), 0);
                    if(drawable0 == null) {
                        intent0.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(context1, this.Sw));
                        return;
                    }
                    Drawable drawable1 = ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context1, this.Sw);
                    if(drawable1.getIntrinsicWidth() > 0 && drawable1.getIntrinsicHeight() > 0) {
                        bitmap0 = Bitmap.createBitmap(drawable1.getIntrinsicWidth(), drawable1.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    }
                    else {
                        int v = ((ActivityManager)context1.getSystemService("activity")).getLauncherLargeIconSize();
                        bitmap0 = Bitmap.createBitmap(v, v, Bitmap.Config.ARGB_8888);
                    }
                    drawable1.setBounds(0, 0, bitmap0.getWidth(), bitmap0.getHeight());
                    drawable1.draw(new Canvas(bitmap0));
                    break;
                }
                catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                    throw new IllegalArgumentException("Can\'t find package " + this.Su, packageManager$NameNotFoundException0);
                }
            }
            case 5: {
                bitmap0 = IconCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Bitmap)this.Su), true);
                break;
            }
            default: {
                throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
            }
        }
        if(drawable0 != null) {
            int v1 = bitmap0.getWidth();
            int v2 = bitmap0.getHeight();
            drawable0.setBounds(v1 / 2, v2 / 2, v1, v2);
            drawable0.draw(new Canvas(bitmap0));
        }
        intent0.putExtra("android.intent.extra.shortcut.ICON", bitmap0);
    }

    private static String Zz(int v) {
    }

    public IconCompat Zzz(int v) {
    }

    public Bitmap getBitmap() {
    }

    public int getResId() {
        if(this.mType == -1 && Build.VERSION.SDK_INT >= 23) {
            return IconCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Icon)this.Su));
        }
        if(this.mType == 2) {
            return this.Sw;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String getResPackage() {
    }

    public int getType() {
        return this.mType != -1 || Build.VERSION.SDK_INT < 23 ? this.mType : IconCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Icon)this.Su));
    }

    public Uri getUri() {
    }

    public Icon gm() {
    }

    @Override  // androidx.versionedparcelable.CustomVersionedParcelable
    public void gn() {
    }

    public Drawable loadDrawable(Context context0) {
    }

    public Bundle toBundle() {
    }

    @Override
    public String toString() {
    }
}

