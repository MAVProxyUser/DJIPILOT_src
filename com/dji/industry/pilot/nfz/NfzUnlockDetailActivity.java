package com.dji.industry.pilot.nfz;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate.OnMapReadyListener;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegateFactory;
import com.dji.industry.pilot.nfz.models.DetailModel;
import io.reactivex.disposables.CompositeDisposable;

public class NfzUnlockDetailActivity extends AppActivity implements View {
    private CompositeDisposable cCd;
    private int dAq;
    private int dAr;
    private MapDelegate dFN;
    Presenter fZF;
    private static final String gac;
    private DetailModel gad;
    private int gae;
    private Location2D gaf;
    ImageButton mMapCenterBtn;
    FrameLayout mMapContainer;
    RecyclerView mRecyclerView;
    TextView mTitleView;
    Toolbar mToolbar;

    public NfzUnlockDetailActivity() {
        this.cCd = new CompositeDisposable();
    }

    private void Q(android.view.View view0) {
    }

    private void Vm() {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
        return nfzUnlockDetailActivity0.gae;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
        return nfzUnlockDetailActivity0.dAq;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
    }

    static DetailModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
        return nfzUnlockDetailActivity0.gad;
    }

    static MapDelegate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
    }

    static Location2D Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DetailModel detailModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DetailModel detailModel0) {
    }

    private void bxj() {
        double f = this.gad.getCenter().getLongitude();
        this.gaf = new Location2D(this.gad.getCenter().getLatitude(), f);
        this.dFN = MapDelegateFactory.azD();
        this.dFN.Wwwwwwwww(this.mMapContainer);
        this.dFN.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnMapReadyListener() {
            final NfzUnlockDetailActivity gag;

            @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate$OnMapReadyListener
            public void axM() {
            }
        });
        this.dFN.Wwwwwwwwwww(null);
        this.mMapContainer.bringChildToFront(this.mMapCenterBtn);
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$R4H3DTyCqxECB5gmYTUj5tRjluc(NfzUnlockDetailActivity nfzUnlockDetailActivity0, android.view.View view0) {
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onResume() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStop() {
    }
}

