package com.dji.analytics.f;

import com.dji.analytics.a.a;
import java.util.HashMap;
import java.util.Map;
import org.msgpack.core.MessageBufferPacker;

public class e {
    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
        if(!e.Wwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0)) {
            return null;
        }
        Object[] arr_object = hashMap0.values().toArray();
        HashMap[] arr_hashMap = new HashMap[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_hashMap[v] = ((a)arr_object[v]).a();
        }
        return e.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_hashMap);
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
        return map0 != null && map0.size() > 0;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBufferPacker messageBufferPacker0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageBufferPacker messageBufferPacker0, HashMap hashMap0) {
        messageBufferPacker0.packMapHeader(hashMap0.size());
        for(Object object0: hashMap0.keySet()) {
            messageBufferPacker0.packString(((String)object0));
            Object object1 = hashMap0.get(((String)object0));
            if((object1 instanceof Integer)) {
                messageBufferPacker0.packInt(((Integer)object1).intValue());
                continue;
            }
            if((object1 instanceof Long)) {
                messageBufferPacker0.packLong(((Long)object1).longValue());
                continue;
            }
            if((object1 instanceof String)) {
                e.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(messageBufferPacker0, ((String)object1));
                continue;
            }
            if(!(object1 instanceof HashMap)) {
                continue;
            }
            e.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(messageBufferPacker0, ((HashMap)object1));
        }
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap[] arr_hashMap) {
    }
}

