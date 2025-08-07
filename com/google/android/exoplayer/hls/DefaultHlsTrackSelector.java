package com.google.android.exoplayer.hls;

import android.content.Context;
import com.google.android.exoplayer.chunk.VideoFormatSelectorUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class DefaultHlsTrackSelector implements HlsTrackSelector {
    private static final int TYPE_AUDIO;
    private static final int TYPE_DEFAULT;
    private static final int TYPE_SUBTITLE;
    private final Context context;
    private final int type;

    private DefaultHlsTrackSelector(Context context0, int v) {
    }

    public static DefaultHlsTrackSelector newAudioInstance() {
    }

    public static DefaultHlsTrackSelector newDefaultInstance(Context context0) {
    }

    public static DefaultHlsTrackSelector newSubtitleInstance() {
        return new DefaultHlsTrackSelector(null, 2);
    }

    @Override  // com.google.android.exoplayer.hls.HlsTrackSelector
    public void selectTracks(HlsMasterPlaylist hlsMasterPlaylist0, Output hlsTrackSelector$Output0) throws IOException {
        int v = 0;
        switch(this.type) {
            case 1: 
            case 2: {
                break;
            }
            default: {
                ArrayList arrayList0 = new ArrayList();
                int[] arr_v = VideoFormatSelectorUtil.selectVideoFormatsForDefaultDisplay(this.context, hlsMasterPlaylist0.variants, null, false);
                for(int v1 = 0; v1 < arr_v.length; ++v1) {
                    arrayList0.add(hlsMasterPlaylist0.variants.get(arr_v[v1]));
                }
                ArrayList arrayList1 = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for(int v2 = 0; v2 < arrayList0.size(); ++v2) {
                    Variant variant0 = (Variant)arrayList0.get(v2);
                    if(variant0.format.height > 0 || (DefaultHlsTrackSelector.variantHasExplicitCodecWithPrefix(variant0, "avc"))) {
                        arrayList1.add(variant0);
                    }
                    else if(DefaultHlsTrackSelector.variantHasExplicitCodecWithPrefix(variant0, "mp4a")) {
                        arrayList2.add(variant0);
                    }
                }
                if(!arrayList1.isEmpty()) {
                    arrayList0 = arrayList1;
                }
                else if(arrayList2.size() < arrayList0.size()) {
                    arrayList0.removeAll(arrayList2);
                }
                if(arrayList0.size() > 1) {
                    Variant[] arr_variant = new Variant[arrayList0.size()];
                    arrayList0.toArray(arr_variant);
                    hlsTrackSelector$Output0.adaptiveTrack(hlsMasterPlaylist0, arr_variant);
                }
                while(v < arrayList0.size()) {
                    hlsTrackSelector$Output0.fixedTrack(hlsMasterPlaylist0, ((Variant)arrayList0.get(v)));
                    ++v;
                }
                return;
            }
        }
        List list0 = this.type == 1 ? hlsMasterPlaylist0.audios : hlsMasterPlaylist0.subtitles;
        if(list0 != null && !list0.isEmpty()) {
            while(v < list0.size()) {
                hlsTrackSelector$Output0.fixedTrack(hlsMasterPlaylist0, ((Variant)list0.get(v)));
                ++v;
            }
        }
    }

    private static boolean variantHasExplicitCodecWithPrefix(Variant variant0, String s) {
    }
}

