package com.dji.industry.pilot.flightbase.flightinfo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import java.util.Objects;

public class AircraftInfoActivity extends FragmentActivity implements KeyView {
    @interface FragmentType {
        public static final int AIRCRAFT_INFO;
        public static final int MAINTENANCE_RULE;

    }

    public static final String dxG;
    private Fragment dxH;
    private Fragment dxI;
    private Toolbar mToolbar;
    private TextView mToolbarTitle;

    static {
    }

    private void Q(View view0) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Vm() {
    }

    public static void lambda$0Wv4PZJZcisjlS8MMU-Zx1piq4w(AircraftInfoActivity aircraftInfoActivity0, View view0) {
        aircraftInfoActivity0.Q(view0);
    }

    public void nd(int v) {
    }

    public void ne(int v) {
        this.nd(v);
        FragmentManager fragmentManager0 = this.getSupportFragmentManager();
        FragmentTransaction fragmentTransaction0 = fragmentManager0.jY();
        Fragment fragment0 = this.nf(v);
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A0125, fragment0, "com.dji.industry.pilot.flightbase.flightinfo.AircraftInfoActivity$FragmentType" + v);  // id:aircraft_fragment_content
        int v1 = fragmentManager0.getBackStackEntryCount() - 1;
        if(v1 >= 0) {
            fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Fragment)Objects.requireNonNull(fragmentManager0.Illllllllllllllllllllllllllll(fragmentManager0.U(v1).getName()))));
        }
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragment0).Kkk("com.dji.industry.pilot.flightbase.flightinfo.AircraftInfoActivity$FragmentType" + v).commitAllowingStateLoss();
    }

    private Fragment nf(int v) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onBackPressed() {
        if(this.getSupportFragmentManager().getBackStackEntryCount() > 1) {
            this.getSupportFragmentManager().popBackStack();
            return;
        }
        this.finish();
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onStart() {
    }

    public static void route(Context context0, String s) {
        Intent intent0 = new Intent(context0, AircraftInfoActivity.class);
        intent0.putExtra(AircraftInfoActivity.dxG, 1);
        context0.startActivity(intent0);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

