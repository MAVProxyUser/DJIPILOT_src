package com.dji.industry.pilot.data.repository;

import io.reactivex.Observable;

public interface BatteryRepository {
    Observable acx();

    Integer acy();

    Observable ku(int arg1);

    Observable kv(int arg1);

    Observable kw(int arg1);

    Observable kx(int arg1);

    Boolean ky(int arg1);
}

