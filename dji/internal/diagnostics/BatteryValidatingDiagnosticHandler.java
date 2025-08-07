package dji.internal.diagnostics;

import dji.internal.util.Util;
import dji.sdk.base.DJIDiagnostics.DJIDiagnosticsType;
import dji.sdk.base.DJIDiagnostics;
import dji.sdk.battery.BatteryCheckHelper.BanSN;
import dji.sdk.battery.BatteryCheckHelper.DJIBatteryCheckListener;
import dji.sdk.battery.BatteryCheckHelper;
import java.util.ArrayList;
import java.util.List;

public class BatteryValidatingDiagnosticHandler extends DiagnosticsBaseHandler implements DJIBatteryCheckListener {
    private boolean jtO;
    private boolean jtP;

    public BatteryValidatingDiagnosticHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
        super(diagnosticsHandlerUpdateObserver0);
        this.jtO = true;
        this.jtP = true;
    }

    @Override  // dji.sdk.battery.BatteryCheckHelper$DJIBatteryCheckListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BanSN batteryCheckHelper$BanSN0) {
        this.cZk();
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public List cZh() {
        if(Util.getResouce() == null) {
            return null;
        }
        List list0 = new ArrayList();
        if(!this.jtO) {
            String s = Util.getString("dji_check_battery_illegal_reason");
            String s1 = Util.getString("dji_check_battery_illegal_solution");
            ((ArrayList)list0).add(new DJIDiagnostics(DJIDiagnosticsType.BATTERY, DJIDiagnosticsError.BATTERY_ILLEGAL.value(), s, s1));
        }
        return list0;
    }

    private void cZk() {
        this.jtO = BatteryCheckHelper.getInstance().dNe();
        if(this.jtO != this.jtP) {
            this.cZm();
        }
        this.jtP = this.jtO;
    }

    @Override  // dji.sdk.battery.BatteryCheckHelper$DJIBatteryCheckListener
    public void cZl() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onCreate() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onDestroy() {
    }
}

