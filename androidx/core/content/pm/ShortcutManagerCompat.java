package androidx.core.content.pm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ShortcutManager;
import android.os.Build.VERSION;
import java.util.List;

public class ShortcutManagerCompat {
    public static final String EXTRA_SHORTCUT_ID;
    static final String Qn;
    static final String Qo;
    private static volatile ShortcutInfoCompatSaver Qp;

    static {
    }

    private static ShortcutInfoCompatSaver Www(Context context0) {
    }

    public static void Wwww(Context context0) {
    }

    public static List Wwwww(Context context0) {
    }

    public static int Wwwwww(Context context0) {
    }

    public static boolean Wwwwwww(Context context0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ShortcutInfoCompat shortcutInfoCompat0) {
        Intent intent0 = Build.VERSION.SDK_INT < 26 ? null : ((ShortcutManager)context0.getSystemService(ShortcutManager.class)).createShortcutResultIntent(shortcutInfoCompat0.fK());
        if(intent0 == null) {
            intent0 = new Intent();
        }
        return shortcutInfoCompat0.Wwwwwwwwwwwwwwwwwwwwwwwww(intent0);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ShortcutInfoCompat shortcutInfoCompat0, IntentSender intentSender0) {
        if(Build.VERSION.SDK_INT >= 26) {
            return ((ShortcutManager)context0.getSystemService(ShortcutManager.class)).requestPinShortcut(shortcutInfoCompat0.fK(), intentSender0);
        }
        if(!ShortcutManagerCompat.Wwwwwww(context0)) {
            return false;
        }
        Intent intent0 = shortcutInfoCompat0.Wwwwwwwwwwwwwwwwwwwwwwwww(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"));
        if(intentSender0 == null) {
            context0.sendBroadcast(intent0);
            return true;
        }
        context0.sendOrderedBroadcast(intent0, null, new BroadcastReceiver(intentSender0) {
            final IntentSender Qq;

            @Override  // android.content.BroadcastReceiver
            public void onReceive(Context context0, Intent intent0) {
            }
        }, null, -1, null, null);
        return true;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0) {
    }
}

