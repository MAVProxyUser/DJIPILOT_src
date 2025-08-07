package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi;

import android.graphics.Canvas;
import android.graphics.Paint;
import dji.keysdk.DJIKey;

public interface HSIContract {
    public interface HSIContainer {
        void Wwwwwwwwwwwwwwwwwwwwwwww(DJIKey arg1);

        void ame();

        int getAircraftSize();

        float getCalibrationAreaWidth();

        float getCompassBitmapOffset();

        float getCurrentDegree();

        float getDegreeIndicatorHeight();

        int getHeight();

        int getVisibleDistanceInHsiInMeters();

        int getWidth();
    }

    public interface HSILayer {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey arg1, Object arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas arg1, Paint arg2, int arg3);

        void onStart();

        void onStop();
    }

}

