package dji;

import dji.pilot.flyforbid.update.state.FlyforbidUpdateStateMachine;
import dji.pilot.flyforbid.update.state.FlyfrbPolygonUpdateStateMachine;
import java.util.ArrayList;

public class FlySafeAdapter {
    static class LazyHolder {
        private static final FlySafeAdapter iRO;

        static {
        }

        static FlySafeAdapter cMY() {
            return LazyHolder.iRO;
        }
    }

    public interface Listener {
        void cMZ();
    }

    private FlyforbidUpdateStateMachine iRM;
    private FlyfrbPolygonUpdateStateMachine iRN;
    private ArrayList listeners;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Listener flySafeAdapter$Listener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Listener flySafeAdapter$Listener0) {
        this.listeners.add(flySafeAdapter$Listener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbPolygonUpdateStateMachine flyfrbPolygonUpdateStateMachine0) {
    }

    public FlyforbidUpdateStateMachine cMW() {
        return this.iRM;
    }

    public FlyfrbPolygonUpdateStateMachine cMX() {
    }

    public static FlySafeAdapter getInstance() {
    }
}

