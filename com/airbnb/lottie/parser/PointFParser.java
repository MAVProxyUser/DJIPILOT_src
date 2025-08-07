package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class PointFParser implements ValueParser {
    public static final PointFParser bjL;

    static {
    }

    public PointF Wwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, float f) throws IOException {
        Token jsonReader$Token0 = jsonReader0.wB();
        if(jsonReader$Token0 == Token.BEGIN_ARRAY) {
            return JsonUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, f);
        }
        if(jsonReader$Token0 == Token.BEGIN_OBJECT) {
            return JsonUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, f);
        }
        if(jsonReader$Token0 == Token.NUMBER) {
            PointF pointF0 = new PointF(((float)jsonReader0.nextDouble()) * f, ((float)jsonReader0.nextDouble()) * f);
            while(jsonReader0.hasNext()) {
                jsonReader0.skipValue();
            }
            return pointF0;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + jsonReader$Token0);
    }

    @Override  // com.airbnb.lottie.parser.ValueParser
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, float f) throws IOException {
    }
}

