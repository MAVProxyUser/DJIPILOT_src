package dji.internal.version;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.log.DJILog;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.util.DjiSharedPreferencesManager;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public abstract class DJIVersionBaseComponent {
    public static class DJIDeviceVersionList {
        public ArrayList list;

    }

    private static final String TAG;
    public Handler handler;
    protected static final int jND;
    private static final boolean jNV;
    private String jNW;
    private ArrayList jNX;
    private String jNY;
    public Runnable jNZ;
    private boolean jOa;

    private void Wwwww(String s, boolean z) {
    }

    private void Wwwwwwwww(ArrayList arrayList0) {
    }

    private boolean Wwwwwwwwww(ArrayList arrayList0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionBaseComponent dJIVersionBaseComponent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionBaseComponent dJIVersionBaseComponent0, ArrayList arrayList0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradePack dJIModelUpgradePackList$DJIUpgradePack0, ArrayList arrayList0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionBaseComponent dJIVersionBaseComponent0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionBaseComponent dJIVersionBaseComponent0, ArrayList arrayList0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionBaseComponent dJIVersionBaseComponent0, String s, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionBaseComponent dJIVersionBaseComponent0, boolean z) {
    }

    protected abstract String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradePack arg1);

    protected abstract ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIModelUpgradePackList arg1);

    private void bMd() {
    }

    public void destroy() {
    }

    protected abstract String[] dhd();

    public String dhe() {
    }

    public String dhf() {
        ArrayList arrayList0 = this.dhk();
        if(arrayList0 == null) {
            return null;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("---------------local---------------\n");
        for(Object object0: arrayList0) {
            stringBuilder0.append(((DJIDeviceVersion)object0).toString() + "\n");
        }
        stringBuilder0.append("------------------------------\n");
        return stringBuilder0.toString();
    }

    public void dhg() {
    }

    protected void dhh() {
    }

    public boolean dhi() {
    }

    protected void dhj() {

        class dji.internal.version.DJIVersionBaseComponent.3 implements ResultCallBack {
            final DJIVersionBaseComponent jOb;

            dji.internal.version.DJIVersionBaseComponent.3(DJIVersionBaseComponent dJIVersionBaseComponent0) {
            }

            @Override  // dji.internal.version.DJIDeviceVersionRequest$ResultCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ArrayList arrayList0) {
            }
        }

    }

    private ArrayList dhk() {
    }

    protected abstract String getComponentName();

    protected DeviceType getDeviceType() {
    }

    public void init(Context context0) {

        class dji.internal.version.DJIVersionBaseComponent.1 implements Handler.Callback {
            final DJIVersionBaseComponent jOb;

            dji.internal.version.DJIVersionBaseComponent.1(DJIVersionBaseComponent dJIVersionBaseComponent0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {

                class dji.internal.version.DJIVersionBaseComponent.1.1 extends Thread {
                    final dji.internal.version.DJIVersionBaseComponent.1 jOc;

                    dji.internal.version.DJIVersionBaseComponent.1.1(String s) {
                        dji.internal.version.DJIVersionBaseComponent.1.this = dJIVersionBaseComponent$10;
                        super(s);
                    }

                    @Override
                    public void run() {
                        dji.internal.version.DJIVersionBaseComponent.1.this.jOb.dhj();
                    }
                }

            }
        }


        class dji.internal.version.DJIVersionBaseComponent.2 implements Runnable {
            final DJIVersionBaseComponent jOb;

            dji.internal.version.DJIVersionBaseComponent.2(DJIVersionBaseComponent dJIVersionBaseComponent0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void j(String s, String s1) throws ClassNotFoundException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
    }

    private void log(String s) {
        DJILog.d("DJIVersionBaseComponent", s, new Object[0]);
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DJIRemoteVersionInfo dJIRemoteVersionInfo0) {
        this.bMd();
    }

    private String wY(String s) throws ClassNotFoundException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        return DjiSharedPreferencesManager.Wwwwwww(0x328B.getApplicationContext(), "DJIVersionBaseComponent_" + s, null);
    }
}

