package com.dji.industry.pilot.upgrade.database;

import android.content.Context;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dji.data.upgrade.basic.DataUpgradeModuleInterface.TypeDataUpgrade;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener.DataFailReason;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import java.util.List;
import javax.inject.Inject;

public class DataUpgradePresenter implements Presenter {
    private static final String TAG;
    private DJIDataUpgradeListener eFX;
    private View gtO;
    private boolean guE;
    private boolean guF;
    private boolean guG;
    private DatabaseUpgradeManager guH;
    private Context mContext;

    @Inject
    public DataUpgradePresenter(View dataUpgradeContract$View0, Context context0, DatabaseUpgradeManager databaseUpgradeManager0) {
        this.guG = false;
        this.mContext = context0;
        this.gtO = dataUpgradeContract$View0;
        this.guH = databaseUpgradeManager0;
    }

    private void IN() {

        class com.dji.industry.pilot.upgrade.database.DataUpgradePresenter.1 implements DJIDataUpgradeListener {
            final DataUpgradePresenter guI;

            com.dji.industry.pilot.upgrade.database.DataUpgradePresenter.1(DataUpgradePresenter dataUpgradePresenter0) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason dJIDataUpgradeListener$DataFailReason0) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSv() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSw() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSx() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void gS(boolean z) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onStart() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onSuccess() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qd(int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qe(int v) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public void Wwwwww(boolean z, boolean z1) {
        this.guE = z;
        this.guF = z1;
        this.guG = true;
        if(z) {
            this.guH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade.APP_CIRCLE_OLD);
            return;
        }
        if(z1) {
            this.guH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade.APP_POLYGON_LOCAL);
            return;
        }
        this.guH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypeDataUpgrade.REMOTE);
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradePresenter dataUpgradePresenter0) {
    }

    static DatabaseUpgradeManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradePresenter dataUpgradePresenter0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradePresenter dataUpgradePresenter0) {
        return dataUpgradePresenter0.guF;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradePresenter dataUpgradePresenter0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradePresenter dataUpgradePresenter0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public void bHh() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public boolean isRemoteOK() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public boolean isUpgrading() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.IN();
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

