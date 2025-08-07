package dji.internal.mock.abstractions;

import dji.common.flightcontroller.GPSSignalLevel;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CallbackUtils;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

public class MockFlightControllerAbstraction extends FlightControllerAbstraction {
    protected static final double ONE_METER_OFFSET;
    private float altitude;
    private int counter;
    protected static final int fHi;
    private LocationCoordinate2D homeLocation;
    boolean isFlying;
    boolean isGoingHome;
    boolean isMotorUp;
    private int jFA;
    private boolean jFB;
    private String[] jFC;
    private String[] jFD;
    private String[] jFE;
    boolean jFF;
    boolean jFG;
    private static final int jFs;
    private GPSSignalLevel jFt;
    private double jFu;
    private double jFv;
    private double jFw;
    private double jFx;
    private double jFy;
    private boolean jFz;
    private int remainingFlightTime;
    private float velocityX;
    private float velocityY;
    private float velocityZ;

    public MockFlightControllerAbstraction() {
        this.jFA = 0;
        this.jFB = false;
        this.counter = 0;
        this.remainingFlightTime = 2000;
        this.jFC = new String[]{"Offline", "Good", "Warning", "Error"};
        this.jFD = new String[]{"Normal", "Abnormal"};
        this.jFE = new String[]{"Unknown", "Good", "Strong Interference. Fly with caution.", "Poor"};
        this.jFF = false;
        this.jFG = false;
        this.isGoingHome = false;
        this.isMotorUp = false;
        this.isFlying = false;
        this.altitude = 0.0f;
        this.jFz = true;
        this.velocityX = 0.0f;
        this.velocityY = 0.0f;
        this.velocityZ = 0.0f;
        this.jFt = GPSSignalLevel.find(0);
        this.homeLocation = new LocationCoordinate2D(37.421972, -122.137385);
        this.jFu = this.homeLocation.getLatitude();
        this.jFv = this.homeLocation.getLongitude();
        this.jFw = 0.0;
        this.jFy = 0.0;
        this.jFx = 0.0;
        this.dee();
        this.def();
        this.deg();
        this.deh();
        this.dei();
    }

    private int Hk(int v) {
        if(v != 0 && v < 50) {
            if(v <= 7) {
                return 1;
            }
            return v <= 10 ? v - 6 : 5;
        }
        return 0;
    }

    static void Wwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static void Wwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static void Wwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static void Wwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static void Wwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
        mockFlightControllerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s);
    }

    static void Wwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
        mockFlightControllerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s);
    }

    static String[] Wwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
        return mockFlightControllerAbstraction0.jFE;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
        mockFlightControllerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s);
    }

    static String[] Wwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
        return mockFlightControllerAbstraction0.jFC;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static String[] Wwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    @Action("CancelAutoLanding")
    public void Wwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.jFG = false;
        CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, null);
    }

    static int Wwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    @Action("TakeOff")
    public void Wwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.jFF = true;
        this.isMotorUp = true;
        this.isFlying = true;
        CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, null);
    }

    static int Wwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static GPSSignalLevel Wwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
        mockFlightControllerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s);
    }

    static float Wwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
        return mockFlightControllerAbstraction0.jFv;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
        mockFlightControllerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s);
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
        return mockFlightControllerAbstraction0.jFu;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static LocationCoordinate2D Wwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, double f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
        mockFlightControllerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, double f) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, double f) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, float f) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, int v) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, String s) {
        return mockFlightControllerAbstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, double f) {
        mockFlightControllerAbstraction0.jFv = f;
        return f;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, float f) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
        return mockFlightControllerAbstraction0.remainingFlightTime;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, int v) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, boolean z) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, double f) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, float f) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
        int v = mockFlightControllerAbstraction0.remainingFlightTime;
        mockFlightControllerAbstraction0.remainingFlightTime = v - 1;
        return v;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, int v) {
        mockFlightControllerAbstraction0.remainingFlightTime = v;
        return v;
    }

    static GPSSignalLevel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, GPSSignalLevel gPSSignalLevel0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        mockFlightControllerAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, Object object0, String s) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MockFlightControllerAbstraction mockFlightControllerAbstraction0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public boolean dec() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public IntelligentFlightAssistantAbstraction ded() {
    }

    private void dee() {

        class dji.internal.mock.abstractions.MockFlightControllerAbstraction.1 implements Func1 {
            final MockFlightControllerAbstraction jFH;

            dji.internal.mock.abstractions.MockFlightControllerAbstraction.1(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
            }

            public Observable QQOOOOOOOO(Long long0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    private void def() {

        class dji.internal.mock.abstractions.MockFlightControllerAbstraction.2 implements Func1 {
            final MockFlightControllerAbstraction jFH;

            dji.internal.mock.abstractions.MockFlightControllerAbstraction.2(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
            }

            public Observable QQOOOOOOOO(Long long0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    private void deg() {

        class dji.internal.mock.abstractions.MockFlightControllerAbstraction.3 implements Func1 {
            final MockFlightControllerAbstraction jFH;

            dji.internal.mock.abstractions.MockFlightControllerAbstraction.3(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
            }

            public Observable QQOOOOOOOO(Long long0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public void deh() {

        class dji.internal.mock.abstractions.MockFlightControllerAbstraction.4 implements Func1 {
            final MockFlightControllerAbstraction jFH;

            dji.internal.mock.abstractions.MockFlightControllerAbstraction.4(MockFlightControllerAbstraction mockFlightControllerAbstraction0) {
            }

            public Observable QQOOOOOOOO(Long long0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    private void dei() {
        Observable.timer(1000L, TimeUnit.MILLISECONDS, Schedulers.computation()).flatMap(new Func1() {
            final MockFlightControllerAbstraction jFH;

            public Observable QQOOOOOOOO(Long long0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }).repeat().subscribe();
    }
}

