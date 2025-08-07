package com.google.android.gms.common.server.response;

import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

public abstract class FastSafeParcelableJsonResponse extends FastJsonResponse implements SafeParcelable {
    @Override  // android.os.Parcelable
    public final int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    public Object getValueObject(String s) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isPrimitiveFieldSet(String s) {
    }

    public byte[] toByteArray() {
    }
}

