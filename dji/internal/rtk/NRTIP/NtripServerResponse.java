package dji.internal.rtk.NRTIP;

public class NtripServerResponse {
    private boolean jJr;
    private boolean jJt;
    private String msg;

    public NtripServerResponse(String s) {
    }

    public NtripServerResponse(byte[] arr_b, int v, int v1) {
    }

    public boolean dfy() {
    }

    public String getMsg() {
    }

    public boolean isError() {
    }

    private void wp(String s) {
        this.msg = s;
        if("OK".equals(s)) {
            this.jJr = true;
            return;
        }
        this.jJt = true;
    }
}

