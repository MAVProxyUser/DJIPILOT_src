package dji.sdk.mission.timeline.actions;

import dji.common.error.DJIError;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.timeline.TimelineElement;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class MissionAction extends TimelineElement {
    private static final int RETRY_TIMES;
    public AtomicBoolean canSendCommand;
    private AtomicBoolean isRunning;
    private int retryTime;

    public void destroy() {
        this.stopListen();
    }

    @Override  // dji.sdk.mission.timeline.TimelineElement
    public void finishRun(DJIError dJIError0) {
    }

    protected void getCacheKeyValue() {
    }

    public boolean isRunning() {
        return this.isRunning.get();
    }

    protected void onRetryCommand() {
    }

    public void pauseRun(DJIError dJIError0) {
    }

    protected void resetStateBeforeResumeRun() {
    }

    protected void resetStateBeforeStartRun() {
        this.retryTime = 0;
        this.canSendCommand.set(true);
        this.isRunning.set(false);
    }

    public void resumeRun(DJIError dJIError0) {
    }

    public void retryCommand(DJIError dJIError0) {
        int v = this.retryTime;
        this.retryTime = v + 1;
        if(v < 10) {
            TimeUnit timeUnit0 = TimeUnit.SECONDS;
            dji.sdk.mission.timeline.actions.MissionAction.1 missionAction$10 = new Action1() {
                public void call(Boolean boolean0) {
                    MissionAction.this.canSendCommand.set(true);
                    MissionAction.this.getCacheKeyValue();
                    MissionAction.this.onRetryCommand();
                }

                @Override  // dji.thirdparty.rx.functions.Action1
                public void call(Object object0) {
                }
            };
            Observable.just(Boolean.valueOf(true)).delay(1L, timeUnit0, Schedulers.computation()).subscribe(missionAction$10);
            return;
        }
        this.finishRun(dJIError0);
    }

    protected void setRunning(boolean z) {
    }

    protected abstract void startListen();

    protected void startRun() {
    }

    protected abstract void stopListen();

    public void stopRun(DJIError dJIError0) {
        if(this.isRunning.compareAndSet(true, false)) {
            this.stopListen();
            MissionControl.getInstance().onStopWithError(this, dJIError0);
        }
    }
}

