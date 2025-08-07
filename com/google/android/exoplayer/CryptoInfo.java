package com.google.android.exoplayer;

import android.media.MediaCodec.CryptoInfo;
import android.media.MediaExtractor;
import com.google.android.exoplayer.util.Util;

public final class CryptoInfo {
    private final MediaCodec.CryptoInfo frameworkCryptoInfo;
    public byte[] iv;
    public byte[] key;
    public int mode;
    public int[] numBytesOfClearData;
    public int[] numBytesOfEncryptedData;
    public int numSubSamples;

    public CryptoInfo() {
        this.frameworkCryptoInfo = Util.SDK_INT < 16 ? null : this.newFrameworkCryptoInfoV16();
    }

    public MediaCodec.CryptoInfo getFrameworkCryptoInfoV16() {
    }

    private MediaCodec.CryptoInfo newFrameworkCryptoInfoV16() {
    }

    public void set(int v, int[] arr_v, int[] arr_v1, byte[] arr_b, byte[] arr_b1, int v1) {
    }

    public void setFromExtractorV16(MediaExtractor mediaExtractor0) {
    }

    private void updateFrameworkCryptoInfoV16() {
    }
}

