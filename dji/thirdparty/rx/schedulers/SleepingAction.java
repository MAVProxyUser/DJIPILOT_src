package dji.thirdparty.rx.schedulers;

import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.functions.Action0;

class SleepingAction implements Action0 {
    private final long execTime;
    private final Worker innerScheduler;
    private final Action0 underlying;

    public SleepingAction(Action0 action00, Worker scheduler$Worker0, long v) {
    }

    @Override  // dji.thirdparty.rx.functions.Action0
    public void call() {
    }
}

