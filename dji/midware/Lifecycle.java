package dji.midware;

import android.content.Context;
import android.content.Intent;

public class Lifecycle {
    public static final String jTW;
    public static final String jTX;
    public static final String jTY;

    public static void Illllllllllllllllllllllllllll(Context context0, String s) {
    }

    public static void Kk(Context context0, String s) {
    }

    public static void Wwwwwwwww(Context context0, String s, String s1) {
        Intent intent0 = new Intent();
        intent0.setAction(s);
        intent0.setPackage("com.dji.industry.pilot");
        if(s1 != null) {
            intent0.putExtra("status", s1);
        }
        context0.sendBroadcast(intent0);
    }
}

