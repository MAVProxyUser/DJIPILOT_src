package net.tsz.afinal.db.table;

import java.util.HashMap;

public class TableInfo {
    private boolean checkDatabese;
    private String className;
    public final HashMap manyToOneMap;
    private Id nJV;
    public final HashMap oneToManyMap;
    public final HashMap propertyMap;
    private static final HashMap tableInfoMap;
    private String tableName;

    static {
    }

    public static TableInfo EE(String s) {
        try {
            return TableInfo.Illl(Class.forName(s));
        }
        catch(ClassNotFoundException classNotFoundException0) {
            classNotFoundException0.printStackTrace();
            return null;
        }
    }

    public static TableInfo Illl(Class class0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Id id0) {
        this.nJV = id0;
    }

    public Id ewI() {
        return this.nJV;
    }

    public String getClassName() {
    }

    public String getTableName() {
    }

    public boolean isCheckDatabese() {
    }

    public void setCheckDatabese(boolean z) {
        this.checkDatabese = z;
    }

    public void setClassName(String s) {
        this.className = s;
    }

    public void setTableName(String s) {
    }
}

