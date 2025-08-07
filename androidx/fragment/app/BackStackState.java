package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;

final class BackStackState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    final int amF;
    final int amG;
    final int amK;
    final CharSequence amL;
    final int amM;
    final CharSequence amN;
    final ArrayList amO;
    final ArrayList amP;
    final boolean amQ;
    final int[] amX;
    final int mIndex;
    final String mName;

    static {
    }

    public BackStackState(Parcel parcel0) {
    }

    public BackStackState(BackStackRecord backStackRecord0) {
    }

    public BackStackRecord Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManagerImpl fragmentManagerImpl0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class androidx.fragment.app.BackStackState.1 implements Parcelable.Creator {
        public BackStackState[] Q(int v) {
        }

        public BackStackState Wwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

