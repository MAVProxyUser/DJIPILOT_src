package com.facebook.stetho.inspector.domstorage;

import android.content.Context;
import android.content.SharedPreferences.OnSharedPreferenceChangeListener;
import android.content.SharedPreferences;
import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.helper.PeerRegistrationListener;
import com.facebook.stetho.inspector.helper.PeersRegisteredListener;
import com.facebook.stetho.inspector.protocol.module.DOMStorage.StorageId;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DOMStoragePeerManager extends ChromePeerManager {
    class DevToolsSharedPreferencesListener implements SharedPreferences.OnSharedPreferenceChangeListener {
        private final Map mCopy;
        private final SharedPreferences mPrefs;
        private final StorageId mStorageId;

        public DevToolsSharedPreferencesListener(DOMStoragePeerManager dOMStoragePeerManager0, SharedPreferences sharedPreferences0, String s) {
        }

        @Override  // android.content.SharedPreferences$OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences0, String s) {
        }

        public void unregister() {
        }
    }

    private final Context mContext;
    private final PeerRegistrationListener mPeerListener;

    public DOMStoragePeerManager(Context context0) {
        this.mPeerListener = new PeersRegisteredListener() {
            private final List mPrefsListeners;

            @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
            public void onFirstPeerRegistered() {
                synchronized(this) {
                    for(Object object0: SharedPreferencesHelper.getSharedPreferenceTags(DOMStoragePeerManager.access$000(DOMStoragePeerManager.this))) {
                        SharedPreferences sharedPreferences0 = DOMStoragePeerManager.access$000(DOMStoragePeerManager.this).getSharedPreferences(((String)object0), 0);
                        DevToolsSharedPreferencesListener dOMStoragePeerManager$DevToolsSharedPreferencesListener0 = new DevToolsSharedPreferencesListener(DOMStoragePeerManager.this, sharedPreferences0, ((String)object0));
                        sharedPreferences0.registerOnSharedPreferenceChangeListener(dOMStoragePeerManager$DevToolsSharedPreferencesListener0);
                        this.mPrefsListeners.add(dOMStoragePeerManager$DevToolsSharedPreferencesListener0);
                    }
                }
            }

            @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
            public void onLastPeerUnregistered() {
                synchronized(this) {
                    for(Object object0: this.mPrefsListeners) {
                        ((DevToolsSharedPreferencesListener)object0).unregister();
                    }
                    this.mPrefsListeners.clear();
                }
            }
        };
        this.mContext = context0;
        this.setListener(this.mPeerListener);
    }

    static Context access$000(DOMStoragePeerManager dOMStoragePeerManager0) {
    }

    static Map access$100(Map map0) {
    }

    private static Map prefsCopy(Map map0) {
    }

    private static Set shallowCopy(Set set0) {
    }

    public void signalItemAdded(StorageId dOMStorage$StorageId0, String s, String s1) {
    }

    public void signalItemRemoved(StorageId dOMStorage$StorageId0, String s) {
    }

    public void signalItemUpdated(StorageId dOMStorage$StorageId0, String s, String s1, String s2) {
    }
}

