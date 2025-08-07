package com.dji.industry.pilot.playback.utils;

import android.content.Context;
import android.preference.PreferenceManager;
import com.dji.industry.pilot.playback.data.model.album.FilterSortBy;
import com.dji.industry.pilot.playback.data.model.album.FilterSortOrder;
import com.dji.industry.pilot.playback.data.model.album.FilterType;

public class PlaybackPreferencefUtils {
    private static final String gmd;
    private static final String gme;
    private static final String gmf;
    private static final String gmg;

    public static FilterSortOrder Cccc(Context context0) {
    }

    public static FilterSortBy Ccccc(Context context0) {
    }

    public static FilterType Cccccc(Context context0) {
        return FilterType.find(PreferenceManager.getDefaultSharedPreferences(context0).getInt("pref_filter_type", 0));
    }

    public static boolean Ccccccc(Context context0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FilterSortBy filterSortBy0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FilterSortOrder filterSortOrder0) {
        PreferenceManager.getDefaultSharedPreferences(context0).edit().putInt("pref_filter_sort_order", filterSortOrder0.value()).apply();
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FilterType filterType0) {
        PreferenceManager.getDefaultSharedPreferences(context0).edit().putInt("pref_filter_type", filterType0.value()).apply();
    }
}

