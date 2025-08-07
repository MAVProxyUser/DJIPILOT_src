package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable.Creator;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int mType;
    private final int zalf;
    private ParcelFileDescriptor zalg;
    private Bitmap zalh;
    private boolean zali;
    private File zalj;

    static {
    }

    BitmapTeleporter(int v, ParcelFileDescriptor parcelFileDescriptor0, int v1) {
    }

    public BitmapTeleporter(Bitmap bitmap0) {
    }

    public Bitmap get() {
    }

    public void release() {
    }

    public void setTempDir(File file0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    private static void zaa(Closeable closeable0) {
        try {
            closeable0.close();
        }
        catch(IOException iOException0) {
            Log.w("BitmapTeleporter", "Could not close stream", iOException0);
        }
    }

    private final FileOutputStream zabz() {
    }
}

