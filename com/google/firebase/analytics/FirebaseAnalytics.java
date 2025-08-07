package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzx;
import com.google.android.gms.measurement.internal.zzgq;
import com.google.android.gms.measurement.internal.zziq;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ExecutorService;

public final class FirebaseAnalytics {
    public static class Event {
        public static final String ADD_PAYMENT_INFO;
        public static final String ADD_SHIPPING_INFO;
        public static final String ADD_TO_CART;
        public static final String ADD_TO_WISHLIST;
        public static final String APP_OPEN;
        public static final String BEGIN_CHECKOUT;
        public static final String CAMPAIGN_DETAILS;
        public static final String CHECKOUT_PROGRESS;
        public static final String EARN_VIRTUAL_CURRENCY;
        public static final String ECOMMERCE_PURCHASE;
        public static final String GENERATE_LEAD;
        public static final String JOIN_GROUP;
        public static final String LEVEL_END;
        public static final String LEVEL_START;
        public static final String LEVEL_UP;
        public static final String LOGIN;
        public static final String POST_SCORE;
        public static final String PRESENT_OFFER;
        public static final String PURCHASE;
        public static final String PURCHASE_REFUND;
        public static final String REFUND;
        public static final String REMOVE_FROM_CART;
        public static final String SEARCH;
        public static final String SELECT_CONTENT;
        public static final String SELECT_ITEM;
        public static final String SELECT_PROMOTION;
        public static final String SET_CHECKOUT_OPTION;
        public static final String SHARE;
        public static final String SIGN_UP;
        public static final String SPEND_VIRTUAL_CURRENCY;
        public static final String TUTORIAL_BEGIN;
        public static final String TUTORIAL_COMPLETE;
        public static final String UNLOCK_ACHIEVEMENT;
        public static final String VIEW_CART;
        public static final String VIEW_ITEM;
        public static final String VIEW_ITEM_LIST;
        public static final String VIEW_PROMOTION;
        public static final String VIEW_SEARCH_RESULTS;

    }

    public static class Param {
        public static final String ACHIEVEMENT_ID;
        public static final String ACLID;
        public static final String AFFILIATION;
        public static final String CAMPAIGN;
        public static final String CHARACTER;
        public static final String CHECKOUT_OPTION;
        public static final String CHECKOUT_STEP;
        public static final String CONTENT;
        public static final String CONTENT_TYPE;
        public static final String COUPON;
        public static final String CP1;
        public static final String CREATIVE_NAME;
        public static final String CREATIVE_SLOT;
        public static final String CURRENCY;
        public static final String DESTINATION;
        public static final String DISCOUNT;
        public static final String END_DATE;
        public static final String EXTEND_SESSION;
        public static final String FLIGHT_NUMBER;
        public static final String GROUP_ID;
        public static final String INDEX;
        public static final String ITEMS;
        public static final String ITEM_BRAND;
        public static final String ITEM_CATEGORY;
        public static final String ITEM_CATEGORY2;
        public static final String ITEM_CATEGORY3;
        public static final String ITEM_CATEGORY4;
        public static final String ITEM_CATEGORY5;
        public static final String ITEM_ID;
        public static final String ITEM_LIST;
        public static final String ITEM_LIST_ID;
        public static final String ITEM_LIST_NAME;
        public static final String ITEM_LOCATION_ID;
        public static final String ITEM_NAME;
        public static final String ITEM_VARIANT;
        public static final String LEVEL;
        public static final String LEVEL_NAME;
        public static final String LOCATION;
        public static final String LOCATION_ID;
        public static final String MEDIUM;
        public static final String METHOD;
        public static final String NUMBER_OF_NIGHTS;
        public static final String NUMBER_OF_PASSENGERS;
        public static final String NUMBER_OF_ROOMS;
        public static final String ORIGIN;
        public static final String PAYMENT_TYPE;
        public static final String PRICE;
        public static final String PROMOTION_ID;
        public static final String PROMOTION_NAME;
        public static final String QUANTITY;
        public static final String SCORE;
        public static final String SEARCH_TERM;
        public static final String SHIPPING;
        public static final String SHIPPING_TIER;
        public static final String SIGN_UP_METHOD;
        public static final String SOURCE;
        public static final String START_DATE;
        public static final String SUCCESS;
        public static final String TAX;
        public static final String TERM;
        public static final String TRANSACTION_ID;
        public static final String TRAVEL_CLASS;
        public static final String VALUE;
        public static final String VIRTUAL_CURRENCY_NAME;

    }

    public static class UserProperty {
        public static final String ALLOW_AD_PERSONALIZATION_SIGNALS;
        public static final String SIGN_UP_METHOD;

    }

    private static volatile FirebaseAnalytics zza;
    private final zzgq zzb;
    private final zzx zzc;
    private final boolean zzd;
    private String zze;
    private long zzf;
    private final Object zzg;
    private ExecutorService zzh;

    private FirebaseAnalytics(zzx zzx0) {
    }

    private FirebaseAnalytics(zzgq zzgq0) {
    }

    public final Task getAppInstanceId() {
    }

    public final String getFirebaseInstanceId() {
    }

    public static FirebaseAnalytics getInstance(Context context0) {
        if(FirebaseAnalytics.zza == null) {
            Class class0 = FirebaseAnalytics.class;
            synchronized(class0) {
                if(FirebaseAnalytics.zza == null) {
                    FirebaseAnalytics.zza = zzx.zzb(context0) ? new FirebaseAnalytics(zzx.zza(context0)) : new FirebaseAnalytics(zzgq.zza(context0, null));
                }
                return FirebaseAnalytics.zza;
            }
        }
        return FirebaseAnalytics.zza;
    }

    public static zziq getScionFrontendApiImplementation(Context context0, Bundle bundle0) {
        if(!zzx.zzb(context0)) {
            return null;
        }
        zzx zzx0 = zzx.zza(context0, null, null, null, bundle0);
        return zzx0 == null ? null : new zza(zzx0);
    }

    public final void logEvent(String s, Bundle bundle0) {
        if(this.zzd) {
            this.zzc.zza(s, bundle0);
            return;
        }
        this.zzb.zzh().zza("app", s, bundle0, true);
    }

    public final void resetAnalyticsData() {
    }

    public final void setAnalyticsCollectionEnabled(boolean z) {
        if(this.zzd) {
            this.zzc.zza(z);
            return;
        }
        this.zzb.zzh().zza(z);
    }

    public final void setCurrentScreen(Activity activity0, String s, String s1) {
    }

    public final void setMinimumSessionDuration(long v) {
    }

    public final void setSessionTimeoutDuration(long v) {
    }

    public final void setUserId(String s) {
    }

    public final void setUserProperty(String s, String s1) {
        if(this.zzd) {
            this.zzc.zza(s, s1);
            return;
        }
        this.zzb.zzh().zza("app", s, s1, false);
    }

    static String zza(FirebaseAnalytics firebaseAnalytics0) {
    }

    private final ExecutorService zza() {
    }

    static void zza(FirebaseAnalytics firebaseAnalytics0, String s) {
    }

    private final void zza(String s) {
    }

    private final String zzb() {
    }

    static boolean zzb(FirebaseAnalytics firebaseAnalytics0) {
    }

    static zzx zzc(FirebaseAnalytics firebaseAnalytics0) {
    }

    static zzgq zzd(FirebaseAnalytics firebaseAnalytics0) {
    }
}

