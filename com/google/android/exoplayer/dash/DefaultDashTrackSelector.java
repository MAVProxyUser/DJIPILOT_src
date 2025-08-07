package com.google.android.exoplayer.dash;

import android.content.Context;
import com.google.android.exoplayer.chunk.VideoFormatSelectorUtil;
import com.google.android.exoplayer.dash.mpd.AdaptationSet;
import com.google.android.exoplayer.dash.mpd.MediaPresentationDescription;
import com.google.android.exoplayer.dash.mpd.Period;
import com.google.android.exoplayer.util.Util;
import java.io.IOException;

public final class DefaultDashTrackSelector implements DashTrackSelector {
    private final int adaptationSetType;
    private final Context context;
    private final boolean filterProtectedHdContent;
    private final boolean filterVideoRepresentations;

    private DefaultDashTrackSelector(int v, Context context0, boolean z, boolean z1) {
    }

    public static DefaultDashTrackSelector newAudioInstance() {
    }

    public static DefaultDashTrackSelector newTextInstance() {
    }

    public static DefaultDashTrackSelector newVideoInstance(Context context0, boolean z, boolean z1) {
    }

    @Override  // com.google.android.exoplayer.dash.DashTrackSelector
    public void selectTracks(MediaPresentationDescription mediaPresentationDescription0, int v, Output dashTrackSelector$Output0) throws IOException {
        Period period0 = mediaPresentationDescription0.getPeriod(v);
        for(int v1 = 0; v1 < period0.adaptationSets.size(); ++v1) {
            AdaptationSet adaptationSet0 = (AdaptationSet)period0.adaptationSets.get(v1);
            int v2 = this.adaptationSetType;
            if(adaptationSet0.type == v2) {
                if(v2 == 0) {
                    int[] arr_v = this.filterVideoRepresentations ? VideoFormatSelectorUtil.selectVideoFormatsForDefaultDisplay(this.context, adaptationSet0.representations, null, (this.filterProtectedHdContent) && (adaptationSet0.hasContentProtection())) : Util.firstIntegersArray(adaptationSet0.representations.size());
                    if(arr_v.length > 1) {
                        dashTrackSelector$Output0.adaptiveTrack(mediaPresentationDescription0, v, v1, arr_v);
                    }
                    for(int v3 = 0; v3 < arr_v.length; ++v3) {
                        dashTrackSelector$Output0.fixedTrack(mediaPresentationDescription0, v, v1, arr_v[v3]);
                    }
                }
                else {
                    for(int v4 = 0; v4 < adaptationSet0.representations.size(); ++v4) {
                        dashTrackSelector$Output0.fixedTrack(mediaPresentationDescription0, v, v1, v4);
                    }
                }
            }
        }
    }
}

