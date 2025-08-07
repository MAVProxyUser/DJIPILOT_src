package uk.co.senab.photoview.log;

public interface Logger {
    int d(String arg1, String arg2);

    int d(String arg1, String arg2, Throwable arg3);

    int e(String arg1, String arg2);

    int e(String arg1, String arg2, Throwable arg3);

    int i(String arg1, String arg2);

    int i(String arg1, String arg2, Throwable arg3);

    int v(String arg1, String arg2);

    int v(String arg1, String arg2, Throwable arg3);

    int w(String arg1, String arg2);

    int w(String arg1, String arg2, Throwable arg3);
}

