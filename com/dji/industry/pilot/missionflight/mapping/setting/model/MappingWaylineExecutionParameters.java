package com.dji.industry.pilot.missionflight.mapping.setting.model;

import com.dji.mapkit.core.models.DJILatLng;
import java.util.ArrayList;
import java.util.List;

public class MappingWaylineExecutionParameters {
    public static class Builder {
        private float altitude;
        private float cMG;
        private boolean cMM;
        private int cMN;
        private int cMP;
        private float fHb;
        private float fHc;
        private int heading;
        private List points;
        private float speed;

        public Builder Wwwwwwwwww(DJILatLng dJILatLng0) {
            if(this.points == null) {
                this.points = new ArrayList();
            }
            this.points.add(dJILatLng0);
            return this;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
            return mappingWaylineExecutionParameters$Builder0.cMP;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
            return mappingWaylineExecutionParameters$Builder0.fHc;
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
            return mappingWaylineExecutionParameters$Builder0.fHb;
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mappingWaylineExecutionParameters$Builder0) {
        }

        public void aW(boolean z) {
        }

        public boolean aaS() {
        }

        public Builder ak(List list0) {
        }

        public MappingWaylineExecutionParameters bqD() {
        }

        public Builder m(float f) {
        }

        public Builder n(float f) {
            this.cMG = f;
            return this;
        }

        public Builder o(float f) {
        }

        public Builder p(float f) {
        }

        public Builder q(float f) {
        }

        public Builder sU(int v) {
        }

        public Builder sV(int v) {
        }

        public Builder sW(int v) {
            this.cMN = v;
            return this;
        }
    }

    public final float altitude;
    public final float cMG;
    public final boolean cMM;
    public final int cMN;
    public final int cMP;
    public final float fHb;
    public final float fHc;
    public final int heading;
    public final List points;
    public final float speed;

    private MappingWaylineExecutionParameters(Builder mappingWaylineExecutionParameters$Builder0) {
    }

    MappingWaylineExecutionParameters(Builder mappingWaylineExecutionParameters$Builder0, com.dji.industry.pilot.missionflight.mapping.setting.model.MappingWaylineExecutionParameters.1 mappingWaylineExecutionParameters$10) {
    }

    class com.dji.industry.pilot.missionflight.mapping.setting.model.MappingWaylineExecutionParameters.1 {
    }

}

