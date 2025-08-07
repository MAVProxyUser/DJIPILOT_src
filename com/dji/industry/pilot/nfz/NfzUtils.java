package com.dji.industry.pilot.nfz;

import android.content.Context;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.nfz.models.FilterSortBy;
import com.dji.industry.pilot.nfz.models.FilterSortOrder;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.common.flysafe.UnlockZoneType;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

public class NfzUtils {
    private static SimpleDateFormat dRh;

    static {
    }

    public static String Oooooooo(Context context0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0, Object object0, Object object1) {
        if(filterSortOrder0 == FilterSortOrder.DESC) {
            if(((object0 instanceof CustomUnlockZone)) && ((object1 instanceof CustomUnlockZone))) {
                return ((CustomUnlockZone)object1).getStartTime().compareTo(((CustomUnlockZone)object0).getStartTime());
            }
            if(((object0 instanceof CustomUnlockZone)) && ((object1 instanceof FlyZoneInformation))) {
                return ((FlyZoneInformation)object1).getUnlockStartTime().compareTo(((CustomUnlockZone)object0).getStartTime());
            }
            return !(object0 instanceof FlyZoneInformation) || !(object1 instanceof CustomUnlockZone) ? ((FlyZoneInformation)object1).getUnlockStartTime().compareTo(((FlyZoneInformation)object0).getUnlockStartTime()) : ((CustomUnlockZone)object1).getStartTime().compareTo(((FlyZoneInformation)object0).getUnlockStartTime());
        }
        if(((object0 instanceof CustomUnlockZone)) && ((object1 instanceof CustomUnlockZone))) {
            return ((CustomUnlockZone)object0).getStartTime().compareTo(((CustomUnlockZone)object1).getStartTime());
        }
        if(((object0 instanceof CustomUnlockZone)) && ((object1 instanceof FlyZoneInformation))) {
            return ((CustomUnlockZone)object0).getStartTime().compareTo(((FlyZoneInformation)object1).getUnlockStartTime());
        }
        return !(object0 instanceof FlyZoneInformation) || !(object1 instanceof CustomUnlockZone) ? ((FlyZoneInformation)object0).getUnlockStartTime().compareTo(((FlyZoneInformation)object1).getUnlockStartTime()) : ((FlyZoneInformation)object0).getStartTime().compareTo(((CustomUnlockZone)object1).getStartTime());
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation flyZoneInformation0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0, Object object0, Object object1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone customUnlockZone0, CustomUnlockZone customUnlockZone1) {
        boolean z = customUnlockZone0.getID() == customUnlockZone1.getID() && customUnlockZone0.getUnlockZoneType() == customUnlockZone1.getUnlockZoneType() && customUnlockZone0.getStartTime() != null && (customUnlockZone0.getStartTime().equalsIgnoreCase(customUnlockZone1.getStartTime())) && customUnlockZone0.getEndTime() != null && (customUnlockZone0.getEndTime().equalsIgnoreCase(customUnlockZone1.getEndTime())) && Double.compare(customUnlockZone0.getRadius(), customUnlockZone1.getRadius()) == 0;
        if((z) && customUnlockZone0.getUnlockZoneType() != UnlockZoneType.COUNTRY_UNLOCK) {
            z = customUnlockZone0.getHeight() == customUnlockZone1.getHeight();
        }
        return customUnlockZone0.getPoints() == null || customUnlockZone1.getPoints() == null ? z : NfzUtils.Wwwwwwwwwwwwwwwwwwww(customUnlockZone0.getPoints(), customUnlockZone1.getPoints());
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0, Object object0, Object object1) {
    }

    private static Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortBy filterSortBy0, FilterSortOrder filterSortOrder0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, FilterSortBy filterSortBy0, FilterSortOrder filterSortOrder0) {
        Collections.sort(list0, NfzUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(filterSortBy0, filterSortOrder0));
        return list0;
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilterSortOrder filterSortOrder0, Object object0, Object object1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnlockZoneType unlockZoneType0) {
    }

    public static boolean afG() {
    }

    public static DJILatLng an(List list0) {
    }

    public static List bt(List list0) {
    }

    public static int bxm() {
    }

    public static int bxn() {
    }

    public static boolean bxo() {
    }

    public static String cg(Object object0) {
        double f = NfzUtils.ch(object0);
        if((f < 0.0)) {
            return "- -";
        }
        if((f < 1.0)) {
            return "<1m";
        }
        if((f >= 1000.0)) {
            return f / 1000.0 > 99.0 ? ">99km" : String.format("%.1f", ((double)(f / 1000.0))) + "km";
        }
        return String.format("%.1f", f) + "m";
    }

    public static double ch(Object object0) {
    }

    public static String kC(String s) {
    }

    public static String kD(String s) {
        try {
            SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
            simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date date0 = simpleDateFormat0.parse(s);
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date0);
        }
        catch(Exception unused_ex) {
            LogUtil.e(("utcToLocalDate error: " + s), new Object[0]);
            return s;
        }
    }

    public static int lambda$2N_Dq2Iq-7imOZPLFo6XXthqTq8(FilterSortOrder filterSortOrder0, Object object0, Object object1) {
    }

    public static int lambda$3zjQArPcm_aUFC32P0PwKxJQx5E(FilterSortOrder filterSortOrder0, Object object0, Object object1) {
    }

    public static int lambda$5p4NZqcV_JD2hANZ8zUVwknJBtA(FilterSortOrder filterSortOrder0, Object object0, Object object1) {
    }

    public static int lambda$tv6zw4FuUazU43WY8hknABylVL4(FilterSortOrder filterSortOrder0, Object object0, Object object1) {
    }

    public static void log(String s) {
    }

    class com.dji.industry.pilot.nfz.NfzUtils.1 {
        static final int[] dtH;

        static {
        }
    }

}

