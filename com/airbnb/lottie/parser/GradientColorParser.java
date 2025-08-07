package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.List;

public class GradientColorParser implements ValueParser {
    private int bjx;

    public GradientColorParser(int v) {
        this.bjx = v;
    }

    public GradientColor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, float f) throws IOException {
    }

    @Override  // com.airbnb.lottie.parser.ValueParser
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, float f) throws IOException {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double[] arr_f, double[] arr_f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GradientColor gradientColor0, List list0) {
        int v = this.bjx * 4;
        if(list0.size() <= v) {
            return;
        }
        int v1 = (list0.size() - v) / 2;
        double[] arr_f = new double[v1];
        double[] arr_f1 = new double[v1];
        int v3 = 0;
        while(v < list0.size()) {
            if(v % 2 == 0) {
                arr_f[v3] = (double)(((float)(((Float)list0.get(v)))));
            }
            else {
                arr_f1[v3] = (double)(((float)(((Float)list0.get(v)))));
                ++v3;
            }
            ++v;
        }
        for(int v2 = 0; v2 < gradientColor0.getSize(); ++v2) {
            int v4 = gradientColor0.getColors()[v2];
            gradientColor0.getColors()[v2] = Color.argb(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((double)gradientColor0.vu()[v2]), arr_f, arr_f1), Color.red(v4), Color.green(v4), Color.blue(v4));
        }
    }
}

