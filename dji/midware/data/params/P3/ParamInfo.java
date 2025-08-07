package dji.midware.data.params.P3;

import dji.midware.data.model.P3.DataFlycGetParamInfo.Attribute;
import dji.midware.data.model.P3.DataFlycGetParamInfo.TypeId;

public class ParamInfo {
    public Attribute attribute;
    public long hash;
    public int index;
    public String name;
    public RangeModel range;
    public Number setvalue;
    public int size;
    public Class type;
    public TypeId typeId;
    public Number value;

    public ParamInfoBean getBean() {
    }

    public boolean isCorrect(Number number0) {
    }

    @Override
    public String toString() {
    }

    class dji.midware.data.params.P3.ParamInfo.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataFlycGetParamInfo$TypeId;

        static {
        }
    }

}

