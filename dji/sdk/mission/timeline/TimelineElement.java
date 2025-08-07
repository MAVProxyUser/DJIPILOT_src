package dji.sdk.mission.timeline;

import dji.common.error.DJIError;
import dji.sdk.mission.Triggerable;
import java.util.List;

public abstract class TimelineElement implements Triggerable {
    protected static final String TAG;
    private List triggers;

    public abstract DJIError checkValidity();

    public void didRun() {
    }

    public abstract void finishRun(DJIError arg1);

    @Override  // dji.sdk.mission.Triggerable
    public List getTriggers() {
        return this.triggers;
    }

    public abstract boolean isPausable();

    public void pause() {
    }

    public void resume() {
    }

    public abstract void run();

    @Override  // dji.sdk.mission.Triggerable
    public void setTriggers(List list0) {
    }

    public abstract void stop();

    public void willRun() {
    }
}

