package org.greenrobot.greendao.identityscope;

public interface IdentityScope {
    void clear();

    boolean detach(Object arg1, Object arg2);

    Object get(Object arg1);

    Object getNoLock(Object arg1);

    void lock();

    void put(Object arg1, Object arg2);

    void putNoLock(Object arg1, Object arg2);

    void remove(Iterable arg1);

    void remove(Object arg1);

    void reserveRoom(int arg1);

    void unlock();
}

