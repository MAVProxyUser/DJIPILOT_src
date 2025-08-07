package uk.co.senab.photoview.log;

import android.util.Log;

public class LoggerDefault implements Logger {
    @Override  // uk.co.senab.photoview.log.Logger
    public int d(String s, String s1) {
        return Log.d(s, s1);
    }

    @Override  // uk.co.senab.photoview.log.Logger
    public int d(String s, String s1, Throwable throwable0) {
    }

    @Override  // uk.co.senab.photoview.log.Logger
    public int e(String s, String s1) {
    }

    @Override  // uk.co.senab.photoview.log.Logger
    public int e(String s, String s1, Throwable throwable0) {
    }

    @Override  // uk.co.senab.photoview.log.Logger
    public int i(String s, String s1) {
    }

    @Override  // uk.co.senab.photoview.log.Logger
    public int i(String s, String s1, Throwable throwable0) {
    }

    @Override  // uk.co.senab.photoview.log.Logger
    public int v(String s, String s1) {
        return Log.v(s, s1);
    }

    @Override  // uk.co.senab.photoview.log.Logger
    public int v(String s, String s1, Throwable throwable0) {
    }

    @Override  // uk.co.senab.photoview.log.Logger
    public int w(String s, String s1) {
        return Log.w(s, s1);
    }

    @Override  // uk.co.senab.photoview.log.Logger
    public int w(String s, String s1, Throwable throwable0) {
    }
}

