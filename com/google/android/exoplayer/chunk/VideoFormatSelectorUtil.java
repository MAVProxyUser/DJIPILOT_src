package com.google.android.exoplayer.chunk;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import com.google.android.exoplayer.MediaCodecUtil.DecoderQueryException;
import java.util.List;

public final class VideoFormatSelectorUtil {
    private static final float FRACTION_TO_CONSIDER_FULLSCREEN;

    private static Point getDisplaySize(Display display0) {
    }

    private static void getDisplaySizeV16(Display display0, Point point0) {
    }

    private static void getDisplaySizeV17(Display display0, Point point0) {
    }

    private static void getDisplaySizeV23(Display display0, Point point0) {
    }

    private static void getDisplaySizeV9(Display display0, Point point0) {
    }

    private static Point getMaxVideoSizeInViewport(boolean z, int v, int v1, int v2, int v3) {
    }

    private static Point getViewportSize(Context context0) {
    }

    private static boolean isFormatPlayable(Format format0, String[] arr_s, boolean z, int v) throws DecoderQueryException {
    }

    public static int[] selectVideoFormats(List list0, String[] arr_s, boolean z, boolean z1, int v, int v1) throws DecoderQueryException {
    }

    public static int[] selectVideoFormatsForDefaultDisplay(Context context0, List list0, String[] arr_s, boolean z) throws DecoderQueryException {
    }
}

