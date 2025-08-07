package dji.internal.rtk.NRTIP;

import java.util.Map;

public class NtripClientRequest {
    public static abstract class Authorization {
        public abstract void Wwwwww(Map arg1);
    }

    public static class BasicAuthorization extends Authorization {
        private String jJh;

        public BasicAuthorization(String s) {
        }

        public BasicAuthorization(String s, String s1) {
        }

        @Override  // dji.internal.rtk.NRTIP.NtripClientRequest$Authorization
        public void Wwwwww(Map map0) {
        }
    }

    public static class MGAuthorization extends Authorization {
        private String jJh;

        public MGAuthorization() {
        }

        public MGAuthorization(String s) {
        }

        @Override  // dji.internal.rtk.NRTIP.NtripClientRequest$Authorization
        public void Wwwwww(Map map0) {
        }
    }

    public static class NoneAuthorization extends Authorization {
        public static final NoneAuthorization jJi;

        static {
        }

        @Override  // dji.internal.rtk.NRTIP.NtripClientRequest$Authorization
        public void Wwwwww(Map map0) {
        }
    }

    private String jJd;
    private String jJe;
    private String jJf;
    private Authorization jJg;

    public NtripClientRequest() {
        this.jJd = "NTRIP DJI_Android__NTRIP_Client/1.4";
        this.jJe = "";
        this.jJf = "HTTP/1.0";
        this.jJg = NoneAuthorization.jJi;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Map map0) {
    }

    public NtripClientRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Authorization ntripClientRequest$Authorization0) {
    }

    public Map dfw() {
    }

    public String dfx() {
    }

    public NtripClientRequest wm(String s) {
        this.jJd = s;
        return this;
    }

    public NtripClientRequest wn(String s) {
        this.jJe = s;
        return this;
    }

    public NtripClientRequest wo(String s) {
    }
}

