package com.facebook.stetho.inspector.protocol.module;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.helper.ObjectIdMapper;
import com.facebook.stetho.inspector.helper.PeersRegisteredListener;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcException;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.json.ObjectMapper;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class Database implements ChromeDevtoolsDomain {
    public static class AddDatabaseEvent {
        public DatabaseObject database;

    }

    static class DatabaseDescriptorHolder {
        public final DatabaseDescriptor descriptor;
        public final DatabaseDriver2 driver;

        public DatabaseDescriptorHolder(DatabaseDriver2 databaseDriver20, DatabaseDescriptor databaseDescriptor0) {
        }
    }

    public static abstract class DatabaseDriver extends BaseDatabaseDriver {
        public DatabaseDriver(Context context0) {
        }
    }

    public static class DatabaseObject {
        public String domain;
        public String id;
        public String name;
        public String version;

    }

    static class DatabasePeerRegistrationListener extends PeersRegisteredListener {
        private final List mDatabaseDrivers;
        private final SparseArray mDatabaseHolders;
        private final ObjectIdMapper mDatabaseIdMapper;

        private DatabasePeerRegistrationListener(List list0) {
            this.mDatabaseHolders = new SparseArray();
            this.mDatabaseIdMapper = new ObjectIdMapper();
            this.mDatabaseDrivers = list0;
        }

        DatabasePeerRegistrationListener(List list0, com.facebook.stetho.inspector.protocol.module.Database.1 database$10) {
        }

        public DatabaseDescriptorHolder getDatabaseDescriptorHolder(String s) {
        }

        @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
        public void onFirstPeerRegistered() {
            synchronized(this) {
                Iterator iterator0 = this.mDatabaseDrivers.iterator();
            label_2:
                while(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    DatabaseDriver2 databaseDriver20 = (DatabaseDriver2)object0;
                    Iterator iterator1 = databaseDriver20.getDatabaseNames().iterator();
                    while(true) {
                    label_6:
                        if(!iterator1.hasNext()) {
                            continue label_2;
                        }
                        Object object1 = iterator1.next();
                        DatabaseDescriptor databaseDescriptor0 = (DatabaseDescriptor)object1;
                        if(this.mDatabaseIdMapper.getIdForObject(databaseDescriptor0) != null) {
                            goto label_6;
                        }
                        Integer integer0 = this.mDatabaseIdMapper.putObject(databaseDescriptor0);
                        DatabaseDescriptorHolder database$DatabaseDescriptorHolder0 = new DatabaseDescriptorHolder(databaseDriver20, databaseDescriptor0);
                        this.mDatabaseHolders.put(integer0.intValue(), database$DatabaseDescriptorHolder0);
                    }
                }
            }
        }

        @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
        public void onLastPeerUnregistered() {
        }

        @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
        public void onPeerAdded(JsonRpcPeer jsonRpcPeer0) {
        }

        @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
        public void onPeerRemoved(JsonRpcPeer jsonRpcPeer0) {
            __monitor_enter(this);
            __monitor_exit(this);
        }
    }

    public static class Error {
        public int code;
        public String message;

    }

    public static class ExecuteSQLRequest {
        public String databaseId;
        public String query;

    }

    public static class ExecuteSQLResponse implements JsonRpcResult {
        public List columnNames;
        public Error sqlError;
        public List values;

    }

    static class GetDatabaseTableNamesRequest {
        public String databaseId;

    }

    static class GetDatabaseTableNamesResponse implements JsonRpcResult {
        public List tableNames;

        private GetDatabaseTableNamesResponse() {
        }

        GetDatabaseTableNamesResponse(com.facebook.stetho.inspector.protocol.module.Database.1 database$10) {
        }
    }

    private static final int MAX_BLOB_LENGTH;
    private static final int MAX_EXECUTE_RESULTS;
    private static final String UNKNOWN_BLOB_LABEL;
    private final ChromePeerManager mChromePeerManager;
    private List mDatabaseDrivers;
    private final ObjectMapper mObjectMapper;
    private final DatabasePeerRegistrationListener mPeerListener;

    static ArrayList access$200(Cursor cursor0, int v) {
    }

    public void add(DatabaseDriver2 databaseDriver20) {
    }

    private static String blobToString(byte[] arr_b) {
        if(arr_b.length <= 0x200 && (Database.fastIsAscii(arr_b))) {
            try {
                return new String(arr_b, "US-ASCII");
            }
            catch(UnsupportedEncodingException unused_ex) {
                return "{blob}";
            }
        }
        return "{blob}";
    }

    public void disable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void enable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public JsonRpcResult executeSQL(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {

        class com.facebook.stetho.inspector.protocol.module.Database.1 implements ExecuteResultHandler {
            com.facebook.stetho.inspector.protocol.module.Database.1(Database database0) {
            }

            public ExecuteSQLResponse handleInsert(long v) throws SQLiteException {
                ExecuteSQLResponse database$ExecuteSQLResponse0 = new ExecuteSQLResponse();
                database$ExecuteSQLResponse0.columnNames = Collections.singletonList("ID of last inserted row");
                database$ExecuteSQLResponse0.values = Collections.singletonList(String.valueOf(v));
                return database$ExecuteSQLResponse0;
            }

            @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver$ExecuteResultHandler
            public Object handleInsert(long v) throws SQLiteException {
            }

            public ExecuteSQLResponse handleRawQuery() throws SQLiteException {
            }

            @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver$ExecuteResultHandler
            public Object handleRawQuery() throws SQLiteException {
            }

            public ExecuteSQLResponse handleSelect(Cursor cursor0) throws SQLiteException {
            }

            @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver$ExecuteResultHandler
            public Object handleSelect(Cursor cursor0) throws SQLiteException {
            }

            public ExecuteSQLResponse handleUpdateDelete(int v) throws SQLiteException {
                ExecuteSQLResponse database$ExecuteSQLResponse0 = new ExecuteSQLResponse();
                database$ExecuteSQLResponse0.columnNames = Collections.singletonList("Modified rows");
                database$ExecuteSQLResponse0.values = Collections.singletonList(String.valueOf(v));
                return database$ExecuteSQLResponse0;
            }

            @Override  // com.facebook.stetho.inspector.protocol.module.BaseDatabaseDriver$ExecuteResultHandler
            public Object handleUpdateDelete(int v) throws SQLiteException {
            }
        }

    }

    private static boolean fastIsAscii(byte[] arr_b) {
        for(int v = 0; v < arr_b.length; ++v) {
            if((arr_b[v] & 0xFFFFFF80) != 0) {
                return false;
            }
        }
        return true;
    }

    private static ArrayList flattenRows(Cursor cursor0, int v) {
    }

    public JsonRpcResult getDatabaseTableNames(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws JsonRpcException {
    }
}

