package dji.thirdparty.ciphersql.database;

public interface SQLiteDatabaseHook {
    void postKey(SQLiteDatabase arg1);

    void preKey(SQLiteDatabase arg1);
}

