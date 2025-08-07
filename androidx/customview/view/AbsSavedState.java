package androidx.customview.view;

import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public abstract class AbsSavedState implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final AbsSavedState EMPTY_STATE;
    private final Parcelable mSuperState;

    static {
        AbsSavedState.EMPTY_STATE = new AbsSavedState() {
        };
        AbsSavedState.CREATOR = new Parcelable.ClassLoaderCreator() {
            public AbsSavedState Wwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(parcel0, null);
            }

            public AbsSavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
                if(parcel0.readParcelable(classLoader0) == null) {
                    return AbsSavedState.EMPTY_STATE;
                }
                throw new IllegalStateException("superState must be null");
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$ClassLoaderCreator
            public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(parcel0, classLoader0);
            }

            public AbsSavedState[] l(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    private AbsSavedState() {
    }

    protected AbsSavedState(Parcel parcel0) {
    }

    protected AbsSavedState(Parcel parcel0, ClassLoader classLoader0) {
        Parcelable parcelable0 = parcel0.readParcelable(classLoader0);
        if(parcelable0 == null) {
            parcelable0 = AbsSavedState.EMPTY_STATE;
        }
        this.mSuperState = parcelable0;
    }

    protected AbsSavedState(Parcelable parcelable0) {
    }

    AbsSavedState(androidx.customview.view.AbsSavedState.1 absSavedState$10) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Parcelable getSuperState() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

