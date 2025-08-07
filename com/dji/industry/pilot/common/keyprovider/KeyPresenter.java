package com.dji.industry.pilot.common.keyprovider;

import com.dji.industry.pilot.common.keyprovider.internal.Action;
import com.dji.industry.pilot.common.keyprovider.internal.Fetch;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;

public interface KeyPresenter {
    @Fetch
    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey arg1, Class arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey arg1, Object arg2);

    @Action("")
    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey arg1, Object[] arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey arg1);

    Object getValue(DJIKey arg1);

    void onStart();

    void onStop();
}

