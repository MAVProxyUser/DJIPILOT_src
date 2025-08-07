package org.greenrobot.greendao.identityscope;

import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

public class IdentityScopeObject implements IdentityScope {
    private final ReentrantLock lock;
    private final HashMap map;

    public IdentityScopeObject() {
        this.map = new HashMap();
        this.lock = new ReentrantLock();
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void clear() {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public boolean detach(Object object0, Object object1) {
        this.lock.lock();
        try {
            if(this.get(object0) == object1 && object1 != null) {
                this.remove(object0);
                goto label_7;
            }
            else {
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
    label_7:
        boolean z = true;
        goto label_11;
    label_9:
        z = false;
    label_11:
        this.lock.unlock();
        return z;
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public Object get(Object object0) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public Object getNoLock(Object object0) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void lock() {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void put(Object object0, Object object1) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void putNoLock(Object object0, Object object1) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void remove(Iterable iterable0) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void remove(Object object0) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void reserveRoom(int v) {
    }

    @Override  // org.greenrobot.greendao.identityscope.IdentityScope
    public void unlock() {
    }
}

