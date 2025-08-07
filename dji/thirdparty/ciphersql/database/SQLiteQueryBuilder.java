package dji.thirdparty.ciphersql.database;

import android.text.TextUtils;
import dji.thirdparty.ciphersql.Cursor;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class SQLiteQueryBuilder {
    private static final String TAG;
    private boolean mDistinct;
    private CursorFactory mFactory;
    private Map mProjectionMap;
    private boolean mStrictProjectionMap;
    private String mTables;
    private StringBuilder mWhereClause;
    private static final Pattern sLimitPattern;

    static {
    }

    private static void appendClause(StringBuilder stringBuilder0, String s, String s1) {
        if(!TextUtils.isEmpty(s1)) {
            stringBuilder0.append(s);
            stringBuilder0.append(s1);
        }
    }

    private static void appendClauseEscapeClause(StringBuilder stringBuilder0, String s, String s1) {
    }

    public static void appendColumns(StringBuilder stringBuilder0, String[] arr_s) {
    }

    public void appendWhere(CharSequence charSequence0) {
    }

    public void appendWhereEscapeString(String s) {
    }

    public String buildQuery(String[] arr_s, String s, String[] arr_s1, String s1, String s2, String s3, String s4) {
    }

    public static String buildQueryString(boolean z, String s, String[] arr_s, String s1, String s2, String s3, String s4, String s5) {
    }

    public String buildUnionQuery(String[] arr_s, String s, String s1) {
    }

    public String buildUnionSubQuery(String s, String[] arr_s, Set set0, int v, String s1, String s2, String[] arr_s1, String s3, String s4) {
    }

    private String[] computeProjection(String[] arr_s) {
    }

    public String getTables() {
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase0, String[] arr_s, String s, String[] arr_s1, String s1, String s2, String s3) {
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase0, String[] arr_s, String s, String[] arr_s1, String s1, String s2, String s3, String s4) {
    }

    public void setCursorFactory(CursorFactory sQLiteDatabase$CursorFactory0) {
        this.mFactory = sQLiteDatabase$CursorFactory0;
    }

    public void setDistinct(boolean z) {
        this.mDistinct = z;
    }

    public void setProjectionMap(Map map0) {
    }

    public void setStrictProjectionMap(boolean z) {
    }

    public void setTables(String s) {
    }
}

