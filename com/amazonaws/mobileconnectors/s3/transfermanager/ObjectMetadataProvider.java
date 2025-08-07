package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.services.s3.model.ObjectMetadata;
import java.io.File;

public interface ObjectMetadataProvider {
    void provideObjectMetadata(File arg1, ObjectMetadata arg2);
}

