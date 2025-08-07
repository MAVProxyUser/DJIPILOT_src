package com.dji.industry.pilot.common.event;

public class NullEvent {
    private static final NullEvent cAF;

    static {
        NullEvent.cAF = new NullEvent();
    }

    public static NullEvent UM() {
    }
}

