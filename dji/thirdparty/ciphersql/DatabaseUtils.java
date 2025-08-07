package dji.thirdparty.ciphersql;

import android.content.ContentValues;
import android.content.OperationApplicationException;
import android.database.CursorWindow;
import android.os.Parcel;
import dji.thirdparty.ciphersql.database.SQLiteDatabase;
import dji.thirdparty.ciphersql.database.SQLiteException;
import dji.thirdparty.ciphersql.database.SQLiteProgram;
import dji.thirdparty.ciphersql.database.SQLiteStatement;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.text.Collator;
import java.util.HashMap;

public class DatabaseUtils {
    public static class InsertHelper {
        public static final int TABLE_INFO_PRAGMA_COLUMNNAME_INDEX;
        public static final int TABLE_INFO_PRAGMA_DEFAULT_INDEX;
        private HashMap mColumns;
        private final SQLiteDatabase mDb;
        private String mInsertSQL;
        private SQLiteStatement mInsertStatement;
        private SQLiteStatement mPreparedStatement;
        private SQLiteStatement mReplaceStatement;
        private final String mTableName;

        public InsertHelper(SQLiteDatabase sQLiteDatabase0, String s) {
            this.mInsertSQL = null;
            this.mInsertStatement = null;
            this.mReplaceStatement = null;
            this.mPreparedStatement = null;
            this.mDb = sQLiteDatabase0;
            this.mTableName = s;
        }

        public void bind(int v, double f) {
        }

        public void bind(int v, float f) {
        }

        public void bind(int v, int v1) {
        }

        public void bind(int v, long v1) {
        }

        public void bind(int v, String s) {
        }

        public void bind(int v, boolean z) {
            this.mPreparedStatement.bindLong(v, (z ? 1L : 0L));
        }

        public void bind(int v, byte[] arr_b) {
        }

        public void bindNull(int v) {
        }

        private void buildSQL() throws SQLException {
            int v;
            StringBuilder stringBuilder0 = new StringBuilder(0x80);
            stringBuilder0.append("INSERT INTO ");
            stringBuilder0.append(this.mTableName);
            stringBuilder0.append(" (");
            StringBuilder stringBuilder1 = new StringBuilder(0x80);
            stringBuilder1.append("VALUES (");
            Cursor cursor0 = null;
            try {
                cursor0 = this.mDb.rawQuery("PRAGMA table_info(" + this.mTableName + ")", null);
                this.mColumns = new HashMap(cursor0.getCount());
                v = 1;
                while(true) {
                label_10:
                    if(!cursor0.moveToNext()) {
                        goto label_40;
                    }
                    String s = cursor0.getString(1);
                    String s1 = cursor0.getString(4);
                    this.mColumns.put(s, Integer.valueOf(v));
                    stringBuilder0.append("\'");
                    stringBuilder0.append(s);
                    stringBuilder0.append("\'");
                    if(s1 == null) {
                        stringBuilder1.append("?");
                    }
                    else {
                        stringBuilder1.append("COALESCE(?, ");
                        stringBuilder1.append(s1);
                        stringBuilder1.append(")");
                    }
                    int v1 = cursor0.getCount();
                    String s2 = ", ";
                    String s3 = v == v1 ? ") " : ", ";
                    stringBuilder0.append(s3);
                    if(v == cursor0.getCount()) {
                        s2 = ");";
                    }
                    stringBuilder1.append(s2);
                    break;
                }
            }
            catch(Throwable throwable0) {
                if(cursor0 != null) {
                    cursor0.close();
                }
                throw throwable0;
            }
            ++v;
            goto label_10;
        label_40:
            if(cursor0 != null) {
                cursor0.close();
            }
            stringBuilder0.append(stringBuilder1);
            this.mInsertSQL = stringBuilder0.toString();
        }

        public void close() {
            SQLiteStatement sQLiteStatement0 = this.mInsertStatement;
            if(sQLiteStatement0 != null) {
                sQLiteStatement0.close();
                this.mInsertStatement = null;
            }
            SQLiteStatement sQLiteStatement1 = this.mReplaceStatement;
            if(sQLiteStatement1 != null) {
                sQLiteStatement1.close();
                this.mReplaceStatement = null;
            }
            this.mInsertSQL = null;
            this.mColumns = null;
        }

        public long execute() {
        }

        public int getColumnIndex(String s) {
            this.getStatement(false);
            Integer integer0 = (Integer)this.mColumns.get(s);
            if(integer0 != null) {
                return (int)integer0;
            }
            throw new IllegalArgumentException("column \'" + s + "\' is invalid");
        }

        private SQLiteStatement getStatement(boolean z) throws SQLException {
        }

        public long insert(ContentValues contentValues0) {
        }

        private long insertInternal(ContentValues contentValues0, boolean z) {
        }

        public void prepareForInsert() {
        }

        public void prepareForReplace() {
        }

        public long replace(ContentValues contentValues0) {
        }
    }

    private static final boolean DEBUG;
    private static final char[] HEX_DIGITS_LOWER;
    private static final boolean LOCAL_LOGV;
    private static final String TAG;
    private static final String[] countProjection;
    private static Collator mColl;

    static {
    }

    public static void appendEscapedSQLString(StringBuilder stringBuilder0, String s) {
    }

    public static final void appendValueToSql(StringBuilder stringBuilder0, Object object0) {
    }

    public static void bindObjectToProgram(SQLiteProgram sQLiteProgram0, int v, Object object0) {
    }

    public static String concatenateWhere(String s, String s1) {
    }

    public static void cursorDoubleToContentValues(Cursor cursor0, String s, ContentValues contentValues0, String s1) {
    }

    public static void cursorDoubleToContentValuesIfPresent(Cursor cursor0, ContentValues contentValues0, String s) {
    }

    public static void cursorDoubleToCursorValues(Cursor cursor0, String s, ContentValues contentValues0) {
    }

    public static void cursorFillWindow(Cursor cursor0, int v, CursorWindow cursorWindow0) {
    }

    public static void cursorFloatToContentValuesIfPresent(Cursor cursor0, ContentValues contentValues0, String s) {
        int v = cursor0.getColumnIndexOrThrow(s);
        if(!cursor0.isNull(v)) {
            contentValues0.put(s, Float.valueOf(cursor0.getFloat(v)));
        }
    }

    public static void cursorIntToContentValues(Cursor cursor0, String s, ContentValues contentValues0) {
    }

    public static void cursorIntToContentValues(Cursor cursor0, String s, ContentValues contentValues0, String s1) {
    }

    public static void cursorIntToContentValuesIfPresent(Cursor cursor0, ContentValues contentValues0, String s) {
    }

    public static void cursorLongToContentValues(Cursor cursor0, String s, ContentValues contentValues0) {
        DatabaseUtils.cursorLongToContentValues(cursor0, s, contentValues0, s);
    }

    public static void cursorLongToContentValues(Cursor cursor0, String s, ContentValues contentValues0, String s1) {
    }

    public static void cursorLongToContentValuesIfPresent(Cursor cursor0, ContentValues contentValues0, String s) {
    }

    public static void cursorRowToContentValues(Cursor cursor0, ContentValues contentValues0) {
    }

    public static void cursorShortToContentValuesIfPresent(Cursor cursor0, ContentValues contentValues0, String s) {
    }

    public static void cursorStringToContentValues(Cursor cursor0, String s, ContentValues contentValues0) {
    }

    public static void cursorStringToContentValues(Cursor cursor0, String s, ContentValues contentValues0, String s1) {
    }

    public static void cursorStringToContentValuesIfPresent(Cursor cursor0, ContentValues contentValues0, String s) {
    }

    public static void cursorStringToInsertHelper(Cursor cursor0, String s, InsertHelper databaseUtils$InsertHelper0, int v) {
    }

    public static void dumpCurrentRow(Cursor cursor0) {
    }

    public static void dumpCurrentRow(Cursor cursor0, PrintStream printStream0) {
        String s;
        String[] arr_s = cursor0.getColumnNames();
        printStream0.println("" + cursor0.getPosition() + " {");
        for(int v = 0; v < arr_s.length; ++v) {
            try {
                s = cursor0.getString(v);
            }
            catch(SQLiteException unused_ex) {
                s = "<unprintable>";
            }
            printStream0.println("   " + arr_s[v] + '=' + s);
        }
        printStream0.println("}");
    }

    public static void dumpCurrentRow(Cursor cursor0, StringBuilder stringBuilder0) {
    }

    public static String dumpCurrentRowToString(Cursor cursor0) {
    }

    public static void dumpCursor(Cursor cursor0) {
        DatabaseUtils.dumpCursor(cursor0, System.out);
    }

    public static void dumpCursor(Cursor cursor0, PrintStream printStream0) {
        printStream0.println(">>>>> Dumping cursor " + cursor0);
        if(cursor0 != null) {
            int v = cursor0.getPosition();
            cursor0.moveToPosition(-1);
            while(cursor0.moveToNext()) {
                DatabaseUtils.dumpCurrentRow(cursor0, printStream0);
            }
            cursor0.moveToPosition(v);
        }
        printStream0.println("<<<<<");
    }

    public static void dumpCursor(Cursor cursor0, StringBuilder stringBuilder0) {
    }

    public static String dumpCursorToString(Cursor cursor0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        DatabaseUtils.dumpCursor(cursor0, stringBuilder0);
        return stringBuilder0.toString();
    }

    private static char[] encodeHex(byte[] arr_b, char[] arr_c) {
    }

    public static String getCollationKey(String s) {
    }

    private static byte[] getCollationKeyInBytes(String s) {
    }

    public static String getHexCollationKey(String s) {
    }

    private static int getKeyLen(byte[] arr_b) {
    }

    public static int getTypeOfObject(Object object0) {
    }

    public static long longForQuery(SQLiteDatabase sQLiteDatabase0, String s, String[] arr_s) {
    }

    public static long longForQuery(SQLiteStatement sQLiteStatement0, String[] arr_s) {
    }

    public static long queryNumEntries(SQLiteDatabase sQLiteDatabase0, String s) {
        long v;
        Cursor cursor0 = sQLiteDatabase0.query(s, DatabaseUtils.countProjection, null, null, null, null, null);
        try {
            cursor0.moveToFirst();
            v = cursor0.getLong(0);
        }
        catch(Throwable throwable0) {
            cursor0.close();
            throw throwable0;
        }
        cursor0.close();
        return v;
    }

    public static final void readExceptionFromParcel(Parcel parcel0) {
        int v = parcel0.readInt();
        if(v == 0) {
            return;
        }
        DatabaseUtils.readExceptionFromParcel(parcel0, parcel0.readString(), v);
    }

    private static final void readExceptionFromParcel(Parcel parcel0, String s, int v) {
    }

    public static void readExceptionWithFileNotFoundExceptionFromParcel(Parcel parcel0) throws FileNotFoundException {
    }

    public static void readExceptionWithOperationApplicationExceptionFromParcel(Parcel parcel0) throws OperationApplicationException {
    }

    public static String sqlEscapeString(String s) {
    }

    public static String stringForQuery(SQLiteDatabase sQLiteDatabase0, String s, String[] arr_s) {
        String s1;
        SQLiteStatement sQLiteStatement0 = sQLiteDatabase0.compileStatement(s);
        try {
            s1 = DatabaseUtils.stringForQuery(sQLiteStatement0, arr_s);
        }
        catch(Throwable throwable0) {
            sQLiteStatement0.close();
            throw throwable0;
        }
        sQLiteStatement0.close();
        return s1;
    }

    public static String stringForQuery(SQLiteStatement sQLiteStatement0, String[] arr_s) {
    }

    public static final void writeExceptionToParcel(Parcel parcel0, Exception exception0) {
    }
}

