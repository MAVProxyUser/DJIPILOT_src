package org.greenrobot.greendao.test;

import android.app.Application;
import android.test.AndroidTestCase;
import java.util.Random;
import org.greenrobot.greendao.database.Database;

public abstract class DbTest extends AndroidTestCase {
    public static final String DB_NAME;
    private Application application;
    protected Database db;
    protected final boolean inMemory;
    protected final Random random;

    public DbTest() {
        this(true);
    }

    public DbTest(boolean z) {
        this.inMemory = z;
        this.random = new Random();
    }

    public Application createApplication(Class class0) {
    }

    protected Database createDatabase() {
    }

    public Application getApplication() {
        DbTest.assertNotNull("Application not yet created", this.application);
        return this.application;
    }

    protected void logTableDump(String s) {
    }

    protected void setUp() throws Exception {
    }

    protected void tearDown() throws Exception {
    }

    public void terminateApplication() {
        DbTest.assertNotNull("Application not yet created", this.application);
        this.application.onTerminate();
        this.application = null;
    }
}

