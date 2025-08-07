package dji.midware.stat;

public final class LinuxUtils {
    private static final int ljq;
    private static final int ljr;

    public float K(String s, String s1) {
        String[] arr_s = s.split("\\s");
        long v = this.Kkkkkkkk(arr_s);
        long v1 = this.Kkkkkkkkk(arr_s);
        String[] arr_s1 = s1.split("\\s");
        long v2 = this.Kkkkkkkk(arr_s1);
        long v3 = this.Kkkkkkkkk(arr_s1);
        if(v >= 0L && v1 >= 0L && v2 >= 0L && v3 >= 0L) {
            long v4 = v2 + v3;
            long v5 = v + v1;
            return v4 <= v5 || v3 < v1 ? -1.0f : ((float)(v3 - v1)) / ((float)(v4 - v5)) * 100.0f;
        }
        return -1.0f;
    }

    public long Kkkkkk(String[] arr_s) {
    }

    public long Kkkkkkk(String[] arr_s) {
    }

    public long Kkkkkkkk(String[] arr_s) {
    }

    public long Kkkkkkkkk(String[] arr_s) {
    }

    public String RT(int v) {
    }

    public float[] Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
        float[] arr_f = {-1.0f, -1.0f};
        String s = this.RT(v);
        String s1 = this.dHa();
        if(s1 == null) {
            return arr_f;
        }
        try {
            Thread.sleep(v1);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return arr_f;
        }
        String s2 = this.RT(v);
        String s3 = this.dHa();
        if(s3 == null) {
            return arr_f;
        }
        long v2 = this.Kkkkkkkkk(s1.split("\\s"));
        long v3 = this.Kkkkkkkkk(s3.split("\\s"));
        arr_f[0] = this.K(s1, s3);
        if(s != null && s2 != null) {
            arr_f[1] = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s2, v3 - v2);
        }
        return arr_f;
    }

    public float Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, long v) {
    }

    public float as(long v) {
    }

    public String dHa() {
    }
}

