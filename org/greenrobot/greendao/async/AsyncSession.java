package org.greenrobot.greendao.async;

import java.util.concurrent.Callable;
import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.query.Query;

public class AsyncSession {
    private final AbstractDaoSession daoSession;
    private final AsyncOperationExecutor executor;
    private int sessionFlags;

    public AsyncSession(AbstractDaoSession abstractDaoSession0) {
        this.daoSession = abstractDaoSession0;
        this.executor = new AsyncOperationExecutor();
    }

    public AsyncOperation callInTx(Callable callable0) {
    }

    public AsyncOperation callInTx(Callable callable0, int v) {
        return this.enqueueDatabaseOperation(OperationType.TransactionCallable, callable0, v);
    }

    public AsyncOperation count(Class class0) {
    }

    public AsyncOperation count(Class class0, int v) {
    }

    public AsyncOperation delete(Object object0) {
        return this.delete(object0, 0);
    }

    public AsyncOperation delete(Object object0, int v) {
        return this.enqueueEntityOperation(OperationType.Delete, object0, v);
    }

    public AsyncOperation deleteAll(Class class0) {
    }

    public AsyncOperation deleteAll(Class class0, int v) {
        return this.enqueEntityOperation(OperationType.DeleteAll, class0, null, v);
    }

    public AsyncOperation deleteByKey(Object object0) {
    }

    public AsyncOperation deleteByKey(Object object0, int v) {
    }

    public AsyncOperation deleteInTx(Class class0, int v, Object[] arr_object) {
    }

    public AsyncOperation deleteInTx(Class class0, Iterable iterable0) {
    }

    public AsyncOperation deleteInTx(Class class0, Iterable iterable0, int v) {
    }

    public AsyncOperation deleteInTx(Class class0, Object[] arr_object) {
        return this.deleteInTx(class0, 0, arr_object);
    }

    private AsyncOperation enqueEntityOperation(OperationType asyncOperation$OperationType0, Class class0, Object object0, int v) {
    }

    private AsyncOperation enqueueDatabaseOperation(OperationType asyncOperation$OperationType0, Object object0, int v) {
        AsyncOperation asyncOperation0 = new AsyncOperation(asyncOperation$OperationType0, null, this.daoSession.getDatabase(), object0, v | this.sessionFlags);
        this.executor.enqueue(asyncOperation0);
        return asyncOperation0;
    }

    private AsyncOperation enqueueEntityOperation(OperationType asyncOperation$OperationType0, Object object0, int v) {
        return this.enqueEntityOperation(asyncOperation$OperationType0, object0.getClass(), object0, v);
    }

    public AsyncOperationListener getListener() {
    }

    public AsyncOperationListener getListenerMainThread() {
        return this.executor.getListenerMainThread();
    }

    public int getMaxOperationCountToMerge() {
    }

    public int getSessionFlags() {
    }

    public int getWaitForMergeMillis() {
    }

    public AsyncOperation insert(Object object0) {
    }

    public AsyncOperation insert(Object object0, int v) {
        return this.enqueueEntityOperation(OperationType.Insert, object0, v);
    }

    public AsyncOperation insertInTx(Class class0, int v, Object[] arr_object) {
    }

    public AsyncOperation insertInTx(Class class0, Iterable iterable0) {
    }

    public AsyncOperation insertInTx(Class class0, Iterable iterable0, int v) {
    }

    public AsyncOperation insertInTx(Class class0, Object[] arr_object) {
    }

    public AsyncOperation insertOrReplace(Object object0) {
    }

    public AsyncOperation insertOrReplace(Object object0, int v) {
        return this.enqueueEntityOperation(OperationType.InsertOrReplace, object0, v);
    }

    public AsyncOperation insertOrReplaceInTx(Class class0, int v, Object[] arr_object) {
    }

    public AsyncOperation insertOrReplaceInTx(Class class0, Iterable iterable0) {
    }

    public AsyncOperation insertOrReplaceInTx(Class class0, Iterable iterable0, int v) {
    }

    public AsyncOperation insertOrReplaceInTx(Class class0, Object[] arr_object) {
        return this.insertOrReplaceInTx(class0, 0, arr_object);
    }

    public boolean isCompleted() {
        return this.executor.isCompleted();
    }

    public AsyncOperation load(Class class0, Object object0) {
    }

    public AsyncOperation load(Class class0, Object object0, int v) {
    }

    public AsyncOperation loadAll(Class class0) {
    }

    public AsyncOperation loadAll(Class class0, int v) {
    }

    public AsyncOperation queryList(Query query0) {
    }

    public AsyncOperation queryList(Query query0, int v) {
    }

    public AsyncOperation queryUnique(Query query0) {
    }

    public AsyncOperation queryUnique(Query query0, int v) {
    }

    public AsyncOperation refresh(Object object0) {
    }

    public AsyncOperation refresh(Object object0, int v) {
    }

    public AsyncOperation runInTx(Runnable runnable0) {
        return this.runInTx(runnable0, 0);
    }

    public AsyncOperation runInTx(Runnable runnable0, int v) {
    }

    public void setListener(AsyncOperationListener asyncOperationListener0) {
    }

    public void setListenerMainThread(AsyncOperationListener asyncOperationListener0) {
        this.executor.setListenerMainThread(asyncOperationListener0);
    }

    public void setMaxOperationCountToMerge(int v) {
    }

    public void setSessionFlags(int v) {
    }

    public void setWaitForMergeMillis(int v) {
    }

    public AsyncOperation update(Object object0) {
    }

    public AsyncOperation update(Object object0, int v) {
    }

    public AsyncOperation updateInTx(Class class0, int v, Object[] arr_object) {
    }

    public AsyncOperation updateInTx(Class class0, Iterable iterable0) {
        return this.updateInTx(class0, iterable0, 0);
    }

    public AsyncOperation updateInTx(Class class0, Iterable iterable0, int v) {
    }

    public AsyncOperation updateInTx(Class class0, Object[] arr_object) {
    }

    public void waitForCompletion() {
    }

    public boolean waitForCompletion(int v) {
    }
}

