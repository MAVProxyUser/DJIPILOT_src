package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DJIGimbalParamInfoManager;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalSetUserParams extends DataBase implements DJIDataSyncListener {
    private String kxf;
    private int mRepeatTimes;
    private int mTimeOut;
    private int modelId;
    private ParamInfo paramInfo;
    private Number value;

    public DataGimbalSetUserParams NW(int v) {
    }

    public DataGimbalSetUserParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Number number0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getModelId() {
        return this.modelId;
    }

    public DataGimbalSetUserParams q(String s, String s1) {
    }

    public void setModelId(int v) {
        this.modelId = v;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        DJIGimbalParamInfoManager.write(this.paramInfo.name, this.value);
        if(this.kxf != null && this.kxf.length() > 0) {
            DJIGimbalParamInfoManager.writeStrValue(this.paramInfo.name, this.kxf);
            this.kxf = null;
        }
    }

    public void setRepeatTimes(int v) {
        this.mRepeatTimes = v;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataGimbalSetUserParams yd(String s) {
    }

    class dji.midware.data.model.P3.DataGimbalSetUserParams.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataFlycGetParamInfo$TypeId;

        static {
        }
    }

}

