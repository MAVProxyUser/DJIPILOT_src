package org.greenrobot.greendao.identityscope;

import java.util.concurrent.locks.ReentrantLock;
import org.greenrobot.greendao.internal.LongHashMap;

public class IdentityScopeLong implements IdentityScope {
    private final ReentrantLock lock;
    private final LongHashMap map;

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void clear() {
        this.lock.lock();
        try {
            this.map.clear();
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        this.lock.unlock();
    }

    public boolean detach(Long long0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public boolean detach(Object object0, Object object1) {
    }

    public Object get(Long long0) {
        return this.get2(long0.longValue());
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public Object get(Object object0) {
    }

    public Object get2(long v) {
    }

    public Object get2NoLock(long v) {
    }

    public Object getNoLock(Long long0) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public Object getNoLock(Object object0) {
        return this.getNoLock(((Long)object0));
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void lock() {
    }

    public void put(Long long0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void put(Object object0, Object object1) {
    }

    public void put2(long v, Object object0) {
    }

    public void put2NoLock(long v, Object object0) {
    }

    public void putNoLock(Long long0, Object object0) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void putNoLock(Object object0, Object object1) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void remove(Iterable iterable0) {
    }

    public void remove(Long long0) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void remove(Object object0) {
        this.remove(((Long)object0));
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void reserveRoom(int v) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void unlock() {
    }
}

