package com.amazonaws.services.s3.internal;

import com.amazonaws.Request;
import com.amazonaws.auth.AWS4Signer.HeaderSigningResult;
import com.amazonaws.auth.AWS4Signer;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.util.BinaryUtils;
import java.io.IOException;

public class AWSS3V4Signer extends AWS4Signer {
    private static final String CONTENT_SHA_256;
    private static final int DEFAULT_BYTE_LENGTH;

    @Override  // com.amazonaws.auth.AWS4Signer
    public String calculateContentHash(Request request0) {
    }

    @Override  // com.amazonaws.auth.AWS4Signer
    public String calculateContentHashPresign(Request request0) {
    }

    static long getContentLength(Request request0) throws IOException {
    }

    @Override  // com.amazonaws.auth.AWS4Signer
    public void processRequestPayload(Request request0, HeaderSigningResult aWS4Signer$HeaderSigningResult0) {
        if(AWSS3V4Signer.useChunkEncoding(request0)) {
            request0.setContent(new AwsChunkedEncodingInputStream(request0.getContent(), aWS4Signer$HeaderSigningResult0.getKSigning(), aWS4Signer$HeaderSigningResult0.getDateTime(), aWS4Signer$HeaderSigningResult0.getScope(), BinaryUtils.toHex(aWS4Signer$HeaderSigningResult0.getSignature()), this));
        }
    }

    private static boolean useChunkEncoding(Request request0) {
    }
}

