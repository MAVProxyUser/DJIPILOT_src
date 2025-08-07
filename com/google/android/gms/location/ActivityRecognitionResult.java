package com.google.android.gms.location;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collections;
import java.util.List;

public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    private Bundle extras;
    private List zze;
    private long zzf;
    private long zzg;
    private int zzh;

    static {
    }

    public ActivityRecognitionResult(DetectedActivity detectedActivity0, long v, long v1) {
    }

    private ActivityRecognitionResult(DetectedActivity detectedActivity0, long v, long v1, int v2, Bundle bundle0) {
        this(Collections.singletonList(detectedActivity0), v, v1, 0, null);
    }

    public ActivityRecognitionResult(List list0, long v, long v1) {
    }

    public ActivityRecognitionResult(List list0, long v, long v1, int v2, Bundle bundle0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static ActivityRecognitionResult extractResult(Intent intent0) {
    }

    public int getActivityConfidence(int v) {
    }

    public long getElapsedRealtimeMillis() {
    }

    public DetectedActivity getMostProbableActivity() {
        return (DetectedActivity)this.zze.get(0);
    }

    public List getProbableActivities() {
    }

    public long getTime() {
        return this.zzf;
    }

    public static boolean hasResult(Intent intent0) {
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[]{((long)this.zzf), ((long)this.zzg), ((int)this.zzh), this.zze, this.extras});
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    private static List zza(Intent intent0) {
    }

    private static boolean zza(Bundle bundle0, Bundle bundle1) {
        if(bundle0 == null && bundle1 == null) {
            return true;
        }
        if(bundle0 == null && bundle1 != null || bundle0 != null && bundle1 == null) {
            return false;
        }
        if(bundle0.size() != bundle1.size()) {
            return false;
        }
        for(Object object0: bundle0.keySet()) {
            String s = (String)object0;
            if(!bundle1.containsKey(s)) {
                return false;
            }
            if(bundle0.get(s) == null) {
                if(bundle1.get(s) == null) {
                    continue;
                }
                return false;
            }
            if((bundle0.get(s) instanceof Bundle)) {
                if(ActivityRecognitionResult.zza(bundle0.getBundle(s), bundle1.getBundle(s))) {
                    continue;
                }
                return false;
            }
            if(bundle0.get(s).equals(bundle1.get(s))) {
                continue;
            }
            return false;
        }
        return true;
    }
}

