package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.ArrayList;
import java.util.List;

public class DataEyeObjectDetectionPushInfo extends DataBase {
    public static class ArrowInfo {
        public int alpha;
        public float[] kqV;
        public int type;

        public ArrowInfo(float[] arr_f, int v, int v1) {
        }
    }

    private static DataEyeObjectDetectionPushInfo kqU;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dtj() {
    }

    public boolean dtk() {
        return ((int)(((Integer)this.get(2, 1, Integer.class)))) == 1;
    }

    public List dtl() {
        int v = this.dtj();
        List list0 = new ArrayList(v);
        int v1 = 0;
        for(int v2 = 3; v1 < v; v2 = v3 + 2) {
            float[] arr_f = new float[7];
            int v3 = v2;
            for(int v4 = 0; v4 < 7; ++v4) {
                arr_f[v4] = (float)(((Float)this.get(v3, 4, Float.class)));
                v3 += 4;
            }
            ((ArrayList)list0).add(new ArrowInfo(arr_f, ((int)(((Integer)this.get(v3, 1, Integer.class)))), ((int)(((Integer)this.get(v3 + 1, 1, Integer.class))))));
            ++v1;
        }
        return list0;
    }

    public static DataEyeObjectDetectionPushInfo getInstance() {
        if(DataEyeObjectDetectionPushInfo.kqU == null) {
            DataEyeObjectDetectionPushInfo.kqU = new DataEyeObjectDetectionPushInfo();
        }
        return DataEyeObjectDetectionPushInfo.kqU;
    }

    public int getVersion() {
    }
}

