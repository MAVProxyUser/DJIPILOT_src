package dji.thirdparty.afinal.db.table;

import android.database.Cursor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Property {
    private String column;
    private Class dataType;
    private String defaultValue;
    private Field field;
    private String fieldName;
    private Method get;
    private static SimpleDateFormat sdf;
    private Method set;

    static {
    }

    public String getColumn() {
    }

    public Class getDataType() {
        return this.dataType;
    }

    public String getDefaultValue() {
    }

    public Field getField() {
    }

    public String getFieldName() {
    }

    public Method getGet() {
    }

    public Method getSet() {
        return this.set;
    }

    public Object getValue(Object object0) {
        if(object0 != null) {
            try {
                return this.get == null ? this.field.get(object0) : this.get.invoke(object0);
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                illegalArgumentException0.printStackTrace();
                return null;
            }
            catch(IllegalAccessException illegalAccessException0) {
            }
            catch(InvocationTargetException invocationTargetException0) {
                invocationTargetException0.printStackTrace();
                return null;
            }
            illegalAccessException0.printStackTrace();
            return null;
        }
        return null;
    }

    public void setColumn(String s) {
    }

    public void setDataType(Class class0) {
    }

    public void setDefaultValue(String s) {
    }

    public void setField(Field field0) {
    }

    public void setFieldName(String s) {
    }

    public void setGet(Method method0) {
    }

    public void setSet(Method method0) {
    }

    public void setValue(Object object0, Cursor cursor0, int v) {
    }

    public void setValue(Object object0, Object object1) {
    }

    private static Date stringToDateTime(String s) {
    }
}

