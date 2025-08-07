package com.dji.industry.pilot.playback.utils;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.Pair;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pandora.utils.Size;
import com.dji.industry.pilot.playback.R.string;
import com.dji.industry.pilot.playback.data.model.GroupMedia;
import com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia;
import com.dji.industry.pilot.playback.data.model.Media;
import java.util.ArrayList;
import java.util.List;

public class PlaybackUtils {
    private static boolean DEBUG;

    static {
    }

    public static void Kkkkkkkkkkkkkk(Context context0, String s) {
    }

    public static void LOGD(String s) {
    }

    public static void LOGE(String s) {
    }

    public static String Uuuuuuuuuu(long v) {
    }

    public static int Wwwwwww(Media media0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String[] arr_s) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Media media0) {
        List list0 = new ArrayList();
        if((media0 instanceof GroupMedia)) {
            list0.add(new Pair(context0.getString(string.media_detail_file_count), String.valueOf(((GroupMedia)media0).bzX())));
        }
        else if((media0 instanceof HyperAnalyticGroupMedia)) {
            list0.add(new Pair(context0.getString(string.media_detail_file_count), String.valueOf(((HyperAnalyticGroupMedia)media0).getZoomMediaCount() + 1)));
        }
        else {
            list0.add(new Pair(context0.getString(string.media_detail_file_name), media0.getName()));
        }
        list0.add(new Pair(context0.getString(string.media_detail_create_time), DateFormat.format("yyyy-MM-dd kk:mm:ss", media0.getTimeCreated()).toString()));
        String s = ConvertUtil.Illllllllllllllllllllllll(media0.getSize());
        list0.add(new Pair(context0.getString(string.media_detail_file_size), s));
        list0.add(new Pair(context0.getString(string.media_detail_file_type), media0.getMediaTypeName()));
        if(media0.isVideo()) {
            list0.add(new Pair(context0.getString(string.media_detail_file_resolution), media0.getWidth() + " x " + media0.getHeight()));
            list0.add(new Pair(context0.getString(string.media_detail_frame_rate), media0.getFrameRate() + " fps"));
            list0.add(new Pair(context0.getString(string.media_detail_video_duration), ConvertUtil.je(((int)media0.getDurationInSeconds()))));
        }
        return list0;
    }

    public static long ck(List list0) {
    }

    public static int cl(List list0) {
    }

    public static int cm(List list0) {
    }

    public static int cn(List list0) {
    }

    public static Size kO(String s) {
    }

    public static String vH(int v) {
    }
}

