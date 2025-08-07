package dji.internal.mission.fsm;

import dji.common.mission.MissionState;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class FiniteStateMachine implements FiniteStateMachineException {
    private MissionState jBU;
    private Set jEV;
    private Set jEW;
    private List jEX;
    private Map jEY;
    private boolean jEZ;

    public FiniteStateMachine() {
        this.jEY = new ConcurrentHashMap();
        this.jEV = Collections.newSetFromMap(new ConcurrentHashMap());
        this.jEW = Collections.newSetFromMap(new ConcurrentHashMap());
        this.jEX = new CopyOnWriteArrayList();
        this.jEZ = false;
    }

    public FiniteStateMachine Wwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
        boolean z;
        synchronized(this) {
            z = false;
            if(this.jBU != null) {
                if(this.jEW.contains(missionState0)) {
                    return true;
                }
                goto label_6;
            }
            return z;
        }
        return true;
        try {
        label_6:
            if(this.jEY.containsKey(this.jBU)) {
                z = ((List)this.jEY.get(this.jBU)).contains(missionState0);
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return z;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
    }

    public FiniteStateMachine Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState[] arr_missionState) {
    }

    public FiniteStateMachine Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState[] arr_missionState) {
        if(arr_missionState.length > 0) {
            this.jEX.addAll(Arrays.asList(arr_missionState));
            this.jEV.addAll(Arrays.asList(arr_missionState));
        }
        return this;
    }

    public FiniteStateMachine Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState[] arr_missionState) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, boolean z) {
    }

    public MissionState ddN() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.jBU;
    }

    public FiniteStateMachine ddO() {
    }

    public void qg(boolean z) {
    }
}

