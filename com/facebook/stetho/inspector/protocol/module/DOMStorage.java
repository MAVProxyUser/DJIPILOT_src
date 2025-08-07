package com.facebook.stetho.inspector.protocol.module;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import com.facebook.stetho.inspector.domstorage.DOMStoragePeerManager;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcException;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.json.ObjectMapper;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class DOMStorage implements ChromeDevtoolsDomain {
    static class DOMStorageAssignmentException extends Exception {
        public DOMStorageAssignmentException(String s) {
        }
    }

    public static class DomStorageItemAddedParams {
        public String key;
        public String newValue;
        public StorageId storageId;

    }

    public static class DomStorageItemRemovedParams {
        public String key;
        public StorageId storageId;

    }

    public static class DomStorageItemUpdatedParams {
        public String key;
        public String newValue;
        public String oldValue;
        public StorageId storageId;

    }

    public static class DomStorageItemsClearedParams {
        public StorageId storageId;

    }

    static class GetDOMStorageItemsResult implements JsonRpcResult {
        public List entries;

        private GetDOMStorageItemsResult() {
        }

        GetDOMStorageItemsResult(com.facebook.stetho.inspector.protocol.module.DOMStorage.1 dOMStorage$10) {
        }
    }

    public static class StorageId {
        public boolean isLocalStorage;
        public String securityOrigin;

    }

    private final Context mContext;
    private final DOMStoragePeerManager mDOMStoragePeerManager;
    private final ObjectMapper mObjectMapper;

    public DOMStorage(Context context0) {
    }

    private static void assignByType(SharedPreferences.Editor sharedPreferences$Editor0, String s, Object object0) throws IllegalArgumentException {
    }

    public void disable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    @ChromeDevtoolsMethod
    public void enable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
        this.mDOMStoragePeerManager.addPeer(jsonRpcPeer0);
    }

    public JsonRpcResult getDOMStorageItems(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws JSONException {
    }

    private static void putStringSet(SharedPreferences.Editor sharedPreferences$Editor0, String s, Set set0) {
    }

    public void removeDOMStorageItem(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws JSONException {
    }

    public void setDOMStorageItem(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws JSONException, JsonRpcException {
    }

    class com.facebook.stetho.inspector.protocol.module.DOMStorage.1 {
    }

}

