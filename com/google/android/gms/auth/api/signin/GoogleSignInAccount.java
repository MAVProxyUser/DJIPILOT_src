package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    private String mId;
    private final int versionCode;
    private static Clock zae;
    private String zaf;
    private String zag;
    private String zah;
    private Uri zai;
    private String zaj;
    private long zak;
    private String zal;
    private List zam;
    private String zan;
    private String zao;
    private Set zap;

    static {
        GoogleSignInAccount.CREATOR = new zab();
        GoogleSignInAccount.zae = DefaultClock.getInstance();
    }

    GoogleSignInAccount(int v, String s, String s1, String s2, String s3, Uri uri0, String s4, long v1, String s5, List list0, String s6, String s7) {
    }

    public static GoogleSignInAccount createDefault() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Account getAccount() {
    }

    public String getDisplayName() {
    }

    public String getEmail() {
    }

    public String getFamilyName() {
    }

    public String getGivenName() {
    }

    public Set getGrantedScopes() {
        return new HashSet(this.zam);
    }

    public String getId() {
    }

    public String getIdToken() {
        return this.zaf;
    }

    public Uri getPhotoUrl() {
    }

    public Set getRequestedScopes() {
    }

    public String getServerAuthCode() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isExpired() {
    }

    public GoogleSignInAccount requestExtraScopes(Scope[] arr_scope) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = SafeParcelWriter.beginObjectHeader(parcel0);
        SafeParcelWriter.writeInt(parcel0, 1, this.versionCode);
        SafeParcelWriter.writeString(parcel0, 2, this.getId(), false);
        SafeParcelWriter.writeString(parcel0, 3, this.getIdToken(), false);
        SafeParcelWriter.writeString(parcel0, 4, this.getEmail(), false);
        SafeParcelWriter.writeString(parcel0, 5, this.getDisplayName(), false);
        SafeParcelWriter.writeParcelable(parcel0, 6, this.getPhotoUrl(), v, false);
        SafeParcelWriter.writeString(parcel0, 7, this.getServerAuthCode(), false);
        SafeParcelWriter.writeLong(parcel0, 8, this.zak);
        SafeParcelWriter.writeString(parcel0, 9, this.zal, false);
        SafeParcelWriter.writeTypedList(parcel0, 10, this.zam, false);
        SafeParcelWriter.writeString(parcel0, 11, this.getGivenName(), false);
        SafeParcelWriter.writeString(parcel0, 12, this.getFamilyName(), false);
        SafeParcelWriter.finishObjectHeader(parcel0, v1);
    }

    static final int zaa(Scope scope0, Scope scope1) {
    }

    public static GoogleSignInAccount zaa(String s) throws JSONException {
    }

    private static GoogleSignInAccount zaa(String s, String s1, String s2, String s3, String s4, String s5, Uri uri0, Long long0, String s6, Set set0) {
    }

    public final String zab() {
    }

    public final String zac() {
    }

    private final JSONObject zad() {
    }
}

