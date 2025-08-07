package dji.midware.data.manager.P3;

import dji.midware.data.model.base.DJICommonDataBase;
import dji.midware.link.DJILinkType;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DataBaseCenter {
    static class SingletonHolder {
        private static final DataBaseCenter kgt;

        static {
            SingletonHolder.kgt = new DataBaseCenter(null);
        }

        static DataBaseCenter dpC() {
            return SingletonHolder.kgt;
        }
    }

    private WeakHashMap kgs;
    private ReentrantLock lock;

    private DataBaseCenter() {
    }

    DataBaseCenter(dji.midware.data.manager.P3.DataBaseCenter.1 dataBaseCenter$10) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBase dataBase0) {
    }

    public static DataBaseCenter getInstance() {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    @Subscribe(priority = 100, threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DJILinkType dJILinkType0) {
        this.lock.lock();
        try {
            if(dJILinkType0 != DJILinkType.NON) {
                for(Object object0: this.kgs.keySet()) {
                    DataBase dataBase0 = (DataBase)object0;
                    if(dataBase0 == null || !(dataBase0 instanceof DJICommonDataBase)) {
                        continue;
                    }
                    dataBase0.clear();
                }
            }
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        this.lock.unlock();
    }

    class dji.midware.data.manager.P3.DataBaseCenter.1 {
    }

}

