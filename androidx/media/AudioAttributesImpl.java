package androidx.media;

import android.os.Bundle;
import androidx.versionedparcelable.VersionedParcelable;

interface AudioAttributesImpl extends VersionedParcelable {
    int getContentType();

    int getFlags();

    int getUsage();

    int getVolumeControlStream();

    int lk();

    int ll();

    Object ln();

    Bundle toBundle();
}

