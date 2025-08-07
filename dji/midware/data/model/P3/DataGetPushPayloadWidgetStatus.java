package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DataGetPushPayloadWidgetStatus extends DataBase {
    private static final String TAG;
    private static DataGetPushPayloadWidgetStatus instance;
    private boolean isChanged;
    private StringBuilder sb;
    private ConcurrentHashMap widgetValues;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public Map getAllWidgetValue() {
    }

    public int getGotWidgetSize() {
    }

    public static DataGetPushPayloadWidgetStatus getInstance() {
    }

    public int getTotalNumOfWidget() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public Integer getValue(int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(v);
        stringBuilder0.append(":");
        stringBuilder0.append(v1);
        return this.widgetValues.containsKey(stringBuilder0.toString()) ? ((Integer)this.widgetValues.get(stringBuilder0.toString())) : ((int)0x7FFFFFFF);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return this.isChanged;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }
}

