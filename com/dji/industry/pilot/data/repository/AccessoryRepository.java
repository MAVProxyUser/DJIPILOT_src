package com.dji.industry.pilot.data.repository;

import com.dji.industry.pilot.data.repository.object.Speaker;
import io.reactivex.Observable;

public interface AccessoryRepository {
    Speaker abt();

    Observable abu();

    Observable abv();

    Observable abw();

    Observable abx();

    boolean aby();
}

