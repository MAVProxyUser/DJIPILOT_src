package com.google.android.exoplayer.dash.mpd;

import com.google.android.exoplayer.drm.DrmInitData.SchemeInitData;
import com.google.android.exoplayer.util.Util;
import java.util.UUID;

public class ContentProtection {
    public final SchemeInitData data;
    public final String schemeUriId;
    public final UUID uuid;

    public ContentProtection(String s, UUID uUID0, SchemeInitData drmInitData$SchemeInitData0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof ContentProtection)) {
            return false;
        }
        return object0 == this ? true : (this.schemeUriId.equals(((ContentProtection)object0).schemeUriId)) && (Util.areEqual(this.uuid, ((ContentProtection)object0).uuid)) && (Util.areEqual(this.data, ((ContentProtection)object0).data));
    }

    @Override
    public int hashCode() {
    }
}

