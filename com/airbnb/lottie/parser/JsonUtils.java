package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader.Options;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.List;

class JsonUtils {
    private static final Options bjB;

    static {
    }

    private static PointF Wwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, float f) throws IOException {
    }

    private static PointF Wwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, float f) throws IOException {
        jsonReader0.beginArray();
        float f1 = (float)jsonReader0.nextDouble();
        float f2 = (float)jsonReader0.nextDouble();
        while(jsonReader0.wB() != Token.END_ARRAY) {
            jsonReader0.skipValue();
        }
        jsonReader0.endArray();
        return new PointF(f1 * f, f2 * f);
    }

    private static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, float f) throws IOException {
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, float f) throws IOException {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, float f) throws IOException {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0) throws IOException {
        Token jsonReader$Token0 = jsonReader0.wB();
        switch(com.airbnb.lottie.parser.JsonUtils.1.bjC[jsonReader$Token0.ordinal()]) {
            case 1: {
                return (float)jsonReader0.nextDouble();
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown value for token of type " + jsonReader$Token0);
            }
        }
        jsonReader0.beginArray();
        float f = (float)jsonReader0.nextDouble();
        while(jsonReader0.hasNext()) {
            jsonReader0.skipValue();
        }
        jsonReader0.endArray();
        return f;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0) throws IOException {
    }

    class com.airbnb.lottie.parser.JsonUtils.1 {
        static final int[] bjC;

        static {
        }
    }

}

