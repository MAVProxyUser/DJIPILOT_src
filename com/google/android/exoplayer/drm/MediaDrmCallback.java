package com.google.android.exoplayer.drm;

import android.media.MediaDrm.KeyRequest;
import android.media.MediaDrm.ProvisionRequest;
import java.util.UUID;

public interface MediaDrmCallback {
    byte[] executeKeyRequest(UUID arg1, MediaDrm.KeyRequest arg2) throws Exception;

    byte[] executeProvisionRequest(UUID arg1, MediaDrm.ProvisionRequest arg2) throws Exception;
}

