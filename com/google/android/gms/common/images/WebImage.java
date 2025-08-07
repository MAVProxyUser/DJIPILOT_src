package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private final int zane;
    private final int zanf;
    private final Uri zang;

    static {
    }

    WebImage(int v, Uri uri0, int v1, int v2) {
    }

    public WebImage(Uri uri0) throws IllegalArgumentException {
    }

    public WebImage(Uri uri0, int v, int v1) throws IllegalArgumentException {
    }

    public WebImage(JSONObject jSONObject0) throws IllegalArgumentException {
        this(WebImage.zaa(jSONObject0), jSONObject0.optInt("width", 0), jSONObject0.optInt("height", 0));
    }

    @Override
    public final boolean equals(Object object0) {
    }

    public final int getHeight() {
    }

    public final Uri getUrl() {
    }

    public final int getWidth() {
    }

    @Override
    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zang, ((int)this.zane), ((int)this.zanf)});
    }

    public final JSONObject toJson() {
    }

    @Override
    public final String toString() {
        return String.format(Locale.US, "Image %dx%d %s", ((int)this.zane), ((int)this.zanf), this.zang.toString());
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    private static Uri zaa(JSONObject jSONObject0) {
        if(jSONObject0.has("url")) {
            try {
                return Uri.parse(jSONObject0.getString("url"));
            }
            catch(JSONException unused_ex) {
                return null;
            }
        }
        return null;
    }
}

