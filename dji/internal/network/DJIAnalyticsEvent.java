package dji.internal.network;

import android.database.Cursor;
import dji.thirdparty.rx.functions.Func1;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

public class DJIAnalyticsEvent implements Serializable {
    public static class EventBuilder {
        private String appKey;
        private String cameraName;
        private String category;
        private String connectedSessionId;
        private String displayName;
        private String event;
        private String eventId;
        private Map extra;
        private String installId;
        private boolean isReleaseMode;
        private String locale;
        private String platform;
        private String productFirmwareVersion;
        private String productId;
        private String productName;
        private String registeredSessionId;
        private String remoteControllerId;
        private String remoteControllerName;
        private String sdkVersion;
        private String time;

        public EventBuilder appKey(String s) {
        }

        public DJIAnalyticsEvent build() {
            DJIAnalyticsEvent dJIAnalyticsEvent0;
            synchronized(this) {
                this.eventId = "a5829f8a-f6c7-4f44-9c99-4af8dcae6c6d";
                this.time = "2024-03-19T21:06:39.870Z";
                dJIAnalyticsEvent0 = new DJIAnalyticsEvent(this.time, this.installId, this.eventId, this.displayName, this.appKey, this.platform, this.sdkVersion, this.locale, this.registeredSessionId, this.connectedSessionId, this.productId, this.productName, this.remoteControllerId, this.remoteControllerName, this.cameraName, this.category, this.event, this.productFirmwareVersion, this.isReleaseMode, this.extra);
            }
            return dJIAnalyticsEvent0;
        }

        public EventBuilder cameraName(String s) {
        }

        public EventBuilder category(String s) {
        }

        public EventBuilder connectedSessionId(String s) {
        }

        public EventBuilder displayName(String s) {
        }

        public EventBuilder event(String s) {
        }

        public EventBuilder extra(Map map0) {
        }

        public EventBuilder extra(JSONObject jSONObject0) {
            HashMap hashMap0 = new HashMap();
            try {
                Iterator iterator0 = jSONObject0.keys();
                while(true) {
                    if(!iterator0.hasNext()) {
                        this.extra = hashMap0;
                        return this;
                    }
                    Object object0 = iterator0.next();
                    hashMap0.put(((String)object0), jSONObject0.get(((String)object0)));
                }
            }
            catch(Exception unused_ex) {
                this.extra = hashMap0;
                return this;
            }
        }

        public EventBuilder installId(String s) {
            this.installId = s;
            return this;
        }

        public EventBuilder isReleaseMode(boolean z) {
        }

        public EventBuilder locale(String s) {
        }

        public EventBuilder platform(String s) {
        }

        public EventBuilder productFirmwareVersion(String s) {
        }

        public EventBuilder productId(String s) {
        }

        public EventBuilder productName(String s) {
        }

        public EventBuilder registeredSessionId(String s) {
        }

        public EventBuilder remoteControllerId(String s) {
        }

        public EventBuilder remoteControllerName(String s) {
            this.remoteControllerName = s;
            return this;
        }

        public EventBuilder sdkVersion(String s) {
        }
    }

    public static final String EVENT_DATA;
    public static final String ID;
    public static final Func1 MAPPER;
    public static final String TABLE;
    private String appKey;
    private String cameraName;
    private String category;
    private String connectedSessionId;
    private String displayName;
    private String event;
    private String eventCreatedTimestamp;
    private String eventId;
    private Map extra;
    private String installId;
    private boolean isReleaseMode;
    private String locale;
    private String platform;
    private String productFirmwareVersion;
    private String productId;
    private String productName;
    private String registeredSessionId;
    private String remoteControllerId;
    private String remoteControllerName;
    private String sdkVersion;

    static {
    }

    public DJIAnalyticsEvent() {
    }

    public DJIAnalyticsEvent(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, String s12, String s13, String s14, String s15, String s16, String s17, boolean z, Map map0) {
        this.eventCreatedTimestamp = s;
        this.installId = s1;
        this.eventId = s2;
        this.displayName = s3;
        this.appKey = s4;
        this.platform = s5;
        this.sdkVersion = s6;
        this.locale = s7;
        this.registeredSessionId = s8;
        this.connectedSessionId = s9;
        this.productId = s10;
        this.productName = s11;
        this.remoteControllerId = s12;
        this.remoteControllerName = s13;
        this.cameraName = s14;
        this.category = s15;
        this.event = s16;
        this.extra = map0;
        this.productFirmwareVersion = s17;
        this.isReleaseMode = z;
    }

    public String getEvent() {
    }

    public String getEventCategory() {
        return this.category;
    }

    public String getEventCreatedTimestamp() {
        return this.eventCreatedTimestamp;
    }

    public String getEventId() {
    }

    public String printString() {
    }

    final class dji.internal.network.DJIAnalyticsEvent.1 implements Func1 {
        public DJIAnalyticsEvent call(Cursor cursor0) {
        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }
    }

}

