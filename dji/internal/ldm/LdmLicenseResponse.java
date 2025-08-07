package dji.internal.ldm;

import dji.common.error.DJIError;

public class LdmLicenseResponse {
    public static class DataBean {
        private static final String TAG;
        private String license;
        private String sign;

        static {
        }

        public String dae() {
            return this.sign;
        }

        public String getLicense() {
        }

        public void wa(String s) {
        }

        public void wb(String s) {
        }

        public boolean wc(String s) {
        }
    }

    private int code;
    private DataBean jyc;
    private String message;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBean ldmLicenseResponse$DataBean0) {
    }

    public DataBean dac() {
    }

    public DJIError dad() {
    }

    public int getCode() {
    }

    public String getMessage() {
        return this.message;
    }

    public boolean isSuccess() {
        return this.code == 0;
    }

    public void setCode(int v) {
        this.code = v;
    }

    public void setMessage(String s) {
        this.message = s;
    }
}

