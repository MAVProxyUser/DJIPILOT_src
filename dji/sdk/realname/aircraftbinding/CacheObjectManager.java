package dji.sdk.realname.aircraftbinding;

import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import dji.common.realname.AircraftBindingState;
import dji.midware.encryption.util.AES256Encryption;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.sdk.sdkmanager.DJISDKManager;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;

public class CacheObjectManager {
    static class SingletonHolder {
        private static final CacheObjectManager lJZ;

        static {
            SingletonHolder.lJZ = new CacheObjectManager(null);
        }

        static CacheObjectManager dPV() {
        }
    }

    private static final String exc;
    private Map lJV;
    private static final String lJW;
    private static final int lJX;
    private Lock lock;

    private CacheObjectManager() {
    }

    CacheObjectManager(dji.sdk.realname.aircraftbinding.CacheObjectManager.1 cacheObjectManager$10) {
    }

    protected CachedObject Ax(String s) {
    }

    protected boolean Ay(String s) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CachedObject cachedObject0) {
    }

    private LinkedHashMap dPS() {
        LinkedHashMap linkedHashMap0;
        this.lock.lock();
        try {
            String s = this.wL(DjiSharedPreferencesManager.Wwwwwww(DJISDKManager.getInstance().getContext(), "KEY_STORE_SN", ""));
            if(!TextUtils.isEmpty(s)) {
                Type type0 = new TypeToken() {
                    final CacheObjectManager lJY;

                }.getType();
                linkedHashMap0 = (LinkedHashMap)new GsonBuilder().enableComplexMapKeySerialization().setPrettyPrinting().setDateFormat("yyyy-MM-dd HH:mm:ss").create().fromJson(s, type0);
                this.lJV = linkedHashMap0;
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
    label_10:
        this.lock.unlock();
        return linkedHashMap0;
    label_12:
        this.lock.unlock();
        return null;
    }

    protected boolean dPT() {
        boolean z;
        this.lock.lock();
        try {
            z = false;
            if(this.lJV != null) {
                Iterator iterator0 = this.lJV.values().iterator();
                while(true) {
                label_4:
                    if(!iterator0.hasNext()) {
                        break;
                    }
                    Object object0 = iterator0.next();
                    CachedObject cachedObject0 = (CachedObject)object0;
                    if(cachedObject0.aircraftBindingState == AircraftBindingState.BOUND) {
                        goto label_4;
                    }
                    cachedObject0.syncState = CacheObjectSyncState.SYNC_NEEDED;
                    z = true;
                }
            }
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        this.lock.unlock();
        return z;
    }

    protected List dPU() {
    }

    public static CacheObjectManager getInstance() {
    }

    protected void save() {
    }

    private String wK(String s) {
    }

    private String wL(String s) {
        try {
            return new String(AES256Encryption.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Base64.decode(s, 2), "dzHSbKGPd$jMAS!r3K9E5SLfHaOISKa9"));
        }
        catch(Exception unused_ex) {
            return "";
        }
    }
}

