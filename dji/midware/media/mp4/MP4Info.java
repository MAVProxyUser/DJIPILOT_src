package dji.midware.media.mp4;

public class MP4Info {
    private static final String TAG;
    public int duration;
    public int fps;
    public int height;
    public byte[] kPh;
    public byte[] kPi;
    public int kVA;
    public int kVB;
    public int kVC;
    public int kVD;
    public int kVE;
    public int[] kVF;
    private final int kVv;
    public int kVw;
    public int[] kVx;
    public int[] kVy;
    public int[] kVz;
    public int width;

    static {
    }

    public MP4Info(MP4MovieBox mP4MovieBox0) {
    }

    private int[] dCw() {
        int[] arr_v = new int[this.kVx.length];
        int v1 = this.kVy[0];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_v[v] = v1;
            v1 += this.kVx[v];
        }
        return arr_v;
    }

    @Override
    public String toString() {
    }
}

