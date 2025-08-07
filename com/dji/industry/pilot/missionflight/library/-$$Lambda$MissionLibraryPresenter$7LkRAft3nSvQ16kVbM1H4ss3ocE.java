package com.dji.industry.pilot.missionflight.library;

import androidx.collection.ArrayMap;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import io.reactivex.functions.Function;

public final class -..Lambda.MissionLibraryPresenter.7LkRAft3nSvQ16kVbM1H4ss3ocE implements Function {
    private final ArrayMap f$0;
    private final MissionType f$1;
    private final String f$2;

    public -..Lambda.MissionLibraryPresenter.7LkRAft3nSvQ16kVbM1H4ss3ocE(ArrayMap arrayMap0, MissionType missionType0, String s) {
        this.f$0 = arrayMap0;
        this.f$1 = missionType0;
        this.f$2 = s;
    }

    @Override  // io.reactivex.functions.Function
    public final Object apply(Object object0) {
        return MissionLibraryPresenter.lambda$7LkRAft3nSvQ16kVbM1H4ss3ocE(this.f$0, this.f$1, this.f$2, ((ArrayMap)object0));
    }
}

