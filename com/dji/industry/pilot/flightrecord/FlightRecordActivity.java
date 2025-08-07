package com.dji.industry.pilot.flightrecord;

import android.content.Context;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnShowListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.mock.UserLevelModel;
import com.dji.industry.pilot.data.model.AircraftRecord;
import com.dji.industry.pilot.data.model.FlightOverviewModel;
import com.dji.industry.pilot.gdpr.PrivacyDataType;
import com.dji.industry.pilot.utils.DJIProductConfigManager;
import com.hwangjr.rxbus.RxBus;
import com.mikepenz.iconics.IconicsColor;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial.Icon;
import com.mikepenz.iconics.view.IconicsImageView;
import dji.fr.parse.logic.FlightRecordInfoModel;
import dji.midware.data.config.P3.ProductType;
import java.util.List;

public class FlightRecordActivity extends AppActivity implements View {
    private int aEC;
    Presenter ezc;
    private String ezd;
    private SimpleDialog eze;
    private FlightRecordSyncDialog ezf;
    private FlightRecordOverviewFragment ezg;
    private FlightRecordDataFragment ezh;
    LinearLayout mFlightRecordLeftLy;
    TextView mGrowthOfValueTv;
    IconicsImageView mSyncSettingsIv;
    IconicsImageView mUserAvatarIv;
    ProgressBar mUserLevelBar;
    TextView mUserLevelTv;
    TextView mUsernameTv;

    private void Ccccc(List list0) {
        if(list0 != null && !list0.isEmpty()) {
            this.ezg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AircraftRecord)list0.get(0)).cLv);
            return;
        }
        this.ezg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$View
    public void Cccccc(List list0) {
        this.ezh.Cccc(list0);
        this.Ccccc(list0);
    }

    public static Intent QQOOOO(Context context0) {
    }

    private static void Wwwwwwwwww(DialogInterface dialogInterface0) {
    }

    static FlightRecordSyncDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0) {
        return flightRecordActivity0.ezf;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewModel flightOverviewModel0) {
        if(flightOverviewModel0 == null) {
            IconicsDrawable iconicsDrawable0 = this.mUserAvatarIv.getIcon() == null ? new IconicsDrawable(this) : this.mUserAvatarIv.getIcon();
            this.mUserAvatarIv.setPadding(20, 20, 20, 20);
            this.mUserAvatarIv.setIcon(iconicsDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon.cmd_account_circle).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.CN(0xFF000000)));
            return;
        }
        this.mUserAvatarIv.setPadding(0, 0, 0, 0);
        if(AircraftRecord.Wwwwwwwwwwwwwwwww(flightOverviewModel0.getBoardNum(), false)) {
            this.mUserAvatarIv.setImageResource(0x7F08066B);  // drawable:my_flight_repaired
            return;
        }
        ProductType productType0 = ProductType.find(flightOverviewModel0.mDroneType);
        this.mUserAvatarIv.setImageResource(DJIProductConfigManager.getInstance().Wwwwwwwwwwwwww(productType0));
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0, int v) {
    }

    static SimpleDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0, SimpleDialog simpleDialog0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleDialog simpleDialog0, android.view.View view0) {
        simpleDialog0.dismiss();
        if(view0.getId() == 0x7F0A0407 && !this.ezc.aPF()) {  // id:flight_record_clear_except_favorite
            this.ezc.aPD();
            return;
        }
        if(view0.getId() == 0x7F0A0405) {  // id:flight_record_clear_all
            this.ezc.aPE();
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordActivity flightRecordActivity0, List list0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyDataType privacyDataType0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserLevelModel userLevelModel0) {
    }

    private void aPu() {
    }

    private void aPv() {

        class com.dji.industry.pilot.flightrecord.FlightRecordActivity.2 implements OnClickListener {
            final FlightRecordActivity ezi;

            com.dji.industry.pilot.flightrecord.FlightRecordActivity.2(FlightRecordActivity flightRecordActivity0) {
            }

            @Override  // com.dji.industry.pilot.flightrecord.FlightRecordSyncDialog$OnClickListener
            public void aPy() {
            }

            @Override  // com.dji.industry.pilot.flightrecord.FlightRecordSyncDialog$OnClickListener
            public void aPz() {
                this.ezi.aPw();
                FlightRecordActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ezi).dismiss();
            }

            @Override  // com.dji.industry.pilot.flightrecord.FlightRecordSyncDialog$OnClickListener
            public void onClickCancel() {
            }

            @Override  // com.dji.industry.pilot.flightrecord.FlightRecordSyncDialog$OnClickListener
            public void onTabChanged(int v, int v1) {
            }
        }

    }

    private void aPw() {
    }

    private void aPx() {

        class com.dji.industry.pilot.flightrecord.FlightRecordActivity.3 implements DialogInterface.OnShowListener {
            final FlightRecordActivity ezi;

            com.dji.industry.pilot.flightrecord.FlightRecordActivity.3(FlightRecordActivity flightRecordActivity0) {
            }

            @Override  // android.content.DialogInterface$OnShowListener
            public void onShow(DialogInterface dialogInterface0) {
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordActivity.4 implements DialogInterface.OnDismissListener {
            final FlightRecordActivity ezi;

            com.dji.industry.pilot.flightrecord.FlightRecordActivity.4(FlightRecordActivity flightRecordActivity0) {
            }

            @Override  // android.content.DialogInterface$OnDismissListener
            public void onDismiss(DialogInterface dialogInterface0) {
                this.ezi.ezc.aPH();
                FlightRecordActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ezi, null);
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordActivity.5 implements SingleButtonCallback {
            final FlightRecordActivity ezi;

            com.dji.industry.pilot.flightrecord.FlightRecordActivity.5(FlightRecordActivity flightRecordActivity0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$View
    public void i(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isFullscreenTheme() {
    }

    private boolean isNetworkAvailable() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$View
    public void iw(String s) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$View
    public void j(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$View
    public void k(int v, int v1) {
    }

    public static void lambda$SXooGHnxVJmk2zGw9_-mOfTXhVw(FlightRecordActivity flightRecordActivity0, PrivacyDataType privacyDataType0) {
    }

    public static void lambda$lN5F4VRrZALAexD8gWpmQ7hfK2E(FlightRecordActivity flightRecordActivity0, SimpleDialog simpleDialog0, android.view.View view0) {
    }

    public static void lambda$ll58Y6gDkJETyohDh3uznQgc0y0(DialogInterface dialogInterface0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.flightrecord.FlightRecordActivity.1 implements OnAircraftRecordChangedListener {
            final FlightRecordActivity ezi;

            com.dji.industry.pilot.flightrecord.FlightRecordActivity.1() {
                FlightRecordActivity.this = flightRecordActivity0;
                super();
            }

            @Override  // com.dji.industry.pilot.flightrecord.FlightRecordDataFragment$OnAircraftRecordChangedListener
            public void onChanged() {
            }

            @Override  // com.dji.industry.pilot.flightrecord.FlightRecordDataFragment$OnAircraftRecordChangedListener
            public void pJ(int v) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
        try {
            RxBus.aWN().unregister(this);
            this.ezc.onStop();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        super.onDestroy();
    }

    public void onFlightInfoLocationUpdate(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    public void onViewClicked(android.view.View view0) {
    }
}

