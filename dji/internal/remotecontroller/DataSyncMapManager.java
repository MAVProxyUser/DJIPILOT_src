package dji.internal.remotecontroller;

import android.util.SparseArray;
import dji.midware.data.params.P3.SdkKeyInfo;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class DataSyncMapManager {
    static class Holder {
        private static final DataSyncMapManager jHo;

        static {
            Holder.jHo = new DataSyncMapManager(null);
        }

        static DataSyncMapManager deW() {
        }
    }

    private SparseArray jHj;
    private SparseArray jHk;
    private SparseArray jHl;
    private static final String jHm;
    private String[] jHn;

    private DataSyncMapManager() {
    }

    DataSyncMapManager(dji.internal.remotecontroller.DataSyncMapManager.1 dataSyncMapManager$10) {
    }

    private String Hp(int v) {
    }

    private String Illlllllllllllllllllll(int v, int v1, int v2) {
        if(v2 == -1) {
            return null;
        }
        SparseArray sparseArray0 = (SparseArray)this.jHl.get(v);
        if(sparseArray0 == null) {
            return null;
        }
        SparseArray sparseArray1 = (SparseArray)sparseArray0.get(v1);
        return sparseArray1 == null ? null : ((String)sparseArray1.get(v2));
    }

    private int Kkkkkkkkkkkkkk(String s, String s1, String s2) {
    }

    private String Kkkkkkkkkkkkkkkkkkkkkkkkkk(Object[] arr_object) {
        if(arr_object != null && arr_object.length >= 1) {
            StringBuilder stringBuilder0 = new StringBuilder();
            for(int v = 0; v < arr_object.length; ++v) {
                stringBuilder0.append(arr_object[v]);
                if(v != arr_object.length - 1) {
                    stringBuilder0.append("/");
                }
            }
            return stringBuilder0.toString();
        }
        return "";
    }

    private byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
        int v = this.wl(dJISDKCacheKey0.dXv());
        if(v == -1) {
            return null;
        }
        int v1 = this.Kkkkkkkkkkkkkk(dJISDKCacheKey0.dXv(), dJISDKCacheKey0.dXw(), dJISDKCacheKey0.dXy());
        return v1 == -1 ? null : new byte[]{((byte)v), ((byte)this.tooSimple(dJISDKCacheKey0.dXv(), dJISDKCacheKey0.dXw())), ((byte)(dJISDKCacheKey0.getIndex() & 15 | (dJISDKCacheKey0.dXx() & 15) << 4)), ((byte)((0xFF00 & v1) >> 8)), ((byte)(v1 & 0xFF))};
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdkKeyInfo sdkKeyInfo0) {
    }

    private String ck(int v, int v1) {
    }

    private void deV() {
    }

    public static DataSyncMapManager getInstance() {
        return Holder.deW();
    }

    private void removeKey(DJISDKCacheKey dJISDKCacheKey0) {
    }

    private int tooSimple(String s, String s1) {
        int v = this.wl(s);
        if(v < 0) {
            return 0;
        }
        SparseArray sparseArray0 = (SparseArray)this.jHk.get(v);
        if(sparseArray0 == null) {
            return 0;
        }
        int v1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sparseArray0, s1);
        return v1 < 0 ? 0 : sparseArray0.keyAt(v1);
    }

    private int wl(String s) {
    }

    class dji.internal.remotecontroller.DataSyncMapManager.1 {
    }

}

