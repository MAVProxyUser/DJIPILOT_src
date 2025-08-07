package dji.midware.media.metadata;

import android.util.Log;
import com.dji.frame.util.V_DiskUtil;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIVideoUtil;
import java.io.File;

public class VideoMetadataManager {
    private static String TAG;

    static {
    }

    public static VideoRecordInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, int v1) {
        Log.i(VideoMetadataManager.TAG, "create a moment info: momentName=" + s + "; sourceFile=" + s1 + " startTime=" + v + " endTime=" + v1);
        VideoRecordInfo videoRecordInfo0 = new VideoRecordInfo();
        if(s1 == null) {
            return videoRecordInfo0;
        }
        String s2 = VideoMetadataManager.yV(s1);
        if(new File(s2).exists()) {
            try {
                videoRecordInfo0.load(s2);
            }
            catch(Exception unused_ex) {
            }
        }
        else if(VideoMetadataManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoRecordInfo0, s1)) {
            videoRecordInfo0.l(Integer.valueOf(2));
        }
        videoRecordInfo0.Rm(v);
        videoRecordInfo0.Rl(v1);
        videoRecordInfo0.zh(s);
        videoRecordInfo0.zj(s1);
        videoRecordInfo0.zi(VideoMetadataManager.yZ(s));
        return videoRecordInfo0;
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoRecordInfo videoRecordInfo0, String s) {
    }

    public static String dBP() {
    }

    public static String dBQ() {
    }

    public static String dBR() {
        ServiceManager.getInstance();
        String s = V_DiskUtil.Wwwwwwwwww(ServiceManager.getContext(), "VideoDatabase/MomentInfo/");
        DJIVideoUtil.yM(s);
        return s;
    }

    public static VideoRecordInfo yU(String s) {
    }

    private static String yV(String s) {
    }

    public static void yW(String s) {
    }

    public static boolean yX(String s) {
    }

    public static boolean yY(String s) {
        return new File(VideoMetadataManager.dBQ() + s + ".info").exists();
    }

    private static String yZ(String s) {
    }

    private static String za(String s) {
    }

    public static void zb(String s) {
    }

    public static VideoRecordInfo zc(String s) {
        Log.i(VideoMetadataManager.TAG, "Request a moment info with name " + s);
        VideoRecordInfo videoRecordInfo0 = new VideoRecordInfo();
        String s1 = VideoMetadataManager.yZ(s);
        if(new File(s1).exists()) {
            try {
                videoRecordInfo0.load(s1);
                if(videoRecordInfo0.getProductType() == null && (VideoMetadataManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoRecordInfo0, videoRecordInfo0.dCt()))) {
                    videoRecordInfo0.zi(s1);
                }
            }
            catch(Exception unused_ex) {
            }
            return videoRecordInfo0;
        }
        if(VideoMetadataManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoRecordInfo0, videoRecordInfo0.dCt())) {
            videoRecordInfo0.zi(s1);
        }
        return videoRecordInfo0;
    }
}

