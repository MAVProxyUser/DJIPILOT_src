package net.tsz.afinal.db.sqlite;

import android.text.TextUtils;
import java.util.List;
import net.tsz.afinal.db.table.Id;
import net.tsz.afinal.db.table.KeyValue;
import net.tsz.afinal.db.table.ManyToOne;
import net.tsz.afinal.db.table.Property;
import net.tsz.afinal.db.table.TableInfo;
import net.tsz.afinal.exception.DbException;

public class SqlBuilder {
    public static SqlInfo Wwwwwwwwwww(Object object0, String s) {
    }

    public static SqlInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Object object0) {
    }

    public static SqlInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Object object0) {
    }

    private static KeyValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManyToOne manyToOne0, Object object0) {
    }

    private static KeyValue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Property property0, Object object0) {
    }

    public static String buildDeleteSql(Class class0, String s) {
        StringBuffer stringBuffer0 = new StringBuffer(SqlBuilder.getDeleteSqlBytableName(TableInfo.Illl(class0).getTableName()));
        if(!TextUtils.isEmpty(s)) {
            stringBuffer0.append(" WHERE ");
            stringBuffer0.append(s);
        }
        return stringBuffer0.toString();
    }

    public static String getCreatTableSQL(Class class0) {
    }

    private static String getDeleteSqlBytableName(String s) {
    }

    private static String getPropertyStrSql(String s, Object object0) {
    }

    public static List getSaveKeyValueListByEntity(Object object0) {
    }

    public static String getSelectSQL(Class class0) {
    }

    public static String getSelectSQL(Class class0, Object object0) {
    }

    public static String getSelectSQLByWhere(Class class0, String s) {
    }

    private static String getSelectSqlByTableName(String s) {
    }

    public static SqlInfo hp(Object object0) {
    }

    public static SqlInfo hq(Object object0) {
        TableInfo tableInfo0 = TableInfo.Illl(object0.getClass());
        Id id0 = tableInfo0.ewI();
        Object object1 = id0.getValue(object0);
        if(object1 != null) {
            SqlInfo sqlInfo0 = new SqlInfo();
            sqlInfo0.setSql("DELETE FROM " + tableInfo0.getTableName() + " WHERE " + id0.getColumn() + "=?");
            sqlInfo0.addValue(object1);
            return sqlInfo0;
        }
        throw new DbException("getDeleteSQL:" + object0.getClass() + " id value is null");
    }

    public static SqlInfo hr(Object object0) {
    }
}

