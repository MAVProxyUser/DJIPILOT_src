package org.greenrobot.greendao.async;

import org.greenrobot.greendao.DaoException;

public class AsyncDaoException extends DaoException {
    private final AsyncOperation failedOperation;
    private static final long serialVersionUID;

    public AsyncDaoException(AsyncOperation asyncOperation0, Throwable throwable0) {
        super(throwable0);
        this.failedOperation = asyncOperation0;
    }

    public AsyncOperation getFailedOperation() {
        return this.failedOperation;
    }
}

