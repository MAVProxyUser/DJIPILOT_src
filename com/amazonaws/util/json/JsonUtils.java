package com.amazonaws.util.json;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class JsonUtils {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class JsonEngine extends Enum {
        private static final JsonEngine[] $VALUES;
        public static final enum JsonEngine Gson;
        public static final enum JsonEngine Jackson;

        static {
        }

        private JsonEngine(String s, int v) {
        }

        public static JsonEngine valueOf(String s) {
        }

        public static JsonEngine[] values() {
            return (JsonEngine[])JsonEngine.$VALUES.clone();
        }
    }

    private static volatile AwsJsonFactory factory;

    static {
    }

    public static AwsJsonReader getJsonReader(Reader reader0) {
    }

    public static AwsJsonWriter getJsonWriter(Writer writer0) {
    }

    private static boolean isClassAvailable(String s) {
    }

    public static Map jsonToMap(Reader reader0) {
        AwsJsonReader awsJsonReader0 = JsonUtils.getJsonReader(reader0);
        try {
            if(awsJsonReader0.peek() == null) {
                return Collections.EMPTY_MAP;
            }
            HashMap hashMap0 = new HashMap();
            awsJsonReader0.beginObject();
            while(awsJsonReader0.hasNext()) {
                String s = awsJsonReader0.nextName();
                if(awsJsonReader0.isContainer()) {
                    awsJsonReader0.skipValue();
                    continue;
                }
                hashMap0.put(s, awsJsonReader0.nextString());
            }
            awsJsonReader0.endObject();
            awsJsonReader0.close();
            return Collections.unmodifiableMap(hashMap0);
        }
        catch(IOException iOException0) {
            throw new AmazonClientException("Unable to parse JSON String.", iOException0);
        }
    }

    public static Map jsonToMap(String s) {
    }

    public static String mapToString(Map map0) {
    }

    static void setJsonEngine(AwsJsonFactory awsJsonFactory0) {
    }

    public static void setJsonEngine(JsonEngine jsonUtils$JsonEngine0) {
    }

    class com.amazonaws.util.json.JsonUtils.1 {
        static final int[] $SwitchMap$com$amazonaws$util$json$JsonUtils$JsonEngine;

        static {
        }
    }

}

