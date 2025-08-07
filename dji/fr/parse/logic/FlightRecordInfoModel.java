package dji.fr.parse.logic;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import dji.log.DJILogHelper;
import dji.midware.util.BytesUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

public class FlightRecordInfoModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SortByKey extends Enum {
        public static final enum SortByKey isFavourite;
        public static final enum SortByKey isNew;
        private static final SortByKey[] jfE;
        public static final enum SortByKey maxHeight;
        public static final enum SortByKey photoNum;
        public static final enum SortByKey totalDistance;
        public static final enum SortByKey totalTime;
        public static final enum SortByKey updatetime;
        public static final enum SortByKey videoTime;

        static {
        }

        private SortByKey(String s, int v) {
        }

        public static SortByKey valueOf(String s) {
        }

        public static SortByKey[] values() {
        }
    }

    private static final String TAG;
    public long activeTime;
    public String appVersion;
    public String area;
    public String cameraSn;
    private static final Charset charset;
    public String city;
    public int droneType;
    public float eAG;
    public int fDD;
    public String flycSn;
    public boolean jbG;
    public static final float jeA;
    public static final float jeB;
    private static final String jeC;
    private static final String jeD;
    public static final int jeE;
    private static final int jeF;
    private static final int jeG;
    private static final int jeH;
    public static final int jeI;
    protected static final int jeJ;
    public static final int jeK;
    public static final int jeL;
    public long jeM;
    public short jeN;
    public short jeO;
    public int jeP;
    public long jeQ;
    public byte[] jeR;
    public String jeS;
    public String jeT;
    public String jeU;
    public byte jeV;
    protected int jeW;
    protected int jeX;
    public byte jeY;
    public int jeZ;
    public static final float jey;
    public static final float jez;
    public byte[] jfA;
    public byte[] jfB;
    private String jfC;
    private static final String jfD;
    protected int jfa;
    public long jfb;
    private long jfc;
    public int jfd;
    public float jfe;
    public long jff;
    private int[] jfg;
    private int[] jfh;
    public double[] jfi;
    public double[] jfj;
    public long jfk;
    private String jfl;
    private String jfm;
    public String jfn;
    public String jfo;
    public int jfp;
    public int jfq;
    public int jfr;
    private ArrayList jfs;
    private ArrayList jft;
    public int jfu;
    public int jfv;
    public int jfw;
    private byte[] jfx;
    protected boolean jfy;
    private boolean jfz;
    public double latitude;
    public static final int length;
    public double longitude;
    public String mFileName;
    public float maxHeight;
    public float maxHorizontalSpeed;
    public String rcSn;
    public String street;
    public float takeOffAltitude;
    private String uuid;

    static {
    }

    public void FH(int v) {
    }

    public boolean Ill(byte[] arr_b) {
    }

    private byte[] Illl(byte[] arr_b) {
        for(int v = 0; v < arr_b.length; ++v) {
            if(arr_b[v] < 0x30) {
                arr_b[v] = 0x30;
            }
        }
        return arr_b;
    }

    public void Illll(byte[] arr_b) {
        this.jeM = BytesUtil.getLong(arr_b, 0);
        this.jeN = BytesUtil.getShort(arr_b, 8);
        int v = 10;
        this.jeO = BytesUtil.getShort(arr_b, 10);
        if(this.jeO < 0 || this.jeO >= 5) {
            this.jeO = (short)arr_b[10];
            this.jeP = arr_b[11];
            v = 12;
        }
        DJILogHelper.getInstance().LOGD("FlightRecordInfoModel", "读到的版本号为：" + ((int)this.jeO));
        if(this.jeO > 6) {
            this.jeQ = BytesUtil.getLong(arr_b, v);
            System.arraycopy(arr_b, v + 8, this.jeR, 0, 80);
        }
    }

    private boolean Illlll(byte[] arr_b) {
    }

    protected void Illllll(byte[] arr_b) {
        this.jfs.clear();
        int v1 = 0;
        for(int v = 0; true; ++v) {
            int[] arr_v = this.jfg;
            if(v >= arr_v.length) {
                return;
            }
            if(v > 0) {
                v1 += arr_v[v - 1];
            }
            Bitmap bitmap0 = BitmapFactory.decodeByteArray(arr_b, v1, this.jfg[v]);
            if(bitmap0 != null) {
                this.jfs.add(bitmap0);
            }
        }
    }

    protected void Illlllll(byte[] arr_b) {
    }

    public void Illllllllllllllllllllllll(Bitmap bitmap0) {
    }

    private byte[] Wwwwwww(Bitmap bitmap0) {
    }

    private static String Wwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, boolean z) {
    }

    public List cD(Context context0) {
    }

    public int cTE() {
    }

    public boolean cTF() {
        return this.jeX == 1;
    }

    protected int cTG() {
    }

    protected int cTH() {
    }

    public List cTI() {
    }

    public void cTJ() {
    }

    public byte[] cTK() {
    }

    public byte[] cTL() {
    }

    public byte[] cTM() {
    }

    public byte[] cTN() {
    }

    public boolean cTO() {
    }

    public static boolean co(float f) {
    }

    public static boolean cp(float f) {
    }

    public static boolean cq(float f) {
    }

    public byte[] getHeader() {
    }

    private boolean isLogin() {
    }

    public void pE(boolean z) {
        this.jeX = z;
    }

    public byte[] toBytes() {
    }

    public static boolean vh(String s) {
    }
}

