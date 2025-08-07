package dji.common.payload;

public class PayloadTextParam {
    public static final class Builder {
        private String desc;
        private String title;
        private boolean visible;

        public static Builder aPayloadTextParam() {
            return new Builder();
        }

        public PayloadTextParam build() {
        }

        public Builder desc(String s) {
        }

        public Builder title(String s) {
        }

        public Builder visible(boolean z) {
        }
    }

    private String desc;
    private String title;
    private boolean visible;

    private PayloadTextParam() {
    }

    PayloadTextParam(dji.common.payload.PayloadTextParam.1 payloadTextParam$10) {
    }

    static String access$102(PayloadTextParam payloadTextParam0, String s) {
    }

    static String access$202(PayloadTextParam payloadTextParam0, String s) {
        payloadTextParam0.desc = s;
        return s;
    }

    static boolean access$302(PayloadTextParam payloadTextParam0, boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getDesc() {
        return this.desc;
    }

    public String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        int v = this.visible * 0x1F;
        int v1 = 0;
        int v2 = this.title == null ? 0 : this.title.hashCode();
        String s = this.desc;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    public boolean isVisible() {
    }

    class dji.common.payload.PayloadTextParam.1 {
    }

}

