package dji.midware.data.model.P3;

import android.text.TextUtils;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class DataCommonNewGetPushCheckStatus extends DataBase {
    static class Holder {
        static DataCommonNewGetPushCheckStatus INSTANCE;

        static {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonNewGetPushCheckStatus getInstance() {
    }

    private boolean isNeedNewCheckStatus(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
        if(pack0 != null && pack0.data.length >= 2) {
            int v = pack0.data[0] & 0x1F;
            int v1 = pack0.data[0] >> 5;
            if(!this.isNeedNewCheckStatus(v, v1)) {
                return;
            }
            int v2 = pack0.data[1];
            byte[] arr_b = new byte[v2];
            System.arraycopy(pack0.data, 2, arr_b, 0, v2);
            pack0.data = arr_b;
            String s = CmdSet.COMMON.cmdIdClass().Illllllllllllllllllll(v, v1, pack0.cmdId);
            if(TextUtils.isEmpty(s)) {
                return;
            }
            try {
                Class class0 = Class.forName(s);
                Method method0 = class0.getMethod("getInstance");
                method0.setAccessible(true);
                ((DataBase)method0.invoke(class0)).outerSetPushRecPack(pack0);
            }
            catch(ClassNotFoundException classNotFoundException0) {
                classNotFoundException0.printStackTrace();
            }
            catch(NoSuchMethodException noSuchMethodException0) {
                noSuchMethodException0.printStackTrace();
            }
            catch(IllegalAccessException illegalAccessException0) {
                illegalAccessException0.printStackTrace();
            }
            catch(InvocationTargetException invocationTargetException0) {
                invocationTargetException0.printStackTrace();
            }
            return;
        }
    }
}

