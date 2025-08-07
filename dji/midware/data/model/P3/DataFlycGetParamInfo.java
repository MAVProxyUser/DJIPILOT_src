package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase.DATA_TYPE;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.data.params.P3.RangeModel;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.HashMap;

public class DataFlycGetParamInfo extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Attribute extends Enum {
        private static final Attribute[] $VALUES;
        public static final enum Attribute EEPROM_RW;
        public static final enum Attribute EEPROM_RW_IE;
        public static final enum Attribute EEPROM_SPECIFIC;
        public static final enum Attribute EEPROM_WRITE;
        public static final enum Attribute IMPORT_EXPORT;
        public static final enum Attribute OTHER;
        public static final enum Attribute READ_ONLY;
        public static final enum Attribute READ_WRITE;
        private int data;

        static {
        }

        private Attribute(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static Attribute find(int v) {
        }

        public int value() {
        }

        public static Attribute valueOf(String s) {
        }

        public static Attribute[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TypeId extends Enum {
        private static final TypeId[] $VALUES;
        public static final enum TypeId BYTE;
        public static final enum TypeId DOUBLE;
        public static final enum TypeId FLOAT;
        public static final enum TypeId INT08S;
        public static final enum TypeId INT08U;
        public static final enum TypeId INT16S;
        public static final enum TypeId INT16U;
        public static final enum TypeId INT32S;
        public static final enum TypeId INT32U;
        public static final enum TypeId INT64S;
        public static final enum TypeId INT64U;
        public static final enum TypeId OTHER;
        public static final enum TypeId STRING;
        private int data;

        static {
        }

        private TypeId(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static TypeId find(int v) {
        }

        public int value() {
        }

        public static TypeId valueOf(String s) {
            return (TypeId)Enum.valueOf(TypeId.class, s);
        }

        public static TypeId[] values() {
        }
    }

    private static HashMap hashMap;
    private Integer index;

    static {
    }

    public DataFlycGetParamInfo(Integer integer0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public DATA_TYPE getDataType() {
        return DATA_TYPE.LOCAL;
    }

    public ParamInfo getInfo() {
    }

    private static DataFlycGetParamInfo getInstance(Integer integer0) {
        DataFlycGetParamInfo dataFlycGetParamInfo0;
        Class class0 = DataFlycGetParamInfo.class;
        synchronized(class0) {
            dataFlycGetParamInfo0 = (DataFlycGetParamInfo)DataFlycGetParamInfo.hashMap.get(integer0);
            if(dataFlycGetParamInfo0 == null) {
                dataFlycGetParamInfo0 = new DataFlycGetParamInfo(integer0);
                DataFlycGetParamInfo.hashMap.put(integer0, dataFlycGetParamInfo0);
            }
        }
        return dataFlycGetParamInfo0;
    }

    private void setRange(RangeModel rangeModel0, Class class0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.P3.DataFlycGetParamInfo.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataFlycGetParamInfo$TypeId;

        static {
        }
    }

}

