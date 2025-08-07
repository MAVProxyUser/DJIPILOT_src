package com.autonavi.base.ae.gmap;

public abstract class AbstractMapMessage {
    public static final int GESTURE_STATE_BEGIN;
    public static final int GESTURE_STATE_CHANGE;
    public static final int GESTURE_STATE_END;
    public static final int MSGTYPE_NAVIOVERLAY_STATE;

    public abstract int getType();
}

