package com.dji.industry.pilot.data.model;

import java.util.List;

public class PayloadInfoModel {
    public static class PayloadWidgetInfo {
        private int index;
        private int maxValue;
        private int minValue;
        private String name;
        private int type;
        private int value;

        public int getIndex() {
            return this.index;
        }

        public int getMaxValue() {
        }

        public int getMinValue() {
        }

        public String getName() {
        }

        public int getType() {
        }

        public int getValue() {
            return this.value;
        }

        public void setIndex(int v) {
        }

        public void setMaxValue(int v) {
            this.maxValue = v;
        }

        public void setMinValue(int v) {
        }

        public void setName(String s) {
        }

        public void setType(int v) {
        }

        public void setValue(int v) {
        }
    }

    private String name;
    private List widgetModels;

    public String getName() {
    }

    public List getWidgetModels() {
        return this.widgetModels;
    }

    public void setName(String s) {
    }

    public void setWidgetModels(List list0) {
    }
}

