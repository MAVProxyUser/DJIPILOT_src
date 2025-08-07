package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.lifecycle.ViewModelStore;

final class FragmentState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    Fragment aoO;
    final Bundle mArguments;
    final String mClassName;
    final int mContainerId;
    final boolean mDetached;
    final int mFragmentId;
    final boolean mFromLayout;
    final boolean mHidden;
    final int mIndex;
    final boolean mRetainInstance;
    Bundle mSavedFragmentState;
    final String mTag;

    static {
    }

    FragmentState(Parcel parcel0) {
    }

    FragmentState(Fragment fragment0) {
    }

    public Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentHostCallback fragmentHostCallback0, FragmentContainer fragmentContainer0, Fragment fragment0, FragmentManagerNonConfig fragmentManagerNonConfig0, ViewModelStore viewModelStore0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class androidx.fragment.app.FragmentState.1 implements Parcelable.Creator {
        androidx.fragment.app.FragmentState.1() {
            super();
        }

        public FragmentState Wwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
        }

        public FragmentState[] aa(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

