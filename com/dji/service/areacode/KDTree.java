package com.dji.service.areacode;

import java.util.Arrays;
import java.util.List;

public class KDTree {
    class NodeKD {
        private int current;
        private NodeKD hof;
        private NodeKD hog;
        private int[] hoh;
        private int[] hoi;
        private Object[] hoj;
        private int[][] hok;
        private boolean hol;
        private int hom;
        private double hon;
        final KDTree hoo;

        private NodeKD(KDTree kDTree0) {
        }

        NodeKD(com.dji.service.areacode.KDTree.1 kDTree$10) {
        }

        private void Wwwwwww(int[] arr_v) {
            if(this.hoh == null) {
                this.hoh = Arrays.copyOf(arr_v, KDTree.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hoo));
                this.hoi = Arrays.copyOf(arr_v, KDTree.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hoo));
                return;
            }
            for(int v = 0; v < arr_v.length; ++v) {
                int[] arr_v1 = this.hoh;
                if(arr_v1[v] < arr_v[v]) {
                    arr_v1[v] = arr_v[v];
                }
                int[] arr_v2 = this.hoi;
                if(arr_v2[v] > arr_v[v]) {
                    arr_v2[v] = arr_v[v];
                }
            }
        }

        private Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NodeKD kDTree$NodeKD0, ResultHeap resultHeap0, int[] arr_v) {
            kDTree$NodeKD0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resultHeap0, arr_v);
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NodeKD kDTree$NodeKD0, int[] arr_v, Object object0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultHeap resultHeap0, int[] arr_v) {
        }

        static Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NodeKD kDTree$NodeKD0, int[] arr_v, int[] arr_v1) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, int[] arr_v2, int[] arr_v3) {
        }

        private void cca() {
        }
    }

    private final int dimensions;
    protected static final int hoc;
    private final int hod;
    private NodeKD hoe;

    public KDTree(int v) {
    }

    public KDTree(int v, int v1) {
    }

    public ResultHeap Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    private static final double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KDTree kDTree0) {
    }

    private static final double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        int v2;
        int v1;
        double f = 0.0;
        int v = 0;
        while(v < arr_v.length) {
            if(arr_v[v] > arr_v2[v]) {
                v1 = arr_v[v];
                v2 = arr_v2[v];
                goto label_11;
            }
            else if(arr_v[v] < arr_v1[v]) {
                v1 = arr_v[v];
                v2 = arr_v1[v];
            label_11:
                double f1 = (double)(v1 - v2);
                f += f1 * f1;
            }
            ++v;
        }
        return f;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KDTree kDTree0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0) {
    }

    class com.dji.service.areacode.KDTree.1 {
    }

}

