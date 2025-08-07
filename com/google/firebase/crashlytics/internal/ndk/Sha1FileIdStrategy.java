package com.google.firebase.crashlytics.internal.ndk;

import java.io.File;
import java.io.IOException;

class Sha1FileIdStrategy implements FileIdStrategy {
    @Override  // com.google.firebase.crashlytics.internal.ndk.BinaryImagesConverter$FileIdStrategy
    public String createId(File file0) throws IOException {
        return Sha1FileIdStrategy.getFileSHA(file0.getPath());
    }

    private static String getFileSHA(String s) throws IOException {
    }
}

