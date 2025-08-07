package dji.fr.adapter;

import android.content.Context;
import dji.fr.logic.FRBaseAdapter;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.midware.data.model.P3.DataGimbalGetPushType;

public class FRGimbalAdapter extends FRBaseAdapter {
    public FRGimbalAdapter(Context context0) {
        super(context0);
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSR() {
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSS() {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushType dataGimbalGetPushType0) {
    }
}

