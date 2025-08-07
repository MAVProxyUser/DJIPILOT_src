package dji.thirdparty.afinal.db.sqlite;

import java.util.LinkedList;

public class SqlInfo {
    private LinkedList bindArgs;
    private String sql;

    public void addValue(Object object0) {
        if(this.bindArgs == null) {
            this.bindArgs = new LinkedList();
        }
        this.bindArgs.add(object0);
    }

    public LinkedList getBindArgs() {
        return this.bindArgs;
    }

    public Object[] getBindArgsAsArray() {
    }

    public String[] getBindArgsAsStringArray() {
    }

    public String getSql() {
        return this.sql;
    }

    public void setBindArgs(LinkedList linkedList0) {
    }

    public void setSql(String s) {
        this.sql = s;
    }
}

