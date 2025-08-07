package com.dji.industry.pilot.data.mock;

import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.repository.MissionDataRepository;
import com.dji.industry.pilot.domain.model.RectF;
import io.reactivex.Observable;

public class MockMissionDataRepository extends MissionDataRepository {
    @Override  // com.dji.industry.pilot.data.repository.MissionDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
        ToastBox.showToast("startHotSpotTrackMission");
        this.cPC = true;
        this.afJ();
        return Observable.just(Boolean.valueOf(true));
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionDataRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionDataRepository
    public Observable Zn() {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionDataRepository
    public boolean Zo() {
    }
}

