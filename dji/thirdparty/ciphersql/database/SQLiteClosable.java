package dji.thirdparty.ciphersql.database;

public abstract class SQLiteClosable {
    private Object mLock;
    private int mReferenceCount;

    public SQLiteClosable() {
        this.mReferenceCount = 1;
        this.mLock = new Object();
    }

    public void acquireReference() {
    }

    private String getObjInfo() {
    }

    protected abstract void onAllReferencesReleased();

    protected void onAllReferencesReleasedFromContainer() {
    }

    public void releaseReference() {
    }

    public void releaseReferenceFromContainer() {
    }
}

