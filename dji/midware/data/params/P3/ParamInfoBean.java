package dji.midware.data.params.P3;

import dji.midware.data.model.P3.DataFlycGetParamInfo.Attribute;
import dji.midware.data.model.P3.DataFlycGetParamInfo.TypeId;
import dji.midware.natives.GroudStation;
import dji.midware.util.BytesUtil;

public class ParamInfoBean {
    public int attribute;
    public String defaultValue;
    public int index;
    public String maxValue;
    public String minValue;
    public String name;
    public int size;
    public int typeID;

    public ParamInfo getParamInfo() {
        TypeId dataFlycGetParamInfo$TypeId0 = TypeId.find(this.typeID);
        if(dataFlycGetParamInfo$TypeId0.value() == TypeId.OTHER.value()) {
            return null;
        }
        ParamInfo paramInfo0 = new ParamInfo();
        RangeModel rangeModel0 = new RangeModel();
        switch(dji.midware.data.params.P3.ParamInfoBean.1.$SwitchMap$dji$midware$data$model$P3$DataFlycGetParamInfo$TypeId[dataFlycGetParamInfo$TypeId0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                paramInfo0.type = Integer.class;
                rangeModel0.kKf = Integer.valueOf(this.minValue);
                rangeModel0.kKg = Integer.valueOf(this.maxValue);
                rangeModel0.kKh = Integer.valueOf(this.defaultValue);
                paramInfo0.range = rangeModel0;
                goto label_36;
            }
            case 6: 
            case 7: 
            case 8: {
                paramInfo0.type = Long.class;
                rangeModel0.kKf = Long.valueOf(this.minValue);
                rangeModel0.kKg = Long.valueOf(this.maxValue);
                rangeModel0.kKh = Long.valueOf(this.defaultValue);
                paramInfo0.range = rangeModel0;
                goto label_36;
            }
            case 9: {
                paramInfo0.type = Byte.class;
                rangeModel0.kKf = Byte.valueOf(this.minValue);
                rangeModel0.kKg = Byte.valueOf(this.maxValue);
                rangeModel0.kKh = Byte.valueOf(this.defaultValue);
                paramInfo0.range = rangeModel0;
                goto label_36;
            }
            case 10: {
                paramInfo0.type = Double.class;
                rangeModel0.kKf = Double.valueOf(this.minValue);
                rangeModel0.kKg = Double.valueOf(this.maxValue);
                rangeModel0.kKh = Double.valueOf(this.defaultValue);
                paramInfo0.range = rangeModel0;
            label_36:
                paramInfo0.index = this.index;
                paramInfo0.typeId = dataFlycGetParamInfo$TypeId0;
                paramInfo0.size = this.size;
                paramInfo0.attribute = Attribute.find(this.attribute);
                paramInfo0.name = this.name;
                paramInfo0.value = (int)0;
                paramInfo0.hash = GroudStation.native_hashFromString(BytesUtil.getBytes(this.name));
                return paramInfo0;
            }
            default: {
                paramInfo0.type = Float.class;
                rangeModel0.kKf = Float.valueOf(this.minValue);
                rangeModel0.kKg = Float.valueOf(this.maxValue);
                rangeModel0.kKh = Float.valueOf(this.defaultValue);
                paramInfo0.range = rangeModel0;
                goto label_36;
            }
        }
    }

    class dji.midware.data.params.P3.ParamInfoBean.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataFlycGetParamInfo$TypeId;

        static {
        }
    }

}

