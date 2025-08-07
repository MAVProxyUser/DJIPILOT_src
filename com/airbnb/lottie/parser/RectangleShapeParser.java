package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.parser.moshi.JsonReader.Options;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class RectangleShapeParser {
    private static Options bjp;

    static {
    }

    static RectangleShape Wwwwwwwwwwwwww(JsonReader jsonReader0, LottieComposition lottieComposition0) throws IOException {
        String s = null;
        AnimatableValue animatableValue0 = null;
        AnimatablePointValue animatablePointValue0 = null;
        AnimatableFloatValue animatableFloatValue0 = null;
        boolean z = false;
        while(jsonReader0.hasNext()) {
            switch(jsonReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectangleShapeParser.bjp)) {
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
                    animatableFloatValue0 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0);
                    continue;
                }
                case 4: {
                    goto label_17;
                }
            }
            jsonReader0.skipValue();
            continue;
        label_17:
            z = jsonReader0.nextBoolean();
        }
        return new RectangleShape(s, animatableValue0, animatablePointValue0, animatableFloatValue0, z);
    }
}

