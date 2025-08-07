package dji.common.remotecontroller;

import java.util.List;

public class RcProDefaultConfig {
    public static class ListBean {
        private String func;
        private String id;

        public String getFunc() {
        }

        public String getId() {
        }

        public void setFunc(String s) {
            this.func = s;
        }

        public void setId(String s) {
        }
    }

    private static volatile RcProDefaultConfig Instance;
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

    public static RcProDefaultConfig getInstance() {
    }

    public List getList() {
        return this.list;
    }

    public void setList(List list0) {
    }
}

