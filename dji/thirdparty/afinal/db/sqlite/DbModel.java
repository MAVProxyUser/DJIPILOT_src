package dji.thirdparty.afinal.db.sqlite;

import java.util.HashMap;

public class DbModel {
    private HashMap dataMap;

    public Object get(String s) {
    }

    public boolean getBoolean(String s) {
    }

    public HashMap getDataMap() {
    }

    public double getDouble(String s) {
    }

    public float getFloat(String s) {
    }

    public int getInt(String s) {
        return (int)Integer.valueOf(this.getString(s));
    }

    public long getLong(String s) {
    }

    public String getString(String s) {
    }

    public void set(String s, Object object0) {
    }
}

