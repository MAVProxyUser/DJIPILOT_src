package android.support.v4.os;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class ResultReceiver implements Parcelable {
    class MyResultReceiver extends Stub {
        MyResultReceiver(ResultReceiver resultReceiver0) {
        }

        @Override  // android.support.v4.os.IResultReceiver
        public void send(int v, Bundle bundle0) {
        }
    }

    class MyRunnable implements Runnable {
        final int mResultCode;
        final Bundle mResultData;

        MyRunnable(ResultReceiver resultReceiver0, int v, Bundle bundle0) {
        }

        @Override
        public void run() {
            ResultReceiver.this.onReceiveResult(this.mResultCode, this.mResultData);
        }
    }

    public static final Parcelable.Creator CREATOR;
    final Handler mHandler;
    final boolean mLocal;
    IResultReceiver mReceiver;

    static {
    }

    public ResultReceiver(Handler handler0) {
        this.mLocal = true;
        this.mHandler = handler0;
    }

    ResultReceiver(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    protected void onReceiveResult(int v, Bundle bundle0) {
    }

    public void send(int v, Bundle bundle0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    class android.support.v4.os.ResultReceiver.1 implements Parcelable.Creator {
        public ResultReceiver createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public ResultReceiver[] newArray(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

