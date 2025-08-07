package com.dji.industry.pilot.missionflight.strip.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.industry.pilot.missionflight.strip.setting.model.Overview;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.mapkit.core.models.DJILatLng;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import java.util.List;

public class StripInfoPanel extends ConstraintLayout implements MissionChangeObserver {
    private boolean dtA;
    private int fIQ;
    StripSettingManager fJX;
    private final Overview fKa;
    TextView mAreasTv;
    TextView mDistanceTv;
    TextView mEstimatedTimeTv;
    TextView mPhotosTv;
    TextView mWaypointsTv;

    public StripInfoPanel(Context context0) {
    }

    public StripInfoPanel(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public StripInfoPanel(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.fKa = new Overview();
        this.initialize();
    }

    private void ED() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel stripAdvancedModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aC(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aD(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aI(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ay(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private String getAreasValue() {
    }

    private void initialize() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onClear() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        RxBus.aWN().unregister(this);
        StripSettingManager stripSettingManager0 = this.fJX;
        if(stripSettingManager0 != null) {
            stripSettingManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        super.onDetachedFromWindow();
    }

    @Subscribe(tags = {@Tag("tag_on_area_unit_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventAreaUnitChanged(Integer integer0) {
        this.fIQ = (int)integer0;
        this.ED();
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onStripMissionNameChange(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    private String tg(int v) {
    }
}

