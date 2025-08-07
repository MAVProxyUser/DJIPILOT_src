package com.dji.industry.pilot.domain.model;

import java.util.List;

public class FlyLimitArea {
    public static class LimitArea {
        public int area_id;
        public Position dmB;
        public int radius;

        public LimitArea(int v, int v1, Position flyLimitArea$Position0) {
        }
    }

    public static class Position {
        public double latitude;
        public double longitude;

        public Position() {
        }

        public Position(double f, double f1) {
            this.latitude = f;
            this.longitude = f1;
        }
    }

    public List data;
    public String type;

    public List getData() {
        return this.data;
    }

    public String getType() {
    }

    public void setData(List list0) {
    }

    public void setType(String s) {
    }
}

