package com.autonavi.amap.mapcore.interfaces;

import android.graphics.Typeface;
import android.os.RemoteException;

public interface IText extends IOverlayImage {
    int getAlignX() throws RemoteException;

    int getAlignY() throws RemoteException;

    int getBackgroundColor() throws RemoteException;

    int getFontColor() throws RemoteException;

    int getFontSize() throws RemoteException;

    String getText() throws RemoteException;

    Typeface getTypeface() throws RemoteException;

    void setAlign(int arg1, int arg2) throws RemoteException;

    void setBackgroundColor(int arg1) throws RemoteException;

    void setFontColor(int arg1) throws RemoteException;

    void setFontSize(int arg1) throws RemoteException;

    void setText(String arg1) throws RemoteException;

    void setTypeface(Typeface arg1) throws RemoteException;
}

