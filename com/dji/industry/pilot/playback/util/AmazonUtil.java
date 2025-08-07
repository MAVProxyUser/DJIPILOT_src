package com.dji.industry.pilot.playback.util;

import android.content.Context;
import com.amazonaws.auth.BasicSessionCredentials;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3Client;

public class AmazonUtil {
    public static final String glg;
    public static final String glh;
    public static final String gli;
    public static final String glj;
    private static AmazonS3Client glk;
    private static CognitoCachingCredentialsProvider gll;
    private static TransferUtility glm;

    public static TransferUtility Wwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    public static AmazonS3Client Wwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
        if(AmazonUtil.glk == null) {
            AmazonUtil.glk = new AmazonS3Client(new BasicSessionCredentials(s1, s2, s3));
            AmazonUtil.glk.setRegion(Region.getRegion(Regions.fromName(s)));
        }
        return AmazonUtil.glk;
    }

    public static AmazonS3Client Xx(Context context0) {
    }

    private static CognitoCachingCredentialsProvider Xxx(Context context0) {
    }
}

