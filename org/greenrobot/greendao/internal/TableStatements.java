package org.greenrobot.greendao.internal;

import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;

public class TableStatements {
    private final String[] allColumns;
    private DatabaseStatement countStatement;
    private final Database db;
    private DatabaseStatement deleteStatement;
    private DatabaseStatement insertOrReplaceStatement;
    private DatabaseStatement insertStatement;
    private final String[] pkColumns;
    private volatile String selectAll;
    private volatile String selectByKey;
    private volatile String selectByRowId;
    private volatile String selectKeys;
    private final String tablename;
    private DatabaseStatement updateStatement;

    public TableStatements(Database database0, String s, String[] arr_s, String[] arr_s1) {
    }

    public DatabaseStatement getCountStatement() {
    }

    public DatabaseStatement getDeleteStatement() {
    }

    public DatabaseStatement getInsertOrReplaceStatement() {
    }

    public DatabaseStatement getInsertStatement() {
    }

    public String getSelectAll() {
    }

    public String getSelectByKey() {
    }

    public String getSelectByRowId() {
    }

    public String getSelectKeys() {
    }

    public DatabaseStatement getUpdateStatement() {
    }
}

