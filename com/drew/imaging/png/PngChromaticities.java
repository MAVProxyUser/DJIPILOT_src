package com.drew.imaging.png;

public class PngChromaticities {
    private final int hpc;
    private final int hpd;
    private final int hpe;
    private final int hpf;
    private final int hpg;
    private final int hph;
    private final int hpi;
    private final int hpj;

    public PngChromaticities(byte[] arr_b) throws PngProcessingException {
    }

    public int ccA() {
        return this.hph;
    }

    public int ccB() {
    }

    public int ccC() {
        return this.hpj;
    }

    public int ccv() {
    }

    public int ccw() {
    }

    public int ccx() {
    }

    public int ccy() {
    }

    public int ccz() {
    }
}

