package org.greenrobot.greendao;

import android.database.SQLException;

public class DaoException extends SQLException {
    private static final long serialVersionUID;

    public DaoException() {
    }

    public DaoException(String s) {
    }

    public DaoException(String s, Throwable throwable0) {
    }

    public DaoException(Throwable throwable0) {
        this.safeInitCause(throwable0);
    }

    protected void safeInitCause(Throwable throwable0) {
        try {
            this.initCause(throwable0);
        }
        catch(Throwable throwable1) {
            DaoLog.e("Could not set initial cause", throwable1);
            DaoLog.e("Initial cause is:", throwable0);
        }
    }
}

