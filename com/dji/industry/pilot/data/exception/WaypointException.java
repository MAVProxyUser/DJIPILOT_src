package com.dji.industry.pilot.data.exception;

import dji.common.error.DJIError;

public class WaypointException extends RuntimeException {
    private final WaypointError mWaypointError;

    public WaypointException(WaypointError errorCode$WaypointError0) {
    }

    public WaypointException(WaypointError errorCode$WaypointError0, Object[] arr_object) {
    }

    public WaypointException(DJIError dJIError0) {
    }

    public WaypointError getWaypointMissionError() {
        return this.mWaypointError;
    }

    public static WaypointException getWaypointMissionExecutionError(DJIError dJIError0) {
        return null;
    }

    public static WaypointException getWaypointMissionParameterError(DJIError dJIError0) {
    }

    public static WaypointException getWaypointMissionParameterError(DJIError dJIError0, Object[] arr_object) {
    }
}

