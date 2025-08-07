package com.autonavi.amap.mapcore.interfaces;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.amap.api.maps.AMapOptions;

public interface IMapFragmentDelegate {
    IAMap getMap() throws RemoteException;

    boolean isReady() throws RemoteException;

    void onCreate(Bundle arg1) throws RemoteException;

    View onCreateView(LayoutInflater arg1, ViewGroup arg2, Bundle arg3) throws RemoteException;

    void onDestroy() throws RemoteException;

    void onDestroyView() throws RemoteException;

    void onInflate(Activity arg1, AMapOptions arg2, Bundle arg3) throws RemoteException;

    void onLowMemory() throws RemoteException;

    void onPause() throws RemoteException;

    void onResume() throws RemoteException;

    void onSaveInstanceState(Bundle arg1) throws RemoteException;

    void setContext(Context arg1);

    void setOptions(AMapOptions arg1);

    void setVisibility(int arg1);
}

