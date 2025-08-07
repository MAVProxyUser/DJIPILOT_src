package dji.midware.data.manager.P3;

import android.content.Context;
import android.util.Log;
import com.dji.frame.util.V_JsonUtil;
import com.google.gson.reflect.TypeToken;
import dji.log.DJILogHelper;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.data.params.P3.ParamInfoBean;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class DJIFlycParamInfoManager {
    private static Context context;
    private static HashMap kfd;
    private CountDownLatch kfe;
    private static DJIFlycParamInfoManager kff;

    static {
        DJIFlycParamInfoManager.kfd = new HashMap();
        DJIFlycParamInfoManager.kff = null;
    }

    public DJIFlycParamInfoManager() {
        this.init();
    }

    static CountDownLatch Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlycParamInfoManager dJIFlycParamInfoManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlycParamInfoManager dJIFlycParamInfoManager0, String s) {
    }

    private void await() {
    }

    static Context dph() {
        return DJIFlycParamInfoManager.context;
    }

    public static DJIFlycParamInfoManager getInstance() {
        if(DJIFlycParamInfoManager.kff == null) {
            DJIFlycParamInfoManager.kff = new DJIFlycParamInfoManager();
        }
        return DJIFlycParamInfoManager.kff;
    }

    public static String getNameByHash(long v) {
        DJIFlycParamInfoManager.getInstance().await();
        for(Object object0: DJIFlycParamInfoManager.kfd.keySet()) {
            ParamInfo paramInfo0 = (ParamInfo)DJIFlycParamInfoManager.kfd.get(((String)object0));
            if(paramInfo0.hash != v) {
                continue;
            }
            return paramInfo0.name;
        }
        return "";
    }

    public static String getNameByIndex(int v) {
    }

    private void init() {
        this.kfe = new CountDownLatch(1);
        new Thread(new Runnable() {
            final DJIFlycParamInfoManager kfg;

            @Override
            public void run() {
            }
        }, "flycParam").start();
    }

    public static boolean isInited() {
    }

    public static boolean isNew() {
    }

    public static boolean isNewForOsd() {
    }

    public static ParamInfo read(String s) {
        DJIFlycParamInfoManager.getInstance().await();
        return (ParamInfo)DJIFlycParamInfoManager.kfd.get(s);
    }

    public static ParamInfo readByHash(long v) {
    }

    public static ParamInfo readByIndex(int v) {
    }

    protected static void setContext(Context context0) {
    }

    public static Number valueOf(String s) {
    }

    public static void write(String s, Number number0) {
    }

    public static void writeNewParamInfo(String s, ParamInfo paramInfo0) {
    }

    public static void writeSetValue(String s, Number number0) {
        ParamInfo paramInfo0 = (ParamInfo)DJIFlycParamInfoManager.kfd.get(s);
        paramInfo0.setvalue = number0;
        DJIFlycParamInfoManager.kfd.put(s, paramInfo0);
    }

    public static void writeSetValue(String s, String s1) {
    }

    private void xI(String s) {
        try {
            List list0 = V_JsonUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, new TypeToken() {
                final DJIFlycParamInfoManager kfg;

            });
        }
        catch(Throwable throwable0) {
            DJILogHelper.getInstance().LOGE("gsonerror", "flyc read to mem" + throwable0.toString());
            return;
        }
        if(list0 != null && list0.size() > 0) {
            for(Object object0: list0) {
                ParamInfo paramInfo0 = ((ParamInfoBean)object0).getParamInfo();
                if(paramInfo0 == null) {
                    continue;
                }
                DJIFlycParamInfoManager.kfd.put(paramInfo0.name, paramInfo0);
            }
            Log.d("DJIFlycParamInfoManager", "readToMemory size = " + DJIFlycParamInfoManager.kfd.size());
        }
    }
}

