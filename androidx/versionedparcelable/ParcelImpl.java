package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final VersionedParcelable aTP;

    static {
    }

    protected ParcelImpl(Parcel parcel0) {
    }

    public ParcelImpl(VersionedParcelable versionedParcelable0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public VersionedParcelable ra() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class androidx.versionedparcelable.ParcelImpl.1 implements Parcelable.Creator {
        androidx.versionedparcelable.ParcelImpl.1() {
            super();
        }

        public ParcelImpl Wwwwwwwwwwww(Parcel parcel0) {
            return new ParcelImpl(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public ParcelImpl[] cs(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

