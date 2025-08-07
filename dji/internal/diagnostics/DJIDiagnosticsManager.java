package dji.internal.diagnostics;

import dji.sdk.base.DJIDiagnostics.DiagnosticsInformationCallback;
import java.util.ArrayList;
import java.util.List;

public class DJIDiagnosticsManager {
    private static String TAG;
    private static DJIDiagnosticsManager juq;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DiagnosticsInformationCallback dJIDiagnostics$DiagnosticsInformationCallback0) {

        class dji.internal.diagnostics.DJIDiagnosticsManager.1 implements Runnable {
            final DiagnosticsInformationCallback jur;
            final ArrayList jus;
            final DJIDiagnosticsManager jut;

            dji.internal.diagnostics.DJIDiagnosticsManager.1(DJIDiagnosticsManager dJIDiagnosticsManager0, DiagnosticsInformationCallback dJIDiagnostics$DiagnosticsInformationCallback0, ArrayList arrayList0) {
            }

            @Override
            public void run() {
                this.jur.onUpdate(this.jus);
            }
        }

    }

    public static DJIDiagnosticsManager getInstance() {
    }
}

