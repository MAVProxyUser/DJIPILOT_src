package com.dji.industry.pilot.flightbase.checklist.compass;

import android.content.Context;
import android.content.DialogInterface;

public class CompassDialogManager {
    static class LazyHolder {
        private static CompassDialogManager due;

        static {
            LazyHolder.due = new CompassDialogManager(null);
        }

        static CompassDialogManager asB() {
            return LazyHolder.due;
        }
    }

    private CompassCalibrationDialog dud;

    private CompassDialogManager() {
    }

    CompassDialogManager(com.dji.industry.pilot.flightbase.checklist.compass.CompassDialogManager.1 compassDialogManager$10) {
    }

    public void Ooooooooooo(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
        this.dud = null;
    }

    public void dismiss() {
    }

    public static CompassDialogManager getInstance() {
        return LazyHolder.asB();
    }

    public static void lambda$mPYU0dmCz8cQeiFBqS5F4QS3fHA(CompassDialogManager compassDialogManager0, DialogInterface dialogInterface0) {
    }

    class com.dji.industry.pilot.flightbase.checklist.compass.CompassDialogManager.1 {
    }

}

