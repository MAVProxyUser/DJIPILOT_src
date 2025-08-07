package dji.midware.data.manager.P3;

import android.content.Context;
import com.dji.frame.util.V_JsonUtil;
import com.google.gson.reflect.TypeToken;
import dji.log.DJILogHelper;
import dji.midware.data.params.P3.GimbalParamInfo;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.data.params.P3.ParamInfoBean;
import java.util.HashMap;
import java.util.List;

public class DJIGimbalParamInfoManager {
    private static Context context;
    private static HashMap kfd;
    public static final String[] kfh;
    private static DJIGimbalParamInfoManager kfi;

    static {
        DJIGimbalParamInfoManager.kfh = new String[]{"gimbal_config_name_0", "gimbal_config_name_1", "gimbal_config_name_2"};
        DJIGimbalParamInfoManager.kfd = new HashMap();
        DJIGimbalParamInfoManager.kfi = null;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalParamInfoManager dJIGimbalParamInfoManager0, String s) {
    }

    static Context dph() {
    }

    public static DJIGimbalParamInfoManager getInstance() {
    }

    private void init() {
        new Thread(new Runnable() {
            final DJIGimbalParamInfoManager kfj;

            @Override
            public void run() {
            }
        }, "gimbalParam").start();
    }

    public static boolean isConfigNameKey(String s) {
    }

    public static ParamInfo read(String s) {
    }

    protected static void setContext(Context context0) {
    }

    public static Number valueOf(String s) {
    }

    public static void write(String s, Number number0) {
        GimbalParamInfo gimbalParamInfo0 = (GimbalParamInfo)DJIGimbalParamInfoManager.kfd.get(s);
        gimbalParamInfo0.value = number0;
        DJIGimbalParamInfoManager.kfd.put(s, gimbalParamInfo0);
    }

    public static void writeSetValue(String s, Number number0) {
    }

    public static void writeSetValue(String s, String s1) {
    }

    public static void writeStrValue(String s, String s1) {
    }

    private void xI(String s) {
        try {
            List list0 = V_JsonUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, new TypeToken() {
                final DJIGimbalParamInfoManager kfj;

                {
                    DJIGimbalParamInfoManager.this = dJIGimbalParamInfoManager0;
                    super();
                }
            });
        }
        catch(Throwable throwable0) {
            DJILogHelper.getInstance().LOGE("gsonerror", "gimbal read to mem" + throwable0.toString());
            return;
        }
        if(list0 != null && list0.size() > 0) {
            for(Object object0: list0) {
                GimbalParamInfo gimbalParamInfo0 = GimbalParamInfo.copyOf(((ParamInfoBean)object0).getParamInfo());
                if(gimbalParamInfo0 == null) {
                    continue;
                }
                DJIGimbalParamInfoManager.kfd.put(gimbalParamInfo0.name, gimbalParamInfo0);
            }
        }
    }
}

