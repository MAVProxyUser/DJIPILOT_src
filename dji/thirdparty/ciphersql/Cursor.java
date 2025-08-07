package dji.thirdparty.ciphersql;

public interface Cursor extends android.database.Cursor {
    public static final int FIELD_TYPE_BLOB;
    public static final int FIELD_TYPE_FLOAT;
    public static final int FIELD_TYPE_INTEGER;
    public static final int FIELD_TYPE_NULL;
    public static final int FIELD_TYPE_STRING;

    @Override  // android.database.Cursor
    int getType(int arg1);
}

