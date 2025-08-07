package com.dji.industry.pilot.missionflight.library.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import dji.keysdk.DJIKey;
import kotlin.Unit;

public class MissionCreateTypePopup extends BasePopupWindow {
    public @interface CreatePointType {
    }

    public interface OnClickListener {
        void onTypeSelect(MissionType arg1, Source arg2, int arg3);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Source extends Enum {
        public static final enum Source CREATE;
        public static final enum Source IMPORT;
        private static final Source[] fzB;

        static {
            Source.CREATE = new Source("CREATE", 0);
            Source.IMPORT = new Source("IMPORT", 1);
            Source.fzB = new Source[]{Source.CREATE, Source.IMPORT};
        }

        private Source(String s, int v) {
        }

        public static Source valueOf(String s) {
            return (Source)Enum.valueOf(Source.class, s);
        }

        public static Source[] values() {
        }
    }

    TextView connectRTKHint;
    View createMapping2d;
    View createMapping3d;
    View createStrip;
    View createWaypointView;
    DJIKey fzA;
    public static final int fzu;
    public static final int fzv;
    public static final int fzw;
    private OnClickListener fzx;
    private Source fzy;
    DJIKey fzz;
    View missionCreateOnFly;
    View missionCreateOnMap;

    public MissionCreateTypePopup(Context context0, OnClickListener missionCreateTypePopup$OnClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source missionCreateTypePopup$Source0) {
        this.fzy = missionCreateTypePopup$Source0;
    }

    private Unit bmu() {
    }

    private void bmv() {
    }

    private void bmw() {
    }

    private void bmx() {
    }

    private boolean bmy() {
    }

    public static Unit lambda$CmW1pfPEjixrPxYn4dvQtI8LOf0(MissionCreateTypePopup missionCreateTypePopup0) {
        return missionCreateTypePopup0.bmu();
    }

    public static void lambda$hPH0h7ONDQz7qOgn4D5fGzPp9xM(MissionCreateTypePopup missionCreateTypePopup0) {
        missionCreateTypePopup0.bmv();
    }

    @OnClick({0x7F0A0871})  // id:mission_create_popup_bg
    void onBackgroundClick() {
        this.dismiss();
    }

    void onMissionTypeClick(View view0) {
    }
}

