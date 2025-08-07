package dji.thirdparty.plogger;

public interface Printer {
    void d(Object arg1);

    void d(String arg1, Object[] arg2);

    void e(String arg1, Object[] arg2);

    void e(Throwable arg1, String arg2, Object[] arg3);

    Settings getSettings();

    void i(String arg1, Object[] arg2);

    Settings init(String arg1);

    void json(String arg1);

    void log(int arg1, String arg2, String arg3, Throwable arg4);

    void resetSettings();

    Printer t(String arg1, int arg2);

    void v(String arg1, Object[] arg2);

    void w(String arg1, Object[] arg2);

    void wtf(String arg1, Object[] arg2);

    void xml(String arg1);
}

