package com.dji.industry.pilot.missionflight.strip.setting.model;

import com.dji.industry.pilot.data.cache.converter.MissionType;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import java.util.List;

public class StripParameter {
    public static class Builder {
        private int cIA;
        private int cIC;
        private String cIJ;
        private long cIv;
        private int cIy;
        private long cIz;
        private long cLS;
        private int cMK;
        private MissionType fDG;
        private String fDI;
        private long fGS;
        private boolean fGV;
        private double fGW;
        private double fGX;
        private float fGY;
        private int fGZ;
        private boolean fHa;
        private List fKA;
        private WaypointMissionFinishedAction finishedAction;

        public Builder Lllllllllll(long v) {
            this.cIz = v;
            return this;
        }

        public Builder Llllllllllll(long v) {
        }

        public Builder Ooo(long v) {
        }

        public Builder Oooo(long v) {
        }

        public Builder Wwwwwwwwwwww(double f) {
        }

        public Builder Wwwwwwwwwwwww(double f) {
        }

        static String Wwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
            return stripParameter$Builder0.cIA;
        }

        static long Wwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
            this.fDG = missionType0;
            return this;
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
            return stripParameter$Builder0.fGX;
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
            return stripParameter$Builder0.fGW;
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static WaypointMissionFinishedAction Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
            return stripParameter$Builder0.fDI;
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder stripParameter$Builder0) {
        }

        public Builder aJ(List list0) {
            this.fKA = list0;
            return this;
        }

        public StripParameter bsg() {
        }

        public Builder jq(boolean z) {
            this.fGV = z;
            return this;
        }

        public Builder jr(boolean z) {
            this.fHa = z;
            return this;
        }

        public Builder ka(String s) {
        }

        public Builder kb(String s) {
        }

        public Builder r(float f) {
        }

        public Builder ts(int v) {
            this.cIy = v;
            return this;
        }

        public Builder tt(int v) {
        }

        public Builder tu(int v) {
            this.cIC = v;
            return this;
        }

        public Builder tv(int v) {
        }

        public Builder tw(int v) {
        }
    }

    public final int cIA;
    public final int cIC;
    public final String cIJ;
    public final long cIv;
    public final int cIy;
    public final long cIz;
    public final long cLS;
    public final int cMK;
    public final MissionType fDG;
    public final String fDI;
    public final long fGS;
    public final boolean fGV;
    public final double fGW;
    public final double fGX;
    public final float fGY;
    public final int fGZ;
    public final boolean fHa;
    public final List fKA;
    public final WaypointMissionFinishedAction finishedAction;

    private StripParameter(Builder stripParameter$Builder0) {
        this.cIv = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fGS = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fDI = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fDG = stripParameter$Builder0.fDG;
        this.cLS = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.cIy = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.finishedAction = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fKA = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fGV = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fGW = Builder.Wwwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fGX = Builder.Wwwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fGY = Builder.Wwwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.cMK = Builder.Wwwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.cIC = Builder.Wwwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fGZ = Builder.Wwwwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.fHa = stripParameter$Builder0.fHa;
        this.cIz = Builder.Wwwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.cIA = Builder.Wwwwwwwwwwwwwwwww(stripParameter$Builder0);
        this.cIJ = Builder.Wwwwwwwwwwwwwwww(stripParameter$Builder0);
    }

    StripParameter(Builder stripParameter$Builder0, com.dji.industry.pilot.missionflight.strip.setting.model.StripParameter.1 stripParameter$10) {
    }

    class com.dji.industry.pilot.missionflight.strip.setting.model.StripParameter.1 {
    }

}

