package com.dji.industry.pilot.flightbase.setting.rc.professional.model;

import java.util.List;

public class RcProDefaultConfig {
    public static class ListBean {
        private String func;
        private String id;

        public String getFunc() {
            return this.func;
        }

        public String getId() {
        }

        public void setFunc(String s) {
            this.func = s;
        }

        public void setId(String s) {
        }
    }

    private List list;

    public String getFunc(String s) {
        for(Object object0: this.list) {
            ListBean rcProDefaultConfig$ListBean0 = (ListBean)object0;
            if(!rcProDefaultConfig$ListBean0.getId().equals(s)) {
                continue;
            }
            return rcProDefaultConfig$ListBean0.getFunc();
        }
        return null;
    }

    public List getList() {
    }

    public void setList(List list0) {
    }
}

