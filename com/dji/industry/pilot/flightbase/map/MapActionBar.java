package com.dji.industry.pilot.flightbase.map;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton.OnCheckedChangeListener;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import com.dji.industry.pilot.domain.event.AircraftLocationEvent;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate.OnCameraChangeListener;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class MapActionBar extends LinearLayout implements OnCheckedChangeListener {
    public interface OnActionClickListener {
        void onClick(View arg1);
    }

    private MapDelegate dFN;
    private OnActionClickListener dFO;
    private Location2D dFP;
    private Presenter dFQ;
    private Location2D dzG;
    CheckableImageButton mAdsbBtn;
    FrameLayout mCompassBG;
    ImageButton mCompassBtn;
    private CompositeDisposable mCompositeDisposable;
    ImageButton mEraserBtn;
    ImageButton mLocateBtn;
    CheckableImageButton mMapTypeBtn;

    public MapActionBar(Context context0) {
        this(context0, null);
    }

    public MapActionBar(Context context0, AttributeSet attributeSet0) {
    }

    public MapActionBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    static Location2D Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapActionBar mapActionBar0) {
        return mapActionBar0.dFP;
    }

    static MapDelegate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapActionBar mapActionBar0) {
    }

    private void axx() {
    }

    public CheckableImageButton getAdsbBtn() {
    }

    public OnActionClickListener getOnActionClickListener() {
    }

    public void onAircraftLocationEvent(AircraftLocationEvent aircraftLocationEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CheckableImageButton$OnCheckedChangeListener
    public void onCheckedChanged(CheckableImageButton checkableImageButton0, boolean z, boolean z1) {
    }

    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void setAircraftLocation(Location2D location2D0) {
    }

    public void setCompassVisible(boolean z) {
        this.mCompassBG.setVisibility((z ? 0 : 8));
    }

    public void setEraserVisible(boolean z) {
    }

    public void setLocateVisible(boolean z) {
    }

    public void setMap(MapDelegate mapDelegate0) {

        class com.dji.industry.pilot.flightbase.map.MapActionBar.1 implements OnCameraChangeListener {
            final MapActionBar dFR;

            com.dji.industry.pilot.flightbase.map.MapActionBar.1(MapActionBar mapActionBar0) {
            }

            @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate$OnCameraChangeListener
            public void axy() {
            }

            @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate$OnCameraChangeListener
            public void onChanged() {
                this.dFR.mCompassBtn.setRotation(-MapActionBar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dFR).azp());
            }
        }

    }

    public void setMapTypeVisible(boolean z) {
        this.mMapTypeBtn.setVisibility((z ? 0 : 8));
    }

    public void setOnActionClickListener(OnActionClickListener mapActionBar$OnActionClickListener0) {
    }

    public void setPresenter(Presenter mapPanelContrast$Presenter0) {

        class com.dji.industry.pilot.flightbase.map.MapActionBar.2 implements Consumer {
            final MapActionBar dFR;

            com.dji.industry.pilot.flightbase.map.MapActionBar.2(MapActionBar mapActionBar0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftLocationEvent aircraftLocationEvent0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AircraftLocationEvent)object0));
            }
        }


        class com.dji.industry.pilot.flightbase.map.MapActionBar.3 implements Consumer {
            final MapActionBar dFR;

            com.dji.industry.pilot.flightbase.map.MapActionBar.3() {
                MapActionBar.this = mapActionBar0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }
}

