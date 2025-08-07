package dji.thirdparty.afinal.db.sqlite;

import android.text.TextUtils;
import dji.thirdparty.afinal.db.table.Id;
import dji.thirdparty.afinal.db.table.KeyValue;
import dji.thirdparty.afinal.db.table.ManyToOne;
import dji.thirdparty.afinal.db.table.Property;
import dji.thirdparty.afinal.db.table.TableInfo;
import java.util.List;

public class SqlBuilder {
    public static SqlInfo buildDeleteSql(Class class0, Object object0) {
    }

    public static SqlInfo buildDeleteSql(Object object0) {
    }

    public static String buildDeleteSql(Class class0, String s) {
    }

    public static SqlInfo buildInsertSql(Object object0) {
        List list0 = SqlBuilder.getSaveKeyValueListByEntity(object0);
        StringBuffer stringBuffer0 = new StringBuffer();
        if(list0 != null && list0.size() > 0) {
            SqlInfo sqlInfo0 = new SqlInfo();
            stringBuffer0.append("INSERT INTO ");
            stringBuffer0.append(TableInfo.get(object0.getClass()).getTableName());
            stringBuffer0.append(" (");
            for(Object object1: list0) {
                stringBuffer0.append(((KeyValue)object1).getKey());
                stringBuffer0.append(",");
                sqlInfo0.addValue(((KeyValue)object1).getValue());
            }
            stringBuffer0.deleteCharAt(stringBuffer0.length() - 1);
            stringBuffer0.append(") VALUES ( ");
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                stringBuffer0.append("?,");
            }
            stringBuffer0.deleteCharAt(stringBuffer0.length() - 1);
            stringBuffer0.append(")");
            sqlInfo0.setSql(stringBuffer0.toString());
            return sqlInfo0;
        }
        return null;
    }

    public static String buildInsertSqlNoValue(Object object0) {
    }

    public static String buildInsertSqlNoValueWithId(Object object0, String s) {
    }

    public static String getCreatTableSQL(Class class0) {
        TableInfo tableInfo0 = TableInfo.get(class0);
        Id id0 = tableInfo0.getId();
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append("CREATE TABLE IF NOT EXISTS ");
        stringBuffer0.append(tableInfo0.getTableName());
        stringBuffer0.append(" ( ");
        Class class1 = id0.getDataType();
        if(class1 != Integer.TYPE && class1 != Integer.class && class1 != Long.TYPE && class1 != Long.class) {
            stringBuffer0.append(id0.getColumn());
            stringBuffer0.append(" TEXT PRIMARY KEY,");
        }
        else {
            stringBuffer0.append(id0.getColumn());
            stringBuffer0.append(" INTEGER PRIMARY KEY AUTOINCREMENT,");
        }
        for(Object object0: tableInfo0.propertyMap.values()) {
            stringBuffer0.append(((Property)object0).getColumn());
            Class class2 = ((Property)object0).getDataType();
            if(class2 == Integer.TYPE || class2 == Integer.class || class2 == Long.TYPE || class2 == Long.class) {
                stringBuffer0.append(" INTEGER");
            }
            else if(class2 == Float.TYPE || class2 == Float.class || class2 == Double.TYPE || class2 == Double.class) {
                stringBuffer0.append(" REAL");
            }
            else if(class2 == Boolean.TYPE || class2 == Boolean.class) {
                stringBuffer0.append(" NUMERIC");
            }
            stringBuffer0.append(",");
        }
        for(Object object1: tableInfo0.manyToOneMap.values()) {
            stringBuffer0.append(((ManyToOne)object1).getColumn());
            stringBuffer0.append(" INTEGER");
            stringBuffer0.append(",");
        }
        stringBuffer0.deleteCharAt(stringBuffer0.length() - 1);
        stringBuffer0.append(" )");
        return stringBuffer0.toString();
    }

    private static String getDeleteSqlBytableName(String s) {
    }

    private static String getPropertyStrSql(String s, Object object0) {
    }

    public static String[] getSaveKeyValueArrayByEntity(TableInfo tableInfo0, Object object0) {
    }

    public static String[] getSaveKeyValueArrayByEntityWithId(TableInfo tableInfo0, Object object0, String s, String s1) {
    }

    public static List getSaveKeyValueListByEntity(Object object0) {
    }

    public static List getSaveKeyValueListByEntityWithId(Object object0) {
    }

    public static String getSelectSQL(Class class0) {
        return SqlBuilder.getSelectSqlByTableName(TableInfo.get(class0).getTableName());
    }

    public static String getSelectSQL(Class class0, Object object0) {
        TableInfo tableInfo0 = TableInfo.get(class0);
        return "SELECT * FROM " + tableInfo0.getTableName() + " WHERE " + SqlBuilder.getPropertyStrSql(tableInfo0.getId().getColumn(), object0);
    }

    public static String getSelectSQLByWhere(Class class0, String s) {
        StringBuffer stringBuffer0 = new StringBuffer(SqlBuilder.getSelectSqlByTableName(TableInfo.get(class0).getTableName()));
        if(!TextUtils.isEmpty(s)) {
            stringBuffer0.append(" WHERE ");
            stringBuffer0.append(s);
        }
        return stringBuffer0.toString();
    }

    public static SqlInfo getSelectSqlAsSqlInfo(Class class0, Object object0) {
    }

    private static String getSelectSqlByTableName(String s) {
        return "SELECT * FROM " + s;
    }

    public static SqlInfo getUpdateSqlAsSqlInfo(Object object0) {
    }

    public static SqlInfo getUpdateSqlAsSqlInfo(Object object0, String s) {
    }

    private static KeyValue manyToOne2KeyValue(ManyToOne manyToOne0, Object object0) {
    }

    private static KeyValue property2KeyValue(Property property0, Object object0) {
    }
}

