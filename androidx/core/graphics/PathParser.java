package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

public class PathParser {
    static class ExtractFloatResult {
        int Ri;
        boolean Rj;

    }

    public static class PathDataNode {
        public char Rk;
        public float[] Rl;

        PathDataNode(char c, float[] arr_f) {
        }

        PathDataNode(PathDataNode pathParser$PathDataNode0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Path path0, double f, double f1, double f2, double f3, double f4, double f5, double f6, double f7, double f8) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Path path0, float f, float f1, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z1) {
            double f25;
            double f24;
            double f7 = Math.toRadians(f6);
            double f8 = Math.cos(f7);
            double f9 = Math.sin(f7);
            double f10 = (((double)f) * f8 + ((double)f1) * f9) / ((double)f4);
            double f11 = (((double)(-f)) * f9 + ((double)f1) * f8) / ((double)f5);
            double f12 = (((double)f2) * f8 + ((double)f3) * f9) / ((double)f4);
            double f13 = (((double)(-f2)) * f9 + ((double)f3) * f8) / ((double)f5);
            double f14 = f10 - f12;
            double f15 = f11 - f13;
            double f16 = (f10 + f12) / 2.0;
            double f17 = (f11 + f13) / 2.0;
            double f18 = f14 * f14 + f15 * f15;
            if(f18 == 0.0) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double f19 = 1.0 / f18 - 0.25;
            if((f19 < 0.0)) {
                Log.w("PathParser", "Points are too far apart " + f18);
                float f20 = (float)(Math.sqrt(f18) / 1.99999);
                PathDataNode.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(path0, f, f1, f2, f3, f4 * f20, f5 * f20, f6, z, z1);
                return;
            }
            double f21 = Math.sqrt(f19);
            double f22 = f14 * f21;
            double f23 = f21 * f15;
            if(z == z1) {
                f24 = f16 - f23;
                f25 = f17 + f22;
            }
            else {
                f24 = f16 + f23;
                f25 = f17 - f22;
            }
            double f26 = Math.atan2(f11 - f25, f10 - f24);
            double f27 = Math.atan2(f13 - f25, f12 - f24) - f26;
            int v = Double.compare(f27, 0.0);
            if(z1 != v >= 0) {
                f27 = v <= 0 ? f27 + 6.283185 : f27 - 6.283185;
            }
            double f28 = f24 * ((double)f4);
            double f29 = f25 * ((double)f5);
            PathDataNode.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(path0, f28 * f8 - f29 * f9, f28 * f9 + f29 * f8, ((double)f4), ((double)f5), ((double)f), ((double)f1), f7, f26, f27);
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Path path0, float[] arr_f, char c, char c1, float[] arr_f1) {
        }

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathDataNode[] arr_pathParser$PathDataNode, Path path0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathDataNode pathParser$PathDataNode0, PathDataNode pathParser$PathDataNode1, float f) {
            this.Rk = pathParser$PathDataNode0.Rk;
            for(int v = 0; true; ++v) {
                float[] arr_f = pathParser$PathDataNode0.Rl;
                if(v >= arr_f.length) {
                    return;
                }
                this.Rl[v] = arr_f[v] * (1.0f - f) + pathParser$PathDataNode1.Rl[v] * f;
            }
        }
    }

    private static final String LOGTAG;

    private static float[] Kkkkkkkkkkkkkkkkkkkkkkkkk(String s) {
        switch(s.charAt(0)) {
            case 90: 
            case 0x7A: {
                return new float[0];
            }
            default: {
                try {
                    float[] arr_f = new float[s.length()];
                    ExtractFloatResult pathParser$ExtractFloatResult0 = new ExtractFloatResult();
                    int v = s.length();
                    int v1 = 1;
                    int v2 = 0;
                    while(v1 < v) {
                        PathParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v1, pathParser$ExtractFloatResult0);
                        int v3 = pathParser$ExtractFloatResult0.Ri;
                        if(v1 < v3) {
                            arr_f[v2] = Float.parseFloat(s.substring(v1, v3));
                            ++v2;
                        }
                        if(pathParser$ExtractFloatResult0.Rj) {
                            v1 = v3;
                            continue;
                        }
                        v1 = v3 + 1;
                    }
                    return PathParser.copyOfRange(arr_f, 0, v2);
                }
                catch(NumberFormatException numberFormatException0) {
                    throw new RuntimeException("error in parsing \"" + s + "\"", numberFormatException0);
                }
            }
        }
    }

    public static PathDataNode[] Kkkkkkkkkkkkkkkkkkkkkkkkkk(String s) {
    }

    public static Path Www(String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathDataNode[] arr_pathParser$PathDataNode, PathDataNode[] arr_pathParser$PathDataNode1) {
        for(int v = 0; v < arr_pathParser$PathDataNode1.length; ++v) {
            arr_pathParser$PathDataNode[v].Rk = arr_pathParser$PathDataNode1[v].Rk;
            for(int v1 = 0; v1 < arr_pathParser$PathDataNode1[v].Rl.length; ++v1) {
                arr_pathParser$PathDataNode[v].Rl[v1] = arr_pathParser$PathDataNode1[v].Rl[v1];
            }
        }
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, ExtractFloatResult pathParser$ExtractFloatResult0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, char c, float[] arr_f) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathDataNode[] arr_pathParser$PathDataNode, PathDataNode[] arr_pathParser$PathDataNode1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathDataNode[] arr_pathParser$PathDataNode, PathDataNode[] arr_pathParser$PathDataNode1, PathDataNode[] arr_pathParser$PathDataNode2, float f) {
    }

    public static PathDataNode[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PathDataNode[] arr_pathParser$PathDataNode) {
    }

    static float[] copyOfRange(float[] arr_f, int v, int v1) {
    }
}

