package com.airbnb.lottie.parser;

import android.graphics.Rect;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.Layer.LayerType;
import com.airbnb.lottie.model.layer.Layer.MatteType;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader.Options;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class LayerParser {
    private static final Options bjF;
    private static final Options bjG;
    private static final Options bjp;

    static {
    }

    public static Layer Wwwwwwwwwwwwwwwwww(JsonReader jsonReader0, LottieComposition lottieComposition0) throws IOException {
    }

    public static Layer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
        Rect rect0 = lottieComposition0.getBounds();
        List list0 = Collections.emptyList();
        List list1 = Collections.emptyList();
        new AnimatableTransform();
        int v = rect0.width();
        int v1 = rect0.height();
        List list2 = Collections.emptyList();
        return new Layer(list0, lottieComposition0, "__container", -1L, LayerType.PRE_COMP, -1L, null, list1, null, 0, 0, 0, 0.0f, 0.0f, v, v1, null, null, list2, MatteType.NONE, null, false);
    }
}

