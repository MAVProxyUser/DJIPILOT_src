package org.bouncycastle.pqc.crypto.gmss;

public class GMSSParameters {
    private int[] K;
    private int[] heightOfTrees;
    private int numOfLayers;
    private int[] winternitzParameter;

    public GMSSParameters(int v) throws IllegalArgumentException {
    }

    public GMSSParameters(int v, int[] arr_v, int[] arr_v1, int[] arr_v2) throws IllegalArgumentException {
    }

    public int[] getHeightOfTrees() {
    }

    public int[] getK() {
    }

    public int getNumOfLayers() {
    }

    public int[] getWinternitzParameter() {
    }

    private void init(int v, int[] arr_v, int[] arr_v1, int[] arr_v2) throws IllegalArgumentException {
    }
}

