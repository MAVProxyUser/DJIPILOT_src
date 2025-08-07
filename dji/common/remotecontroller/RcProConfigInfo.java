package dji.common.remotecontroller;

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
            return this.value;
        }

        public String getZh_cn() {
        }

        public void setFunction_class(int v) {
        }

        public void setId(String s) {
            this.id = s;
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
                return this.id;
            }

            public List getInclude() {
            }

            public void setId(String s) {
                this.id = s;
            }

            public void setInclude(List list0) {
            }
        }

        private List button_map_list;
        private String date;
        private List ldrd_map_list;
        private List list;
        private List lwrw_map_list;
        private String min_rcver;
        private String priority;
        private String product;
        private List td_map_list;

        public List getButton_map_list() {
        }

        public String getDate() {
        }

        public List getLdrd_map_list() {
        }

        public List getList() {
        }

        public List getLwrw_map_list() {
        }

        public String getMin_rcver() {
        }

        public String getPriority() {
            return this.priority;
        }

        public String getProduct() {
        }

        public List getTd_map_list() {
        }

        public void setDate(String s) {
        }

        public void setList(List list0) {
            this.list = list0;
        }

        public void setMin_rcver(String s) {
        }

        public void setPriority(String s) {
            this.priority = s;
        }

        public void setProduct(String s) {
        }
    }

    private ApplicationBean application;
    private List functions;
    private static RcProConfigInfo mInstance;
    private List productlist;

    public ProductlistBean findProductFuncListByName(String s) {
    }

    public ApplicationBean getApplication() {
    }

    public String getFunctionByValue(int v) {
    }

    public int getFunctionClassValueByName(String s) {
    }

    public int getFunctionValueByName(String s) {
    }

    public List getFunctions() {
        return this.functions;
    }

    public static RcProConfigInfo getInstance() {
    }

    public List getProductlist() {
    }

    public void setApplication(ApplicationBean rcProConfigInfo$ApplicationBean0) {
    }

    public void setFunctions(List list0) {
    }

    public void setProductlist(List list0) {
    }
}

