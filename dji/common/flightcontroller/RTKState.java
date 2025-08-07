package dji.common.flightcontroller;

import dji.common.error.DJIError;
import dji.common.flightcontroller.rtk.DataSource;
import dji.common.flightcontroller.rtk.LocationStandardDeviation;
import dji.common.model.LocationCoordinate2D;

public final class RTKState {
    public static final class Builder {
        private float bsAltitude;
        private LocationCoordinate2D bsLocation;
        private ReceiverInfo bsReceiverBeiDouInfo;
        private ReceiverInfo bsReceiverGLONASSInfo;
        private ReceiverInfo bsReceiverGPSInfo;
        private ReceiverInfo bsReceiverGalileoInfo;
        private float distanceToHome;
        private DataSource distanceToHomeDataSource;
        private DJIError error;
        private float fusionHeading;
        private boolean hasSetTakeOffAltitude;
        private float heading;
        private HeadingSolution headingSolution;
        private DataSource homePointDataSource;
        private LocationCoordinate2D homePointLocation;
        private boolean isHeadingValid;
        private boolean isRTKBeingUsed;
        private int locating;
        private LocationStandardDeviation mobileStationStandardDeviation;
        private float msAntenna1Altitude;
        private LocationCoordinate2D msAntenna1Location;
        private float msFusionAltitude;
        private LocationCoordinate2D msFusionLocation;
        private ReceiverInfo msReceiver1BeiDouInfo;
        private ReceiverInfo msReceiver1GLONASSInfo;
        private ReceiverInfo msReceiver1GPSInfo;
        private ReceiverInfo msReceiver1GalileoInfo;
        private ReceiverInfo msReceiver2BeiDouInfo;
        private ReceiverInfo msReceiver2GLONASSInfo;
        private ReceiverInfo msReceiver2GPSInfo;
        private ReceiverInfo msReceiver2GalileoInfo;
        private PositioningSolution positioningSolution;
        private int satelliteCount;
        private float takeOffAltitude;

        static DJIError access$000(Builder rTKState$Builder0) {
        }

        static PositioningSolution access$100(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$1000(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$1100(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$1200(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$1300(Builder rTKState$Builder0) {
            return rTKState$Builder0.bsReceiverGalileoInfo;
        }

        static LocationCoordinate2D access$1400(Builder rTKState$Builder0) {
        }

        static LocationCoordinate2D access$1500(Builder rTKState$Builder0) {
        }

        static float access$1600(Builder rTKState$Builder0) {
        }

        static float access$1700(Builder rTKState$Builder0) {
        }

        static LocationCoordinate2D access$1800(Builder rTKState$Builder0) {
            return rTKState$Builder0.bsLocation;
        }

        static float access$1900(Builder rTKState$Builder0) {
            return rTKState$Builder0.bsAltitude;
        }

        static ReceiverInfo access$200(Builder rTKState$Builder0) {
        }

        static float access$2000(Builder rTKState$Builder0) {
        }

        static int access$2100(Builder rTKState$Builder0) {
        }

        static boolean access$2200(Builder rTKState$Builder0) {
        }

        static HeadingSolution access$2300(Builder rTKState$Builder0) {
        }

        static boolean access$2400(Builder rTKState$Builder0) {
        }

        static float access$2500(Builder rTKState$Builder0) {
        }

        static DataSource access$2600(Builder rTKState$Builder0) {
        }

        static boolean access$2700(Builder rTKState$Builder0) {
        }

        static DataSource access$2800(Builder rTKState$Builder0) {
            return rTKState$Builder0.homePointDataSource;
        }

        static int access$2900(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$300(Builder rTKState$Builder0) {
        }

        static LocationCoordinate2D access$3000(Builder rTKState$Builder0) {
            return rTKState$Builder0.homePointLocation;
        }

        static float access$3100(Builder rTKState$Builder0) {
        }

        static float access$3200(Builder rTKState$Builder0) {
        }

        static LocationStandardDeviation access$3300(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$400(Builder rTKState$Builder0) {
            return rTKState$Builder0.bsReceiverGPSInfo;
        }

        static ReceiverInfo access$500(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$600(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$700(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$800(Builder rTKState$Builder0) {
        }

        static ReceiverInfo access$900(Builder rTKState$Builder0) {
        }

        public Builder bsAltitude(float f) {
        }

        public Builder bsLocation(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder bsReceiverBeiDouInfo(ReceiverInfo receiverInfo0) {
        }

        public Builder bsReceiverGLONASSInfo(ReceiverInfo receiverInfo0) {
        }

        public Builder bsReceiverGPSInfo(ReceiverInfo receiverInfo0) {
        }

        public Builder bsReceiverGalileoInfo(ReceiverInfo receiverInfo0) {
        }

        public RTKState build() {
        }

        public Builder distanceToHome(float f) {
            this.distanceToHome = f;
            return this;
        }

        public Builder distanceToHomeDataSource(DataSource dataSource0) {
        }

        public Builder error(DJIError dJIError0) {
        }

        public Builder gpsCount(int v) {
        }

        public Builder hasSetTakeOffAltitude(boolean z) {
        }

        public Builder heading(float f) {
            this.heading = f;
            return this;
        }

        public Builder headingSolution(HeadingSolution headingSolution0) {
        }

        public Builder homePointDataSource(DataSource dataSource0) {
        }

        public Builder homePointLocation(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder isHeadingValid(boolean z) {
            this.isHeadingValid = z;
            return this;
        }

        public Builder isRTKBeingUsed(boolean z) {
        }

        public Builder locating(int v) {
        }

        public Builder mobileStationStandardDeviation(LocationStandardDeviation locationStandardDeviation0) {
            this.mobileStationStandardDeviation = locationStandardDeviation0;
            return this;
        }

        public Builder msAntenna1Altitude(float f) {
        }

        public Builder msAntenna1Location(LocationCoordinate2D locationCoordinate2D0) {
            this.msAntenna1Location = locationCoordinate2D0;
            return this;
        }

        public Builder msFusionAltitude(float f) {
        }

        public Builder msFusionHeading(float f) {
        }

        public Builder msFusionLocation(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder msReceiver1BeiDouInfo(ReceiverInfo receiverInfo0) {
        }

        public Builder msReceiver1GLONASSInfo(ReceiverInfo receiverInfo0) {
            this.msReceiver1GLONASSInfo = receiverInfo0;
            return this;
        }

        public Builder msReceiver1GPSInfo(ReceiverInfo receiverInfo0) {
        }

        public Builder msReceiver1GalileoInfo(ReceiverInfo receiverInfo0) {
        }

        public Builder msReceiver2BeiDouInfo(ReceiverInfo receiverInfo0) {
            this.msReceiver2BeiDouInfo = receiverInfo0;
            return this;
        }

        public Builder msReceiver2GLONASSInfo(ReceiverInfo receiverInfo0) {
        }

        public Builder msReceiver2GPSInfo(ReceiverInfo receiverInfo0) {
        }

        public Builder msReceiver2GalileoInfo(ReceiverInfo receiverInfo0) {
            this.msReceiver2GalileoInfo = receiverInfo0;
            return this;
        }

        public Builder positioningSolution(PositioningSolution positioningSolution0) {
        }

        public Builder takeOffAltitude(float f) {
        }
    }

    public interface Callback {
        void onUpdate(RTKState arg1);
    }

    private final float bsAltitude;
    private final LocationCoordinate2D bsLocation;
    private final ReceiverInfo bsReceiverBeiDouInfo;
    private final ReceiverInfo bsReceiverGLONASSInfo;
    private final ReceiverInfo bsReceiverGPSInfo;
    private final ReceiverInfo bsReceiverGalileoInfo;
    private final float distanceToHomePoint;
    private final DataSource distanceToHomePointDataSource;
    private final DJIError error;
    private final float fusionHeading;
    private final float heading;
    private final HeadingSolution headingSolution;
    private final DataSource homePointDataSource;
    private final LocationCoordinate2D homePointLocation;
    private final boolean isHeadingValid;
    private final boolean isRTKBeingUsed;
    private final boolean isTakeoffAltitudeRecorded;
    private final int locating;
    private final LocationStandardDeviation mobileStationStandardDeviation;
    private final float msAntenna1Altitude;
    private final LocationCoordinate2D msAntenna1Location;
    private final float msFusionAltitude;
    private final LocationCoordinate2D msFusionLocation;
    private final ReceiverInfo msReceiver1BeiDouInfo;
    private final ReceiverInfo msReceiver1GLONASSInfo;
    private final ReceiverInfo msReceiver1GPSInfo;
    private final ReceiverInfo msReceiver1GalileoInfo;
    private final ReceiverInfo msReceiver2BeiDouInfo;
    private final ReceiverInfo msReceiver2GLONASSInfo;
    private final ReceiverInfo msReceiver2GPSInfo;
    private final ReceiverInfo msReceiver2GalileoInfo;
    private final PositioningSolution positioningSolution;
    private final int satelliteCount;
    private final float takeOffAltitude;

    public RTKState(Builder rTKState$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getBaseStationAltitude() {
        return this.bsAltitude;
    }

    public LocationCoordinate2D getBaseStationLocation() {
    }

    public ReceiverInfo getBaseStationReceiverBeiDouInfo() {
    }

    public ReceiverInfo getBaseStationReceiverGLONASSInfo() {
    }

    public ReceiverInfo getBaseStationReceiverGPSInfo() {
    }

    public ReceiverInfo getBaseStationReceiverGalileoInfo() {
    }

    public float getDistanceToHomePoint() {
    }

    public DataSource getDistanceToHomePointDataSource() {
    }

    public DJIError getError() {
    }

    public float getFusionHeading() {
    }

    public float getFusionMobileStationAltitude() {
    }

    public LocationCoordinate2D getFusionMobileStationLocation() {
    }

    public float getHeading() {
    }

    public HeadingSolution getHeadingSolution() {
    }

    public DataSource getHomePointDataSource() {
    }

    public LocationCoordinate2D getHomePointLocation() {
    }

    public int getLocating() {
        return this.locating;
    }

    public int getMobileStation1SatelliteCount() {
    }

    public int getMobileStation2SatelliteCount() {
        int v = 0;
        int v1 = this.msReceiver2BeiDouInfo == null ? 0 : this.msReceiver2BeiDouInfo.getSatelliteCount();
        int v2 = this.msReceiver2GLONASSInfo == null ? 0 : this.msReceiver2GLONASSInfo.getSatelliteCount();
        int v3 = this.msReceiver2GPSInfo == null ? 0 : this.msReceiver2GPSInfo.getSatelliteCount();
        ReceiverInfo receiverInfo0 = this.msReceiver2GalileoInfo;
        if(receiverInfo0 != null) {
            v = receiverInfo0.getSatelliteCount();
        }
        return v1 + v2 + v3 + v;
    }

    public float getMobileStationAltitude() {
    }

    public LocationCoordinate2D getMobileStationLocation() {
    }

    public ReceiverInfo getMobileStationReceiver1BeiDouInfo() {
    }

    public ReceiverInfo getMobileStationReceiver1GLONASSInfo() {
    }

    public ReceiverInfo getMobileStationReceiver1GPSInfo() {
    }

    public ReceiverInfo getMobileStationReceiver1GalileoInfo() {
        return this.msReceiver1GalileoInfo;
    }

    public ReceiverInfo getMobileStationReceiver2BeiDouInfo() {
    }

    public ReceiverInfo getMobileStationReceiver2GLONASSInfo() {
    }

    public ReceiverInfo getMobileStationReceiver2GPSInfo() {
    }

    public ReceiverInfo getMobileStationReceiver2GalileoInfo() {
    }

    public LocationStandardDeviation getMobileStationStandardDeviation() {
        return this.mobileStationStandardDeviation;
    }

    public PositioningSolution getPositioningSolution() {
    }

    public int getSatelliteCount() {
    }

    public float getTakeOffAltitude() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isHeadingValid() {
    }

    public boolean isRTKBeingUsed() {
    }

    public boolean isTakeoffAltitudeRecorded() {
        return this.isTakeoffAltitudeRecorded;
    }
}

