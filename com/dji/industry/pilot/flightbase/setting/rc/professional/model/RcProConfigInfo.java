package com.dji.industry.pilot.flightbase.setting.rc.professional.model;

import com.dji.frame.util.V_FileUtil;
import com.dji.frame.util.V_JsonUtil;
import dji.midware.util.ContextUtil;
import java.util.List;

public class RcProConfigInfo {
    public static class ApplicationBean {
    }

    public static class FunctionsBean {
        private int function_class;
        private String id;
        private int value;
        private String zh_cn;

        public int getFunction_class() {
        }

        public String getId() {
        }

        public int getValue() {
        }

        public String getZh_cn() {
            return this.zh_cn;
        }

        public void setFunction_class(int v) {
        }

        public void setId(String s) {
        }

        public void setValue(int v) {
        }

        public void setZh_cn(String s) {
        }
    }

    public static class ProductlistBean {
        public static class ListBean {
            private String id;
            private List include;

            public String getId() {
            }

            public List getInclude() {
            }

            public void setId(String s) {
            }

            public void setInclude(List list0) {
            }
        }

        private String date;
        private List list;
        private String min_rcver;
        private String priority;
        private String product;

        public String getDate() {
        }

        public List getList() {
        }

        public String getMin_rcver() {
            return this.min_rcver;
        }

        public String getPriority() {
        }

        public String getProduct() {
        }

        public void setDate(String s) {
        }

        public void setList(List list0) {
        }

        public void setMin_rcver(String s) {
        }

        public void setPriority(String s) {
        }

        public void setProduct(String s) {
        }
    }

    private List button_map_list;
    private static RcProConfigInfo eqe;
    private ApplicationBean eqf;
    private List eqg;
    private List functions;
    private List productlist;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ApplicationBean rcProConfigInfo$ApplicationBean0) {
        this.eqf = rcProConfigInfo$ApplicationBean0;
    }

    public ApplicationBean aLu() {
    }

    public List aLv() {
    }

    public List getButton_map_list() {
    }

    public String getFunctionByValue(int v) {
    }

    public int getFunctionClassValueByName(String s) {
    }

    public int getFunctionValueByName(String s) {
    }

    public List getFunctions() {
    }

    public static RcProConfigInfo getInstance() {
        if(RcProConfigInfo.eqe == null) {
            RcProConfigInfo.eqe = (RcProConfigInfo)V_JsonUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V_FileUtil.Wwwwwww(ContextUtil.getContext(), 0x7F10005E), RcProConfigInfo.class);  // raw:rc_pro
        }
        return RcProConfigInfo.eqe;
    }

    public List getProductlist() {
    }

    public void setFunctions(List list0) {
    }

    public void setProductlist(List list0) {
    }
}

