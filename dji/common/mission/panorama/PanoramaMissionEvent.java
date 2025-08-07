package dji.common.mission.panorama;

import dji.common.error.DJIError;

public class PanoramaMissionEvent {
    private final PanoramaMissionState currentState;
    private final DJIError error;
    private final PanoramaMissionExecutionState executionState;
    private final PanoramaMissionState previousState;

    public PanoramaMissionEvent(PanoramaMissionState panoramaMissionState0, PanoramaMissionState panoramaMissionState1, PanoramaMissionExecutionState panoramaMissionExecutionState0, DJIError dJIError0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof PanoramaMissionEvent))) {
            if(this == object0) {
                return true;
            }
            PanoramaMissionState panoramaMissionState0 = this.previousState;
            if(panoramaMissionState0 == null) {
            label_9:
                if(this.previousState == null || ((PanoramaMissionEvent)object0).previousState == null) {
                    return false;
                }
            label_10:
                PanoramaMissionState panoramaMissionState2 = this.currentState;
                if(panoramaMissionState2 == null) {
                label_16:
                    if(this.currentState == null || ((PanoramaMissionEvent)object0).currentState == null) {
                        return false;
                    }
                label_17:
                    PanoramaMissionExecutionState panoramaMissionExecutionState0 = this.executionState;
                    if(panoramaMissionExecutionState0 != null) {
                        PanoramaMissionExecutionState panoramaMissionExecutionState1 = ((PanoramaMissionEvent)object0).executionState;
                        if(panoramaMissionExecutionState1 == null) {
                            goto label_23;
                        }
                        if(panoramaMissionExecutionState0.equals(panoramaMissionExecutionState1)) {
                            goto label_24;
                        }
                        return false;
                    }
                label_23:
                    if(this.executionState == null || ((PanoramaMissionEvent)object0).executionState == null) {
                        return false;
                    }
                label_24:
                    DJIError dJIError0 = this.error;
                    if(dJIError0 != null) {
                        DJIError dJIError1 = ((PanoramaMissionEvent)object0).error;
                        return dJIError1 == null ? this.error != null && ((PanoramaMissionEvent)object0).error != null : dJIError0.equals(dJIError1);
                    }
                    return this.error != null && ((PanoramaMissionEvent)object0).error != null;
                }
                else {
                    PanoramaMissionState panoramaMissionState3 = ((PanoramaMissionEvent)object0).currentState;
                    if(panoramaMissionState3 == null) {
                        goto label_16;
                    }
                    if(!panoramaMissionState2.equals(panoramaMissionState3)) {
                        return false;
                    }
                    goto label_17;
                }
            }
            else {
                PanoramaMissionState panoramaMissionState1 = ((PanoramaMissionEvent)object0).previousState;
                if(panoramaMissionState1 == null) {
                    goto label_9;
                }
                if(!panoramaMissionState0.equals(panoramaMissionState1)) {
                    return false;
                }
                goto label_10;
            }
        }
        return false;
    }

    public PanoramaMissionState getCurrentState() {
        return this.currentState;
    }

    public DJIError getError() {
    }

    public PanoramaMissionExecutionState getExecutionState() {
        return this.executionState;
    }

    public PanoramaMissionState getPreviousState() {
    }

    @Override
    public int hashCode() {
    }
}

