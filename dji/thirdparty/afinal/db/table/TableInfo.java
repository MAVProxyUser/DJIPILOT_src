package dji.thirdparty.afinal.db.table;

import java.util.HashMap;

public class TableInfo {
    private boolean checkDatabese;
    private String className;
    private Id id;
    public final HashMap manyToOneMap;
    public final HashMap oneToManyMap;
    public final HashMap propertyMap;
    private static final HashMap tableInfoMap;
    private String tableName;

    static {
    }

    public static TableInfo get(Class class0) {
    }

    public static TableInfo get(String s) {
        try {
            return TableInfo.get(Class.forName(s));
        }
        catch(ClassNotFoundException classNotFoundException0) {
            classNotFoundException0.printStackTrace();
            return null;
        }
    }

    public String getClassName() {
    }

    public Id getId() {
    }

    public static HashMap getTableInfoMap() {
    }

    public String getTableName() {
    }

    public boolean isCheckDatabese() {
    }

    public static void resetCheckState(Class class0) {
    }

    public void setCheckDatabese(boolean z) {
    }

    public void setClassName(String s) {
    }

    public void setId(Id id0) {
    }

    public void setTableName(String s) {
    }
}

