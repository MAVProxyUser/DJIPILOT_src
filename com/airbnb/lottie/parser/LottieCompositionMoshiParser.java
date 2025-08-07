package com.airbnb.lottie.parser;

import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.parser.moshi.JsonReader.Options;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class LottieCompositionMoshiParser {
    static Options bjH;
    private static final Options bjI;
    private static final Options bjJ;
    private static final Options bjp;

    static {
        LottieCompositionMoshiParser.bjp = Options.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers"});
        LottieCompositionMoshiParser.bjH = Options.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"id", "layers", "w", "h", "p", "u"});
        LottieCompositionMoshiParser.bjI = Options.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"list"});
        LottieCompositionMoshiParser.bjJ = Options.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"cm", "tm", "dr"});
    }

    public static LottieComposition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, LottieComposition lottieComposition0, SparseArrayCompat sparseArrayCompat0) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, LottieComposition lottieComposition0, List list0) throws IOException {
        jsonReader0.beginArray();
        while(jsonReader0.hasNext()) {
            String s = null;
            jsonReader0.beginObject();
            float f = 0.0f;
            float f1 = 0.0f;
            while(jsonReader0.hasNext()) {
                switch(jsonReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieCompositionMoshiParser.bjJ)) {
                    case 0: {
                        s = jsonReader0.nextString();
                        continue;
                    }
                    case 1: {
                        f = (float)jsonReader0.nextDouble();
                        continue;
                    }
                    case 2: {
                        goto label_15;
                    }
                }
                jsonReader0.wC();
                jsonReader0.skipValue();
                continue;
            label_15:
                f1 = (float)jsonReader0.nextDouble();
            }
            jsonReader0.endObject();
            list0.add(new Marker(s, f, f1));
        }
        jsonReader0.endArray();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, LottieComposition lottieComposition0, List list0, LongSparseArray longSparseArray0) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, LottieComposition lottieComposition0, Map map0, Map map1) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, Map map0) throws IOException {
    }
}

