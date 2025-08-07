package dji.pilot.flyforbid;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.forbid.DJIFlyForbidController.FlyfrbDatabaseInitEvent;
import dji.pilot.flyunlimit.interfaces.GetUnlockListCallback;
import dji.publics.event.ExploreEvent;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlyforbidUpdateService {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlyforbidCheckEvent extends Enum {
        public static final enum FlyforbidCheckEvent DISK_FULL_FOR_SQL;
        public static final enum FlyforbidCheckEvent appExpired;
        public static final enum FlyforbidCheckEvent failed;
        private static final FlyforbidCheckEvent[] lvV;

        static {
        }

        private FlyforbidCheckEvent(String s, int v) {
        }

        public static FlyforbidCheckEvent valueOf(String s) {
        }

        public static FlyforbidCheckEvent[] values() {
        }
    }

    private static FlyforbidUpdateService lvN;
    private static final long lvO;
    private static final int lvP;
    private Handler lvQ;
    private static boolean lvR;
    public static boolean lvS;
    private static boolean lvT;
    private Context mContext;

    static {
    }

    private FlyforbidUpdateService(Looper looper0) {

        class dji.pilot.flyforbid.FlyforbidUpdateService.1 implements Handler.Callback {
            final FlyforbidUpdateService lvU;

            dji.pilot.flyforbid.FlyforbidUpdateService.1(FlyforbidUpdateService flyforbidUpdateService0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    public static FlyforbidUpdateService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Looper looper0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidUpdateService flyforbidUpdateService0) {
        flyforbidUpdateService0.dKH();
    }

    private void dKH() {

        class dji.pilot.flyforbid.FlyforbidUpdateService.2 implements GetUnlockListCallback {
            final FlyforbidUpdateService lvU;

            dji.pilot.flyforbid.FlyforbidUpdateService.2() {
                FlyforbidUpdateService.this = flyforbidUpdateService0;
                super();
            }

            @Override  // dji.pilot.flyunlimit.interfaces.GetUnlockListCallback
            public void gd(List list0) {
                FlyforbidUpdateService.vs(true);
            }

            @Override  // dji.pilot.flyunlimit.interfaces.GetUnlockListCallback
            public void kL(String s) {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.GetUnlockListCallback
            public void onSuccess(List list0) {
            }
        }

    }

    private void dKI() {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    public void onEvent3BackgroundThread(FlyfrbDatabaseInitEvent dJIFlyForbidController$FlyfrbDatabaseInitEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(ExploreEvent exploreEvent0) {
        if(exploreEvent0 == ExploreEvent.USER_LOGIN) {
            this.dKI();
        }
    }

    static boolean vs(boolean z) {
        FlyforbidUpdateService.lvT = z;
        return z;
    }
}

