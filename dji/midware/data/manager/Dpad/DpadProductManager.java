package dji.midware.data.manager.Dpad;

import android.os.Build;
import dji.log.DJILog;
import dji.midware.data.config.Dpad.DpadProductType;

public class DpadProductManager {
    private static final String TAG;
    private DpadProductType keT;
    private static final DpadProductManager keU;
    private static int keV;

    static {
        DpadProductManager.keU = new DpadProductManager();
        DpadProductManager.keV = 1;
    }

    private DpadProductManager() {
        this.keT = DpadProductType.None;
        this.init();
    }

    public boolean aDt() {
        return this.keT == DpadProductType.RM500 || this.keT == DpadProductType.PM430;
    }

    public boolean bGo() {
    }

    public DpadProductType doW() {
    }

    public boolean doX() {
    }

    public boolean doY() {
    }

    public boolean doZ() {
    }

    public boolean dpa() {
    }

    public boolean dpb() {
    }

    public boolean dpc() {
    }

    public boolean dpd() {
        return (this.bGo()) || (this.aDt());
    }

    public boolean dpe() {
    }

    public int dpf() {
    }

    public static DpadProductManager getInstance() {
        return DpadProductManager.keU;
    }

    private void init() {
        this.keT = DpadProductType.find(Build.PRODUCT);
        DJILog.i("DpadProductManager", "init(), productType = " + this.keT, new Object[0]);
    }

    public boolean isPM430() {
    }

    public static boolean isPomato(DpadProductType dpadProductType0) {
        return dpadProductType0 == null ? false : dpadProductType0 == DpadProductType.Pomato || dpadProductType0 == DpadProductType.PomatoSdr || dpadProductType0 == DpadProductType.PomatoRTK;
    }

    public boolean useUsbdec() {
    }
}

