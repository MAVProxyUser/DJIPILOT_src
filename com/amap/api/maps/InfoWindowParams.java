package com.amap.api.maps;

import android.view.View;

public class InfoWindowParams {
    public static final int INFOWINDOW_TYPE_IMAGE;
    public static final int INFOWINDOW_TYPE_VIEW;
    private int a;
    private int b;
    private View c;
    private View d;

    public View getInfoContents() {
        return this.d;
    }

    public View getInfoWindow() {
    }

    public int getInfoWindowType() {
    }

    public long getInfoWindowUpdateTime() {
    }

    public void setInfoContent(View view0) {
    }

    public void setInfoWindow(View view0) {
    }

    public void setInfoWindowType(int v) {
        this.a = v;
    }

    public void setInfoWindowUpdateTime(int v) {
        this.b = v;
    }
}

