package com.squareup.wire;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import okio.ByteString;

public abstract class AndroidMessage extends Message implements Parcelable {
    static final class ProtoAdapterCreator implements Parcelable.Creator {
        private final ProtoAdapter izO;

        ProtoAdapterCreator(ProtoAdapter protoAdapter0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

    protected AndroidMessage(ProtoAdapter protoAdapter0, ByteString byteString0) {
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
    }

    public static Parcelable.Creator newCreator(ProtoAdapter protoAdapter0) {
        return new ProtoAdapterCreator(protoAdapter0);
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }
}

