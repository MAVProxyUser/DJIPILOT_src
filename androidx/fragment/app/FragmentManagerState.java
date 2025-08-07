package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    int anE;
    FragmentState[] aoK;
    int[] aoL;
    BackStackState[] aoM;
    int aoN;

    static {
        FragmentManagerState.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public FragmentManagerState Wwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
            }

            public FragmentManagerState[] Z(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.Z(v);
            }
        };
    }

    public FragmentManagerState() {
        this.aoN = -1;
    }

    public FragmentManagerState(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

