package com.mapzen.android.lost.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import com.mapzen.android.lost.api.LocationAvailability;
import com.mapzen.android.lost.api.LocationCallback;
import com.mapzen.android.lost.api.LocationListener;
import com.mapzen.android.lost.api.LocationRequest;
import com.mapzen.android.lost.api.LocationResult;
import com.mapzen.android.lost.api.LostApiClient;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class LostClientManager implements ClientManager {
    interface Notifier {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient arg1, Object arg2);
    }

    private static final String TAG;
    private final Clock irJ;
    private static LostClientManager isp;
    private final HandlerFactory isq;
    private HashMap isr;
    private Map iss;
    private Map ist;
    private Map isu;

    static {
    }

    LostClientManager(Clock clock0, HandlerFactory handlerFactory0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public void Wwwwwwwwwwwwwwwww(Location location0) {

        class com.mapzen.android.lost.internal.LostClientManager.1 implements Notifier {
            final Location dTC;
            final LostClientManager isv;

            com.mapzen.android.lost.internal.LostClientManager.1(Location location0) {
                LostClientManager.this = lostClientManager0;
                this.dTC = location0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationListener locationListener0) {
                locationListener0.onLocationChanged(this.dTC);
            }

            @Override  // com.mapzen.android.lost.internal.LostClientManager$Notifier
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, PendingIntent pendingIntent0) {
        boolean z;
        Set set0 = ((LostClientWrapper)this.isr.get(lostApiClient0)).cCH();
        if(set0.contains(pendingIntent0)) {
            set0.remove(pendingIntent0);
            z = true;
        }
        else {
            z = false;
        }
        this.ist.remove(pendingIntent0);
        return z;
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationAvailability locationAvailability0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, PendingIntent pendingIntent0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, LocationCallback locationCallback0, Looper looper0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationRequest locationRequest0, LocationListener locationListener0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationCallback locationCallback0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationListener locationListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, PendingIntent pendingIntent0, Location location0, LocationAvailability locationAvailability0, LocationResult locationResult0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, Map map0, Map map1, Notifier lostClientManager$Notifier0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationCallback locationCallback0, LocationAvailability locationAvailability0) {

        class com.mapzen.android.lost.internal.LostClientManager.5 implements Runnable {
            final LostClientManager isv;
            final LocationAvailability isw;
            final LocationCallback isy;

            com.mapzen.android.lost.internal.LostClientManager.5(LostClientManager lostClientManager0, LocationCallback locationCallback0, LocationAvailability locationAvailability0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationCallback locationCallback0, LocationResult locationResult0) {

        class com.mapzen.android.lost.internal.LostClientManager.4 implements Runnable {
            final LostClientManager isv;
            final LocationResult isx;
            final LocationCallback isy;

            com.mapzen.android.lost.internal.LostClientManager.4(LostClientManager lostClientManager0, LocationCallback locationCallback0, LocationResult locationResult0) {
            }

            @Override
            public void run() {
                this.isy.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.isx);
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostClientManager lostClientManager0, Context context0, PendingIntent pendingIntent0, Location location0, LocationAvailability locationAvailability0, LocationResult locationResult0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostClientManager lostClientManager0, LostApiClient lostApiClient0, LocationCallback locationCallback0, LocationResult locationResult0) {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Location location0, LocationAvailability locationAvailability0, LocationResult locationResult0) {

        class com.mapzen.android.lost.internal.LostClientManager.2 implements Notifier {
            final Location dTC;
            final LostClientManager isv;
            final LocationAvailability isw;
            final LocationResult isx;
            final Context val$context;

            com.mapzen.android.lost.internal.LostClientManager.2(LostClientManager lostClientManager0, Context context0, Location location0, LocationAvailability locationAvailability0, LocationResult locationResult0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, PendingIntent pendingIntent0) {
            }

            @Override  // com.mapzen.android.lost.internal.LostClientManager$Notifier
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, Object object0) {
            }
        }

    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0, LocationResult locationResult0) {

        class com.mapzen.android.lost.internal.LostClientManager.3 implements Notifier {
            final LostClientManager isv;
            final LocationResult isx;

            com.mapzen.android.lost.internal.LostClientManager.3(LostClientManager lostClientManager0, LocationResult locationResult0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, LocationCallback locationCallback0) {
            }

            @Override  // com.mapzen.android.lost.internal.LostClientManager$Notifier
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LostApiClient lostApiClient0, Object object0) {
            }
        }

    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public int cBW() {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public boolean cBX() {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public Map cBY() {
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public Map cBZ() {
        Map map0 = new HashMap();
        for(Object object0: this.isr.keySet()) {
            map0.put(((LostApiClient)object0), ((LostClientWrapper)this.isr.get(((LostApiClient)object0))).cCH());
        }
        return map0;
    }

    public static LostClientManager cCD() {
    }

    void cCE() {
        this.isr.clear();
    }

    @Override  // com.mapzen.android.lost.internal.ClientManager
    public Map cCa() {
        Map map0 = new HashMap();
        for(Object object0: this.isr.keySet()) {
            map0.put(((LostApiClient)object0), ((LostClientWrapper)this.isr.get(((LostApiClient)object0))).cCI());
        }
        return map0;
    }
}

