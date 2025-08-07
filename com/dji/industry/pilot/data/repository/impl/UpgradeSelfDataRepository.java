package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.CompatibilityState;
import dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.RequestDevice;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Inject;

public class UpgradeSelfDataRepository implements UpgradeSelfRepository {
    private static final String TAG;
    private final PublishSubject cSf;
    private final BehaviorSubject cSg;
    private boolean cSh;

    @Inject
    public UpgradeSelfDataRepository() {
        this.cSf = PublishSubject.ekT();
        this.cSg = BehaviorSubject.ekQ();
    }

    @Override  // com.dji.industry.pilot.data.repository.UpgradeSelfRepository
    public Observable UX() {
    }

    @Override  // com.dji.industry.pilot.data.repository.UpgradeSelfRepository
    public Observable UY() {
    }

    @Override  // com.dji.industry.pilot.data.repository.UpgradeSelfRepository
    public void UZ() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompatibilityState dJICompatibilityUpgradeManager$CompatibilityState0, RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
    }

    public BehaviorSubject aik() {
    }

    private void ail() {
    }

    public static void lambda$dOK1U6CgDqpPRLDK4U1ENHIGIfU(UpgradeSelfDataRepository upgradeSelfDataRepository0, CompatibilityState dJICompatibilityUpgradeManager$CompatibilityState0, RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
    }
}

