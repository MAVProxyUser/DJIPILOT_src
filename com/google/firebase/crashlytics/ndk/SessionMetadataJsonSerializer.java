package com.google.firebase.crashlytics.ndk;

import java.util.HashMap;
import org.json.JSONObject;

class SessionMetadataJsonSerializer {
    static String serializeBeginSession(String s, String s1, long v) {
    }

    static String serializeSessionApp(String s, String s1, String s2, String s3, int v, String s4) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("app_identifier", s);
        hashMap0.put("version_code", s1);
        hashMap0.put("version_name", s2);
        hashMap0.put("install_uuid", s3);
        hashMap0.put("delivery_mechanism", Integer.valueOf(v));
        hashMap0.put("unity_version", s4);
        return new JSONObject(hashMap0).toString();
    }

    static String serializeSessionDevice(int v, String s, int v1, long v2, long v3, boolean z, int v4, String s1, String s2) {
    }

    static String serializeSessionOs(String s, String s1, boolean z) {
    }
}

