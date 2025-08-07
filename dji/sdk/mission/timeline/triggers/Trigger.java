package dji.sdk.mission.timeline.triggers;

import dji.common.error.DJIError;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class Trigger {
    public interface Action {
        void onCall();
    }

    public interface Listener {
        void onEvent(Trigger arg1, TriggerEvent arg2, DJIError arg3);
    }

    protected Action action;
    private boolean isActive;
    protected CopyOnWriteArrayList listeners;

    public void addListener(Listener trigger$Listener0) {
    }

    public boolean isActive() {
    }

    public void notifyListenersOfEvent(TriggerEvent triggerEvent0, DJIError dJIError0) {
    }

    public void removeAllListeners() {
    }

    public void removeListener(Listener trigger$Listener0) {
    }

    public void setAction(Action trigger$Action0) {
    }

    public void start() {
    }

    public void stop() {
    }

    protected void triggerAction() {
    }
}

