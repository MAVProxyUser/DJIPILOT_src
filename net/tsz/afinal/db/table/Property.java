package net.tsz.afinal.db.table;

import java.lang.reflect.Field;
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
    }

    public String getDefaultValue() {
    }

    public Field getField() {
        return this.field;
    }

    public String getFieldName() {
    }

    public Method getGet() {
        return this.get;
    }

    public Method getSet() {
    }

    public Object getValue(Object object0) {
    }

    public void setColumn(String s) {
    }

    public void setDataType(Class class0) {
        this.dataType = class0;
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
        this.set = method0;
    }

    public void setValue(Object object0, Object object1) {
    }

    private static Date stringToDateTime(String s) {
    }
}

