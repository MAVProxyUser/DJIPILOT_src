package com.google.android.gms.location;

import android.os.IInterface;
import android.os.RemoteException;

public interface zzu extends IInterface {
    void onLocationAvailability(LocationAvailability arg1) throws RemoteException;

    void onLocationResult(LocationResult arg1) throws RemoteException;
}

