package com.dji.industry.pilot.playback.data.repository;

import io.reactivex.Completable;
import io.reactivex.Single;

public interface AirLinkRepository {
    Completable S(float arg1);

    Completable T(float arg1);

    Single bAE();

    Single bAF();
}

