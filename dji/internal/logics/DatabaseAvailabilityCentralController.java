package dji.internal.logics;

import java.util.concurrent.atomic.AtomicBoolean;

public class DatabaseAvailabilityCentralController {
    static class LazyHolder {
        private static final DatabaseAvailabilityCentralController INSTANCE;

        static {
        }

        static DatabaseAvailabilityCentralController access$100() {
        }
    }

    private AtomicBoolean isLoadingAirmapDatabase;
    private AtomicBoolean isLoadingDjiDatabase;
    private AtomicBoolean isUpdatingUnlockedFlyZone;

    private DatabaseAvailabilityCentralController() {
        this.isLoadingDjiDatabase = new AtomicBoolean(false);
        this.isLoadingAirmapDatabase = new AtomicBoolean(false);
        this.isUpdatingUnlockedFlyZone = new AtomicBoolean(false);
    }

    DatabaseAvailabilityCentralController(dji.internal.logics.DatabaseAvailabilityCentralController.1 databaseAvailabilityCentralController$10) {
    }

    public static DatabaseAvailabilityCentralController getInstance() {
        return LazyHolder.access$100();
    }

    public boolean isReadyToRefreshAirmapDatabase() {
    }

    public boolean isReadyToRefreshDjiDatabase() {
    }

    public boolean isUpdatingUnlockedFlyZone() {
    }

    public boolean startLoadingAirmapDatabase() {
    }

    public boolean startLoadingDjiDatabase() {
    }

    public boolean startUpdatingUnlockedFlyZone() {
    }

    public void stopLoadingAirmapDatabase() {
        this.isLoadingAirmapDatabase.set(false);
    }

    public void stopLoadingDjiDatabase() {
        this.isLoadingDjiDatabase.set(false);
    }

    public void stopUpdatingUnlockedFlyZone() {
    }

    class dji.internal.logics.DatabaseAvailabilityCentralController.1 {
    }

}

