package dji.log;

import android.content.Context;
import android.util.Log;

class DJILogConsolePrinter {
    private DJILogConsoleConfig config;

    private String formatMsg(int v, String s, String s1) {
    }

    private String formatTag(int v, String s) {
    }

    public void init(Context context0, DJILogConsoleConfig dJILogConsoleConfig0) {
    }

    void println(int v, String s, String s1) {
        if(this.config != null && (this.config.isAllow(v))) {
            Log.println(v, this.formatTag(v, s), this.formatMsg(v, s, s1));
        }
    }
}

