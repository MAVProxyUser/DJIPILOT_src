package dji.internal.useraccount;

public class UnlockVerifyCbModel {
    public static class UnlockVerifyCbData {
        private String app;
        private String appver;
        private String countryCode;
        private String language;
        private String ostype;
        private String userToken;

        public String getApp() {
        }

        public String getAppver() {
        }

        public String getCountryCode() {
            return this.countryCode;
        }

        public String getLanguage() {
        }

        public String getOstype() {
        }

        public String getUserToken() {
            return this.userToken;
        }

        public void setApp(String s) {
        }

        public void setAppver(String s) {
        }

        public void setCountryCode(String s) {
        }

        public void setLanguage(String s) {
        }

        public void setOstype(String s) {
            this.ostype = s;
        }

        public void setUserToken(String s) {
        }
    }

    private int code;
    private UnlockVerifyCbData data;
    private String message;

    public void setCode(int v) {
    }

    public void setData(UnlockVerifyCbData unlockVerifyCbModel$UnlockVerifyCbData0) {
    }

    public void setMessage(String s) {
        this.message = s;
    }
}

