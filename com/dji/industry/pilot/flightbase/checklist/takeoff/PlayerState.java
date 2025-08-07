package com.dji.industry.pilot.flightbase.checklist.takeoff;

import kotlin.jvm.internal.DefaultConstructorMarker;

public abstract class PlayerState {
    public static final class COMPLETED extends PlayerState {
        public static final COMPLETED dxc;

        static {
        }
    }

    public static final class END extends PlayerState {
        public static final END dxd;

        static {
        }
    }

    public static final class ERROR extends PlayerState {
        public static final ERROR dxe;

        static {
        }
    }

    public static final class IDLE extends PlayerState {
        public static final IDLE dxf;

        static {
        }

        private IDLE() {
            super(2, null);
        }
    }

    public static final class INITIALIZED extends PlayerState {
        public static final INITIALIZED dxg;

        static {
        }
    }

    public static final class PAUSED extends PlayerState {
        public static final PAUSED dxh;

        static {
        }
    }

    public static final class PREPARED extends PlayerState {
        public static final PREPARED dxi;

        static {
        }
    }

    public static final class PREPARING extends PlayerState {
        public static final PREPARING dxj;

        static {
        }
    }

    public static final class STARTED extends PlayerState {
        public static final STARTED dxk;

        static {
        }
    }

    public static final class STOPPED extends PlayerState {
        public static final STOPPED dxl;

        static {
        }
    }

    private final int code;

    private PlayerState(int v) {
        this.code = v;
    }

    public PlayerState(int v, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    public final int getCode() {
    }
}

