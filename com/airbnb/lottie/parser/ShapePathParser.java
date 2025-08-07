package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.parser.moshi.JsonReader.Options;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class ShapePathParser {
    static Options bjp;

    static {
    }

    static ShapePath Wwwwwwwwww(JsonReader jsonReader0, LottieComposition lottieComposition0) throws IOException {
        int v = 0;
        String s = null;
        AnimatableShapeValue animatableShapeValue0 = null;
        boolean z = false;
        while(jsonReader0.hasNext()) {
            switch(jsonReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShapePathParser.bjp)) {
                case 0: {
                    s = jsonReader0.nextString();
                    continue;
                }
                case 1: {
                    v = jsonReader0.nextInt();
                    continue;
                }
                case 2: {
                    animatableShapeValue0 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0);
                    continue;
                }
                case 3: {
                    goto label_14;
                }
            }
            jsonReader0.skipValue();
            continue;
        label_14:
            z = jsonReader0.nextBoolean();
        }
        return new ShapePath(s, v, animatableShapeValue0, z);
    }
}

