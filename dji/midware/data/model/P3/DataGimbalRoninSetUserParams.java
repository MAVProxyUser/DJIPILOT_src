package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DJIGimbalParamInfoManager;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalRoninSetUserParams extends DataBase implements DJIDataSyncListener {
    private String[] indexs;
    private Number[] kvC;
    private ParamInfo paramInfo;
    private Number value;

    public DataGimbalRoninSetUserParams() {
        this.indexs = null;
        this.kvC = null;
    }

    public DataGimbalRoninSetUserParams Kkkkkkkkkk(String[] arr_s) {
    }

    public DataGimbalRoninSetUserParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number[] arr_number) {
    }

    public DataGimbalRoninSetUserParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Number number0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        DJIGimbalParamInfoManager.write(this.paramInfo.name, this.value);
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataGimbalRoninSetUserParams yc(String s) {
    }

    class dji.midware.data.model.P3.DataGimbalRoninSetUserParams.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataFlycGetParamInfo$TypeId;

        static {
        }
    }

}

