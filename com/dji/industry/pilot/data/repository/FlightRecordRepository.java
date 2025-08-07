package com.dji.industry.pilot.data.repository;

import android.graphics.Bitmap;
import com.dji.industry.pilot.data.model.FlightOverviewModel;
import com.dji.industry.pilot.domain.model.Diagnostics;
import dji.fr.parse.logic.FlightRecordInfoModel.SortByKey;
import dji.fr.parse.logic.FlightRecordInfoModel;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;

public interface FlightRecordRepository {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CacheTime extends Enum {
        public static final enum CacheTime CacheAll;
        public static final enum CacheTime CacheHalfYear;
        public static final enum CacheTime CacheMonth;
        private static final CacheTime[] cOL;
        final int mDescRedId;
        final int mTime;
        final int mValue;

        static {
        }

        private CacheTime(String s, int v, int v1, int v2, int v3) {
        }

        public static CacheTime find(int v) {
        }

        public int getDescResId() {
        }

        public int getId() {
            return this.mValue;
        }

        public int timeInSeconds() {
        }

        public static CacheTime valueOf(String s) {
            return (CacheTime)Enum.valueOf(CacheTime.class, s);
        }

        public static CacheTime[] values() {
        }
    }

    public static final int PAGE_SIZE;
    public static final String cuJ;
    public static final int cwh;

    void Illll(List arg1);

    Observable Kkkkkkkkkkkkkkkkkkkkkkkkk(String arg1, int arg2);

    Observable O0000(String arg1, String arg2);

    Observable O000000(long arg1);

    List O0000000(long arg1);

    void Www(Bitmap arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwww(double arg1, double arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewModel arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long arg1, String arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long arg1, String arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, List arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, FlightRecordInfoModel arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheTime arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, SortByKey arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, SortByKey arg2, boolean arg3, boolean arg4);

    CacheTime afh();

    Observable afi();

    Observable afj();

    int afk();

    Observable eU(String arg1);
}

