package com.dji.industry.pilot.flightbase.flyzone.events;

public class NfzUIEvent {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NfzUIEventAction extends Enum {
        public static final enum NfzUIEventAction ACTION_DISMISS;
        public static final enum NfzUIEventAction ACTION_NEXT_VIEW;
        public static final enum NfzUIEventAction ACTION_PREV_VIEW;
        public static final enum NfzUIEventAction ACTION_RIGHT_BTN_CLICK;
        public static final enum NfzUIEventAction ACTION_SHOW_PAGE;
        public static final enum NfzUIEventAction ACTION_UPDATE_FLY_ZONES_ON_MAP;
        private static final NfzUIEventAction[] dAC;

        static {
        }

        private NfzUIEventAction(String s, int v) {
        }

        public static NfzUIEventAction valueOf(String s) {
        }

        public static NfzUIEventAction[] values() {
        }
    }

    private NfzUIEventAction dAB;
    private Object mValue;

    public NfzUIEvent(NfzUIEventAction nfzUIEvent$NfzUIEventAction0) {
    }

    public NfzUIEvent(NfzUIEventAction nfzUIEvent$NfzUIEventAction0, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUIEventAction nfzUIEvent$NfzUIEventAction0) {
        this.dAB = nfzUIEvent$NfzUIEventAction0;
    }

    public NfzUIEventAction auh() {
    }

    public Object getValue() {
        return this.mValue;
    }

    public void setValue(Object object0) {
    }
}

