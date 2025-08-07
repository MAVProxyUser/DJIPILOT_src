package dji.midware.data.model.P3;

import android.util.SparseArray;
import dji.midware.data.manager.P3.DataBase;
import java.util.List;

public class DataGetPushPayloadWidgetProperty extends DataBase {
    private static final String TAG;
    public static final int WIDTET_TYPE_BUTTON;
    public static final int WIDTET_TYPE_INPUT;
    public static final int WIDTET_TYPE_LIST;
    public static final int WIDTET_TYPE_RANGE;
    public static final int WIDTET_TYPE_SWITCH;
    private static DataGetPushPayloadWidgetProperty instance;
    private boolean isChanged;
    private SparseArray widgetHintMsg;
    private SparseArray widgetNames;
    private SparseArray widgetSubList;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getHintMsgOfWidget(int v, int v1) {
    }

    public static DataGetPushPayloadWidgetProperty getInstance() {
        DataGetPushPayloadWidgetProperty dataGetPushPayloadWidgetProperty0;
        Class class0 = DataGetPushPayloadWidgetProperty.class;
        synchronized(class0) {
            if(DataGetPushPayloadWidgetProperty.instance == null) {
                DataGetPushPayloadWidgetProperty.instance = new DataGetPushPayloadWidgetProperty();
            }
            dataGetPushPayloadWidgetProperty0 = DataGetPushPayloadWidgetProperty.instance;
        }
        return dataGetPushPayloadWidgetProperty0;
    }

    public List getSubListOfWidget(int v, int v1) {
    }

    public String getWidgetName(int v, int v1) {
    }

    public int getWidgetNamesSize() {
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

