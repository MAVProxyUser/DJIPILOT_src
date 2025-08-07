package com.dji.industry.pilot.data.repository;

import io.reactivex.Observable;

public interface UpgradeSelfRepository {
    Observable UX();

    Observable UY();

    void UZ();
}

