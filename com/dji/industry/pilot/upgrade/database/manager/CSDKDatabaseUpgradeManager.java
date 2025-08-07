package com.dji.industry.pilot.upgrade.database.manager;

import android.util.SparseArray;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.common.error.DJIError;
import dji.data.upgrade.basic.DataUpgradeModuleInterface.TypeDataUpgrade;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener.DataFailReason;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.keysdk.ProductKey;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.upgrade.component.database.DatabaseUpgradeComponent;
import dji.upgrade.component.database.UpgradeDatabaseListener;
import dji.upgrade.component.database.model.DatabaseDownloadProgress;
import dji.upgrade.component.database.model.DatabaseType;
import dji.upgrade.component.database.model.DatabaseUpgradeCheckState;
import dji.upgrade.component.database.model.DatabaseUpgradeCheckStateModel;
import dji.upgrade.component.database.model.DatabaseUpgradeProgress;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class CSDKDatabaseUpgradeManager implements DatabaseUpgradeManager {
    private static final String TAG;
    private final Object cQK;
    private FirmwareUpgradeRepository dfZ;
    private FlyZoneRepository dtk;
    private KeyManagerDataRepository eiX;
    private static int guL;
    private static int guM;
    private static int guN;
    private static int guO;
    private static int guP;
    private static int guQ;
    private static int guR;
    private static int guS;
    private String guT;
    private static final String guU;
    private DatabaseUpgradeComponent guV;
    private List guW;
    private boolean guX;
    private boolean guY;
    private float guZ;
    private float gva;
    private boolean gvb;
    private boolean gvc;
    private String gvd;
    private DatabaseUpgradeCheckStateModel gve;
    private SparseArray gvf;
    private UpgradeDatabaseListener gvg;
    private CompositeDisposable mCompositeDisposable;
    private boolean mStarted;

    static {
    }

    public CSDKDatabaseUpgradeManager(FirmwareUpgradeRepository firmwareUpgradeRepository0, FlyZoneRepository flyZoneRepository0, KeyManagerDataRepository keyManagerDataRepository0) {
        this.guT = "";
        this.mCompositeDisposable = new CompositeDisposable();
        this.guW = new ArrayList();
        this.cQK = new Object();
        this.mStarted = false;
        this.guX = false;
        this.guY = false;
        this.guZ = 0.0f;
        this.gva = 0.0f;
        this.gvb = false;
        this.gvc = false;
        this.gvd = "";
        this.gvf = new SparseArray();
        this.gvg = new UpgradeDatabaseListener() {
            final CSDKDatabaseUpgradeManager gvh;

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeCheckStateModel databaseUpgradeCheckStateModel0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseDownloadProgress databaseDownloadProgress0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeProgress databaseUpgradeProgress0) {
                switch(com.dji.industry.pilot.upgrade.database.manager.CSDKDatabaseUpgradeManager.2.gvi[databaseUpgradeProgress0.eek().ordinal()]) {
                    case 1: {
                        if(databaseUpgradeProgress0.eef() != DatabaseType.REMOTE) {
                            return;
                        }
                        int v = (int)(databaseUpgradeProgress0.getProgress() * 100.0f);
                        CSDKDatabaseUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvh, v);
                        return;
                    }
                    case 3: {
                        CSDKDatabaseUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvh, DataFailReason.Upload);
                        return;
                    }
                    case 4: {
                        if(databaseUpgradeProgress0.eef() == DatabaseType.REMOTE) {
                            CSDKDatabaseUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvh, false);
                        }
                        else if(databaseUpgradeProgress0.eef() == DatabaseType.APP) {
                            CSDKDatabaseUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvh, false);
                        }
                        if(!CSDKDatabaseUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvh) && !CSDKDatabaseUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvh)) {
                            CSDKDatabaseUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvh);
                            return;
                        }
                        return;
                    }
                    case 5: {
                        CSDKDatabaseUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvh, DataFailReason.UploadOverErr);
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }

            @Override  // dji.upgrade.component.database.UpgradeDatabaseListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeCheckStateModel databaseUpgradeCheckStateModel0) {
            }

            @Override  // dji.upgrade.component.database.UpgradeDatabaseListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseDownloadProgress databaseDownloadProgress0) {
                UpgradeLog.Uuuuuuuu(CSDKDatabaseUpgradeManager.TAG, "onDownloadProgressUpdated type=" + databaseDownloadProgress0.eef() + " state=" + databaseDownloadProgress0.eee());
                AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.CSDKDatabaseUpgradeManager.1.pGZ8JSr3X8DT169OYeB1TLYk2AA(this, databaseDownloadProgress0));
            }

            @Override  // dji.upgrade.component.database.UpgradeDatabaseListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeProgress databaseUpgradeProgress0) {
            }

            public static void lambda$JyhPGJXwhiDG2zZM35B-mJbwrkY(com.dji.industry.pilot.upgrade.database.manager.CSDKDatabaseUpgradeManager.1 cSDKDatabaseUpgradeManager$10, DatabaseUpgradeProgress databaseUpgradeProgress0) {
            }

            public static void lambda$pGZ8JSr3X8DT169OYeB1TLYk2AA(com.dji.industry.pilot.upgrade.database.manager.CSDKDatabaseUpgradeManager.1 cSDKDatabaseUpgradeManager$10, DatabaseDownloadProgress databaseDownloadProgress0) {
            }

            public static void lambda$p_u1hp9YZDjrkP39AHvvQwouU48(com.dji.industry.pilot.upgrade.database.manager.CSDKDatabaseUpgradeManager.1 cSDKDatabaseUpgradeManager$10, DatabaseUpgradeCheckStateModel databaseUpgradeCheckStateModel0) {
            }
        };
        this.dfZ = firmwareUpgradeRepository0;
        this.dtk = flyZoneRepository0;
        this.eiX = keyManagerDataRepository0;
        this.guV = this.dfZ.acZ();
        this.guV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gvg);
        this.gvf.put(CSDKDatabaseUpgradeManager.guM, DatabaseUpgradeCheckState.CHECKING);
        this.gvf.put(CSDKDatabaseUpgradeManager.guN, DatabaseUpgradeCheckState.APP_GREATER_THAN_AIRCRAFT);
        this.gvf.put(CSDKDatabaseUpgradeManager.guO, DatabaseUpgradeCheckState.APP_LESS_THAN_AIRCRAFT);
        this.gvf.put(CSDKDatabaseUpgradeManager.guP, DatabaseUpgradeCheckState.APP_EQUAL_TO_AIRCRAFT);
        this.gvf.put(CSDKDatabaseUpgradeManager.guQ, DatabaseUpgradeCheckState.NEED_FORCE_UPDATE);
        this.gvf.put(CSDKDatabaseUpgradeManager.guR, DatabaseUpgradeCheckState.NEED_UPDATE);
        this.gvf.put(CSDKDatabaseUpgradeManager.guS, DatabaseUpgradeCheckState.UP_TO_DATE);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dtk.afB().subscribe(new -..Lambda.CSDKDatabaseUpgradeManager.pckEBbyU9gaBBq1gpOjxycgsbek(this)));
        this.guT = DjiSharedPreferencesManager.Wwwwwww(Pandora.getContext(), "key_last_flyc_sn_for_data_ug", "");
        ProductKey productKey0 = ProductKey.create("FirmwarePackageVersion");
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eiX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(productKey0).observeOn(AndroidSchedulers.eiu()).map(-..Lambda.CSDKDatabaseUpgradeManager.jGnZ6mHcYv80IZ_wHe7OINHFnUI.INSTANCE).subscribe(new -..Lambda.CSDKDatabaseUpgradeManager.K6OVp8jzvvnOe63uSjRcmaxCJhk(this)));
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public boolean Gi() {
    }

    private void Kkkkkkkkkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(DJIError dJIError0) {
        AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.CSDKDatabaseUpgradeManager.YJ4f6lU_LupkXF0RbUdkDMrcZIg(this, dJIError0));
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void Www(DJIError dJIError0) {
    }

    private void Wwww(DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason dJIDataUpgradeListener$DataFailReason0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, boolean z) {
        cSDKDatabaseUpgradeManager0.gvb = z;
        return z;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, boolean z) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, float f) {
        cSDKDatabaseUpgradeManager0.gva = f;
        return f;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0) {
        return cSDKDatabaseUpgradeManager0.guY;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade dataUpgradeModuleInterface$TypeDataUpgrade0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, float f) {
    }

    private DatabaseUpgradeCheckState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeCheckStateModel databaseUpgradeCheckStateModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, TypeDataUpgrade dataUpgradeModuleInterface$TypeDataUpgrade0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DataFailReason dJIDataUpgradeListener$DataFailReason0) {
        cSDKDatabaseUpgradeManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIDataUpgradeListener$DataFailReason0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DatabaseUpgradeCheckStateModel databaseUpgradeCheckStateModel0, boolean z, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade dataUpgradeModuleInterface$TypeDataUpgrade0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeCheckState databaseUpgradeCheckState0, BitSet bitSet0) {
        switch(com.dji.industry.pilot.upgrade.database.manager.CSDKDatabaseUpgradeManager.2.gvk[databaseUpgradeCheckState0.ordinal()]) {
            case 1: {
                bitSet0.set(CSDKDatabaseUpgradeManager.guQ);
                return;
            }
            case 2: {
                bitSet0.set(CSDKDatabaseUpgradeManager.guR);
                return;
            }
            case 3: {
                bitSet0.set(CSDKDatabaseUpgradeManager.guM);
                return;
            }
            case 4: {
                bitSet0.set(CSDKDatabaseUpgradeManager.guS);
                return;
            }
            case 5: {
                bitSet0.set(CSDKDatabaseUpgradeManager.guN);
                return;
            }
            case 6: {
                bitSet0.set(CSDKDatabaseUpgradeManager.guO);
                return;
            }
            case 7: {
                bitSet0.set(CSDKDatabaseUpgradeManager.guP);
                return;
            }
            default: {
                return;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeCheckStateModel databaseUpgradeCheckStateModel0, boolean z, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, boolean z) {
        cSDKDatabaseUpgradeManager0.guX = z;
        return z;
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void bDa() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void bHK() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void bHL() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public boolean bHM() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public String bHN() {
        return this.guT;
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public String bHO() {
    }

    private void bHP() {
    }

    private void bHQ() {
    }

    private void bHR() {
    }

    private void bHS() {
    }

    private void bHT() {
    }

    private void bHU() {
        this.guV.Wwwwwwwwwwww(null);
    }

    private static String cs(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public boolean isStarted() {
        return this.mStarted;
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void kK(boolean z) {
    }

    private void kL(boolean z) {
    }

    public static void lambda$9314hMcsK2IEpgUG84CXJEwSCE8(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DJIError dJIError0) {
    }

    public static void lambda$9tJn_FFqHXJlPAPRUeO0vhQk-U0(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DJIError dJIError0) {
    }

    public static void lambda$ICR-R4X4Lb5UU6S0iJGUpSE9DB4(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DJIError dJIError0) {
    }

    public static void lambda$K6OVp8jzvvnOe63uSjRcmaxCJhk(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, String s) {
    }

    public static void lambda$MLPqeopW_YVNKLJ0NRhCOW9wktE(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DJIError dJIError0) {
    }

    public static void lambda$TiYr880Cp-yCybaqvFciIx4O2GM(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DJIError dJIError0) {
    }

    public static void lambda$YJ4f6lU_LupkXF0RbUdkDMrcZIg(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DJIError dJIError0) {
    }

    public static void lambda$b7qEzk8SP0nUTE3gUWDyU-O4W1E(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DJIError dJIError0) {
    }

    public static void lambda$fZPd2SngMhqEpZt1H2gCfsvpo74(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DJIError dJIError0) {
    }

    public static String lambda$jGnZ6mHcYv80IZ_wHe7OINHFnUI(Object object0) {
    }

    public static void lambda$pckEBbyU9gaBBq1gpOjxycgsbek(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, String s) {
        cSDKDatabaseUpgradeManager0.lh(s);
    }

    public static void lambda$riGTC5rooNGNJGwjZKEYb4OuDgQ(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0) {
    }

    public static void lambda$zhstnVyz5qPuzEckaXU8qN1Ekfw(CSDKDatabaseUpgradeManager cSDKDatabaseUpgradeManager0, DJIError dJIError0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager
    public void lf(String s) {
    }

    private void lg(String s) throws Exception {
    }

    private void lh(String s) throws Exception {
    }

    private void wm(int v) {
    }

    private void wn(int v) {
        Object object0 = this.cQK;
        synchronized(object0) {
            if(ProductTypeUtils.bOO()) {
                for(Object object1: this.guW) {
                    ((DJIDataUpgradeListener)object1).qe(v);
                }
            }
            return;
        }
    }

    class com.dji.industry.pilot.upgrade.database.manager.CSDKDatabaseUpgradeManager.2 {
        static final int[] gvi;
        static final int[] gvj;
        static final int[] gvk;

        static {
        }
    }

}

