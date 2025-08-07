package com.alibaba.sdk.android.oss.common.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.exception.InconsistentException;
import com.alibaba.sdk.android.oss.internal.RequestMessage;
import com.alibaba.sdk.android.oss.model.CopyObjectRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsRequest;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.ObjectMetadata;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class OSSUtils {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class MetadataDirective extends Enum {
        public static final enum MetadataDirective bnE;
        public static final enum MetadataDirective bnF;
        private static final MetadataDirective[] bnG;
        private final String directiveAsString;

        static {
            MetadataDirective.bnE = new MetadataDirective("COPY", 0, "COPY");
            MetadataDirective.bnF = new MetadataDirective("REPLACE", 1, "REPLACE");
            MetadataDirective.bnG = new MetadataDirective[]{MetadataDirective.bnE, MetadataDirective.bnF};
        }

        private MetadataDirective(String s, int v, String s1) {
        }

        @Override
        public String toString() {
        }

        public static MetadataDirective valueOf(String s) {
        }

        public static MetadataDirective[] values() {
        }
    }

    private static final String bnC;
    private static final List bnD;

    static {
    }

    private static String Illllllllllllllllllllllllll(Context context0) {
    }

    public static String Illlllllllllllllllllllllllll(Context context0) {
    }

    public static boolean Ll(String s) {
    }

    public static boolean Uuuuuuu(String s) throws Exception {
    }

    public static void Uuuuuuuu(String s) {
    }

    public static boolean Uuuuuuuuu(String s) {
    }

    public static void Uuuuuuuuuu(String s) {
    }

    public static boolean Uuuuuuuuuuu(String s) {
    }

    public static boolean Uuuuuuuuuuuu(String s) {
    }

    public static String Wwwwwwwww(List list0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("x-oss-process=");
        if(!s2.startsWith("image/")) {
            stringBuilder0.append("image/");
        }
        stringBuilder0.append(s2);
        stringBuilder0.append("|sys/");
        if(!TextUtils.isEmpty(s) && !TextUtils.isEmpty(s1)) {
            stringBuilder0.append("saveas,o_");
            stringBuilder0.append(Base64.encodeToString(s1.getBytes(), 2));
            stringBuilder0.append(",b_");
            stringBuilder0.append(Base64.encodeToString(s.getBytes(), 2));
        }
        String s3 = stringBuilder0.toString();
        OSSLog.Oooooooooo(("ImagePersistent body : " + s3));
        return s3;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, String s) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestMessage requestMessage0) throws Exception {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestMessage requestMessage0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Map map0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Map map0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
        return Base64.encodeToString(new JSONObject(map0).toString().getBytes(), 2);
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Map map1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CopyObjectRequest copyObjectRequest0, Map map0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBucketsRequest listBucketsRequest0, Map map0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListMultipartUploadsRequest listMultipartUploadsRequest0, Map map0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListObjectsRequest listObjectsRequest0, Map map0) {
        if(listObjectsRequest0.getPrefix() != null) {
            map0.put("prefix", listObjectsRequest0.getPrefix());
        }
        if(listObjectsRequest0.getMarker() != null) {
            map0.put("marker", listObjectsRequest0.getMarker());
        }
        if(listObjectsRequest0.getDelimiter() != null) {
            map0.put("delimiter", listObjectsRequest0.getDelimiter());
        }
        if(listObjectsRequest0.getMaxKeys() != null) {
            map0.put("max-keys", Integer.toString(listObjectsRequest0.getMaxKeys().intValue()));
        }
        if(listObjectsRequest0.getEncodingType() != null) {
            map0.put("encoding-type", listObjectsRequest0.getEncodingType());
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, RequestMessage requestMessage0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0, Long long1, String s) throws InconsistentException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, ObjectMetadata objectMetadata0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, String s, String s1) {
        if(s1 != null) {
            map0.put(s, s1);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, String s, Date date0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, String s, List list0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, boolean z, long v2, boolean z1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) {
    }

    public static boolean isEmptyString(String s) {
    }

    public static String join(List list0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        int v = 1;
        for(Object object0: list0) {
            if(v == 0) {
                stringBuilder0.append(", ");
            }
            stringBuilder0.append(((String)object0));
            v = 0;
        }
        return stringBuilder0.toString();
    }
}

