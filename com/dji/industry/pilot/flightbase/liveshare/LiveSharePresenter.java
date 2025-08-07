package com.dji.industry.pilot.flightbase.liveshare;

import android.content.Context;
import com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager;

public class LiveSharePresenter implements Presenter {
    private View dBF;
    private Context mContext;

    public LiveSharePresenter(Context context0, View liveShareContract$View0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.LiveShareContract$Presenter
    public void auJ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.LiveShareContract$Presenter
    public void auK() {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.LiveShareContract$Presenter
    public void auL() {
        LiveShareStreamManager.getInstance().avc();
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

