package com.google.android.exoplayer;

public interface MediaCodecSelector {
    public static final MediaCodecSelector DEFAULT;

    static {
        MediaCodecSelector.DEFAULT = new MediaCodecSelector() {
            private static final String RAW_DECODER_NAME;

            @Override  // com.google.android.exoplayer.MediaCodecSelector
            public DecoderInfo getDecoderInfo(String s, boolean z) throws DecoderQueryException {
            }

            @Override  // com.google.android.exoplayer.MediaCodecSelector
            public String getPassthroughDecoderName() throws DecoderQueryException {
            }
        };
    }

    DecoderInfo getDecoderInfo(String arg1, boolean arg2) throws DecoderQueryException;

    String getPassthroughDecoderName() throws DecoderQueryException;
}

