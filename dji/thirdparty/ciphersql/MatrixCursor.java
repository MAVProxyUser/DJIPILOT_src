package dji.thirdparty.ciphersql;

import java.util.ArrayList;

public class MatrixCursor extends AbstractCursor {
    public class RowBuilder {
        private final int endIndex;
        private int index;

        RowBuilder(MatrixCursor matrixCursor0, int v, int v1) {
        }

        public RowBuilder add(Object object0) {
        }
    }

    private final int columnCount;
    private final String[] columnNames;
    private Object[] data;
    private int rowCount;

    public MatrixCursor(String[] arr_s) {
    }

    public MatrixCursor(String[] arr_s, int v) {
    }

    static Object[] access$000(MatrixCursor matrixCursor0) {
    }

    private void addRow(ArrayList arrayList0, int v) {
    }

    public void addRow(Iterable iterable0) {
    }

    public void addRow(Object[] arr_object) {
    }

    private void ensureCapacity(int v) {
    }

    private Object get(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public String[] getColumnNames() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public int getCount() {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public double getDouble(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public float getFloat(int v) {
        Object object0 = this.get(v);
        if(object0 == null) {
            return 0.0f;
        }
        return (object0 instanceof Number) ? ((Number)object0).floatValue() : Float.parseFloat(object0.toString());
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public int getInt(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public long getLong(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public short getShort(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public String getString(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public int getType(int v) {
    }

    @Override  // dji.thirdparty.ciphersql.AbstractCursor
    public boolean isNull(int v) {
        return this.get(v) == null;
    }

    public RowBuilder newRow() {
    }
}

