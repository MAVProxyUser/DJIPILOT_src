package dji.publics.DJIKit;

public class DJIMath {
    public static float O0000000(float f, float f1) {
        return f > 0.0f ? Math.min(f1, f) : Math.max(-f1, f);
    }
}

