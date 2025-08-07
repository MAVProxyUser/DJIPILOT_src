package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.parser.moshi.JsonReader.Options;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class CircleShapeParser {
    private static Options bjp;

    static {
    }

    static CircleShape Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, LottieComposition lottieComposition0, int v) throws IOException {
        boolean z = v == 3;
        String s = null;
        AnimatableValue animatableValue0 = null;
        AnimatablePointValue animatablePointValue0 = null;
        boolean z1 = false;
        while(jsonReader0.hasNext()) {
            int v1 = jsonReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CircleShapeParser.bjp);
            switch(v1) {
                case 0: {
                    s = jsonReader0.nextString();
                    continue;
                }
                case 1: {
                    animatableValue0 = AnimatablePathValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0);
                    continue;
                }
                case 2: {
                    animatablePointValue0 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0);
                    continue;
                }
                case 3: {
                    goto label_23;
                }
            }
            if(v1 != 4) {
                jsonReader0.wC();
                jsonReader0.skipValue();
                continue;
            }
            if(jsonReader0.nextInt() == 3) {
                z = true;
                continue;
            }
            z = false;
            continue;
        label_23:
            z1 = jsonReader0.nextBoolean();
        }
        return new CircleShape(s, animatableValue0, animatablePointValue0, z, z1);
    }
}

