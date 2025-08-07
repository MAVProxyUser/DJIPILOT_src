package com.dji.industry.pilot.flightbase.flightinfo;

import android.view.View;

public interface IFlightInfoDisplay {
    public @interface DisplayMode {
    }

    public static final String dzg;
    public static final int dzh;
    public static final int dzi;

    void Z(View arg1);

    void ats();

    void destroy();

    View getView();
}

