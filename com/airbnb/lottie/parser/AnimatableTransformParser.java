package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableScaleValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader.Options;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;

public class AnimatableTransformParser {
    private static Options bjp;
    private static Options bjs;

    static {
    }

    public static AnimatableTransform Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, LottieComposition lottieComposition0) throws IOException {
        int v = jsonReader0.wB() == Token.BEGIN_OBJECT ? 1 : 0;
        if(v != 0) {
            jsonReader0.beginObject();
        }
        AnimatableFloatValue animatableFloatValue0 = null;
        AnimatablePathValue animatablePathValue0 = null;
        AnimatableValue animatableValue0 = null;
        AnimatableScaleValue animatableScaleValue0 = null;
        AnimatableFloatValue animatableFloatValue1 = null;
        AnimatableFloatValue animatableFloatValue2 = null;
        AnimatableIntegerValue animatableIntegerValue0 = null;
        AnimatableFloatValue animatableFloatValue3 = null;
        AnimatableFloatValue animatableFloatValue4 = null;
        while(jsonReader0.hasNext()) {
            switch(jsonReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatableTransformParser.bjp)) {
                case 0: {
                    goto label_17;
                }
                case 1: {
                    animatableValue0 = AnimatablePathValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0);
                    continue;
                }
                case 2: {
                    animatableScaleValue0 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0);
                    continue;
                }
                case 3: {
                    goto label_31;
                }
                case 4: {
                    goto label_32;
                }
                case 5: {
                    animatableIntegerValue0 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0);
                    continue;
                }
                case 6: {
                    animatableFloatValue3 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0, false);
                    continue;
                }
                case 7: {
                    animatableFloatValue4 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0, false);
                    continue;
                }
                case 8: {
                    animatableFloatValue1 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0, false);
                    continue;
                }
                case 9: {
                    goto label_48;
                }
            }
            jsonReader0.wC();
            jsonReader0.skipValue();
            continue;
        label_17:
            jsonReader0.beginObject();
            while(jsonReader0.hasNext()) {
                if(jsonReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatableTransformParser.bjs) != 0) {
                    jsonReader0.wC();
                    jsonReader0.skipValue();
                    continue;
                }
                animatablePathValue0 = AnimatablePathValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0);
            }
            jsonReader0.endObject();
            continue;
        label_31:
            lottieComposition0.OO000("Lottie doesn\'t support 3D layers.");
        label_32:
            AnimatableFloatValue animatableFloatValue5 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0, false);
            if(animatableFloatValue5.vh().isEmpty()) {
                animatableFloatValue5.vh().add(new Keyframe(lottieComposition0, ((float)0.0f), ((float)0.0f), null, 0.0f, lottieComposition0.tW()));
            }
            else if(((Keyframe)animatableFloatValue5.vh().get(0)).bkA == null) {
                animatableFloatValue5.vh().set(0, new Keyframe(lottieComposition0, ((float)0.0f), ((float)0.0f), null, 0.0f, lottieComposition0.tW()));
            }
            animatableFloatValue0 = animatableFloatValue5;
            continue;
        label_48:
            animatableFloatValue2 = AnimatableValueParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsonReader0, lottieComposition0, false);
        }
        if(v != 0) {
            jsonReader0.endObject();
        }
        AnimatablePathValue animatablePathValue1 = AnimatableTransformParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animatablePathValue0) ? null : animatablePathValue0;
        AnimatableValue animatableValue1 = AnimatableTransformParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animatableValue0) ? null : animatableValue0;
        AnimatableFloatValue animatableFloatValue6 = AnimatableTransformParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animatableFloatValue0) ? null : animatableFloatValue0;
        if(AnimatableTransformParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animatableScaleValue0)) {
            animatableScaleValue0 = null;
        }
        AnimatableFloatValue animatableFloatValue7 = AnimatableTransformParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animatableFloatValue1) ? null : animatableFloatValue1;
        return AnimatableTransformParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(animatableFloatValue2) ? new AnimatableTransform(animatablePathValue1, animatableValue1, animatableScaleValue0, animatableFloatValue6, animatableIntegerValue0, animatableFloatValue3, animatableFloatValue4, animatableFloatValue7, null) : new AnimatableTransform(animatablePathValue1, animatableValue1, animatableScaleValue0, animatableFloatValue6, animatableIntegerValue0, animatableFloatValue3, animatableFloatValue4, animatableFloatValue7, animatableFloatValue2);
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatableFloatValue animatableFloatValue0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatableFloatValue animatableFloatValue0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatableFloatValue animatableFloatValue0) {
        return animatableFloatValue0 == null || (animatableFloatValue0.isStatic()) && ((float)(((Float)((Keyframe)animatableFloatValue0.vh().get(0)).bkA))) == 0.0f;
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatablePathValue animatablePathValue0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatableScaleValue animatableScaleValue0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimatableValue animatableValue0) {
    }
}

