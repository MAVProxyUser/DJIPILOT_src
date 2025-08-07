package com.amap.api.mapcore.util;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public final class hp {
    static final class a {
        public static hp a;

        static {
        }
    }

    private static gm a(String s, List list0) {
    }

    private JSONArray a(String s) {
        if(s == null) {
            s = "";
        }
        Iterator iterator0 = Thread.getAllStackTraces().keySet().iterator();
        JSONArray jSONArray0 = new JSONArray();
    label_4:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Thread thread0 = (Thread)object0;
            if(thread0 == null || (s.equals(thread0.getName()))) {
                continue;
            }
            int v = 0;
            while(true) {
                if(v >= 6) {
                    continue label_4;
                }
                String s1 = new String[]{"AMapPboRenderThread", "GLThread", "AMapGlRenderThread", "AMapThreadUtil", "GNaviMap", "main"}[v];
                String s2 = thread0.getName();
                if(!TextUtils.isEmpty(s1) && !TextUtils.isEmpty(s2) && ((s1.contains(s2)) || (s2.contains(s1))) && hp.a(thread0) != null) {
                    jSONArray0.put(hp.a(thread0));
                }
                ++v;
            }
        }
        return jSONArray0;
    }

    private static JSONObject a(Thread thread0) {
        if(thread0 != null && thread0.getStackTrace() != null) {
            StackTraceElement[] arr_stackTraceElement = thread0.getStackTrace();
            JSONObject jSONObject0 = new JSONObject();
            try {
                jSONObject0.put("threadId", thread0.getId());
                jSONObject0.put("threadName", thread0.getName());
                jSONObject0.put("threadGroup", thread0.getThreadGroup());
                StringBuffer stringBuffer0 = new StringBuffer();
                for(int v = 0; v < arr_stackTraceElement.length; ++v) {
                    stringBuffer0.append(arr_stackTraceElement[v]);
                    stringBuffer0.append("<br />");
                }
                jSONObject0.put("stacks", stringBuffer0.toString());
            }
            catch(Throwable unused_ex) {
            }
            return jSONObject0;
        }
        return null;
    }

    public final boolean a(Context context0, String s, String s1, List list0, boolean z, gm gm0) {
    }
}

