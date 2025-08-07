package dji.common.flightcontroller;

import dji.common.model.LocationCoordinate2D;

public class FlightControllerState {
    public interface Callback {
        void onUpdate(FlightControllerState arg1);
    }

    private boolean activeBrakeEngaged;
    private int aircraftHeadDirection;
    private LocationCoordinate3D aircraftLocation;
    private Attitude attitude;
    private BatteryThresholdBehavior batteryThresholdBehavior;
    private boolean doesUltrasonicHaveError;
    private int flightCount;
    private int flightLogIndex;
    private FlightMode flightMode;
    private String flightModeString;
    private int flightTimeInSeconds;
    private FlightWindWarning flightWindWarning;
    private GoHomeAssessment goHomeAssessment;
    private GoHomeExecutionState goHomeExecutionState;
    private int goHomeHeight;
    private GPSSignalLevel gpsSignalLevel;
    private boolean hasReachedMaxFlightHeight;
    private boolean hasReachedMaxFlightRadius;
    private LocationCoordinate2D homeLocation;
    private boolean isFailsafeEnabled;
    private boolean isFlying;
    private boolean isGoingHome;
    private boolean isHomeLocationSet;
    private boolean isIMUPreheating;
    private boolean isLowerThanBatteryWarningThreshold;
    private boolean isLowerThanSeriousBatteryWarningThreshold;
    private boolean isMultipModeOpen;
    private boolean isUltrasonicBeingUsed;
    private boolean isVisionPositioningSensorBeingUsed;
    private boolean islandingConfirmationNeeded;
    private boolean motorsOn;
    private FlightOrientationMode orientationMode;
    private int satelliteCount;
    private float takeoffLocationAltitude;
    private float ultrasonicHeightInMeters;
    private float velocityX;
    private float velocityY;
    private float velocityZ;

    public boolean areMotorsOn() {
    }

    public boolean doesUltrasonicHaveError() {
        return this.doesUltrasonicHaveError;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(this.isGoingHome != ((FlightControllerState)object0).isGoingHome) {
                return false;
            }
            if(this.activeBrakeEngaged != ((FlightControllerState)object0).activeBrakeEngaged) {
                return false;
            }
            if(this.isMultipModeOpen != ((FlightControllerState)object0).isMultipModeOpen) {
                return false;
            }
            if(this.hasReachedMaxFlightHeight != ((FlightControllerState)object0).hasReachedMaxFlightHeight) {
                return false;
            }
            if(this.hasReachedMaxFlightRadius != ((FlightControllerState)object0).hasReachedMaxFlightRadius) {
                return false;
            }
            if(this.isHomeLocationSet != ((FlightControllerState)object0).isHomeLocationSet) {
                return false;
            }
            if(this.isFailsafeEnabled != ((FlightControllerState)object0).isFailsafeEnabled) {
                return false;
            }
            if(this.motorsOn != ((FlightControllerState)object0).motorsOn) {
                return false;
            }
            if(this.isUltrasonicBeingUsed != ((FlightControllerState)object0).isUltrasonicBeingUsed) {
                return false;
            }
            if(this.isIMUPreheating != ((FlightControllerState)object0).isIMUPreheating) {
                return false;
            }
            if(this.isVisionPositioningSensorBeingUsed != ((FlightControllerState)object0).isVisionPositioningSensorBeingUsed) {
                return false;
            }
            if(this.doesUltrasonicHaveError != ((FlightControllerState)object0).doesUltrasonicHaveError) {
                return false;
            }
            if(this.isFlying != ((FlightControllerState)object0).isFlying) {
                return false;
            }
            if(this.goHomeHeight != ((FlightControllerState)object0).goHomeHeight) {
                return false;
            }
            if(this.aircraftHeadDirection != ((FlightControllerState)object0).aircraftHeadDirection) {
                return false;
            }
            if(Float.compare(((FlightControllerState)object0).ultrasonicHeightInMeters, this.ultrasonicHeightInMeters) != 0) {
                return false;
            }
            if(Float.compare(((FlightControllerState)object0).takeoffLocationAltitude, this.takeoffLocationAltitude) != 0) {
                return false;
            }
            if(this.satelliteCount != ((FlightControllerState)object0).satelliteCount) {
                return false;
            }
            if(this.flightCount != ((FlightControllerState)object0).flightCount) {
                return false;
            }
            if(this.flightLogIndex != ((FlightControllerState)object0).flightLogIndex) {
                return false;
            }
            if(Float.compare(((FlightControllerState)object0).velocityX, this.velocityX) != 0) {
                return false;
            }
            if(Float.compare(((FlightControllerState)object0).velocityY, this.velocityY) != 0) {
                return false;
            }
            if(Float.compare(((FlightControllerState)object0).velocityZ, this.velocityZ) != 0) {
                return false;
            }
            if(this.flightTimeInSeconds != ((FlightControllerState)object0).flightTimeInSeconds) {
                return false;
            }
            if(this.isLowerThanBatteryWarningThreshold != ((FlightControllerState)object0).isLowerThanBatteryWarningThreshold) {
                return false;
            }
            if(this.isLowerThanSeriousBatteryWarningThreshold != ((FlightControllerState)object0).isLowerThanSeriousBatteryWarningThreshold) {
                return false;
            }
            if(this.islandingConfirmationNeeded != ((FlightControllerState)object0).islandingConfirmationNeeded) {
                return false;
            }
            if(this.orientationMode != ((FlightControllerState)object0).orientationMode) {
                return false;
            }
            Attitude attitude0 = this.attitude;
            if(attitude0 != null) {
                if(attitude0.equals(((FlightControllerState)object0).attitude)) {
                    goto label_65;
                }
                return false;
            }
            if(((FlightControllerState)object0).attitude != null) {
                return false;
            }
        label_65:
            if(this.goHomeExecutionState != ((FlightControllerState)object0).goHomeExecutionState) {
                return false;
            }
            if(this.gpsSignalLevel != ((FlightControllerState)object0).gpsSignalLevel) {
                return false;
            }
            LocationCoordinate2D locationCoordinate2D0 = this.homeLocation;
            if(locationCoordinate2D0 != null) {
                if(locationCoordinate2D0.equals(((FlightControllerState)object0).homeLocation)) {
                    goto label_75;
                }
                return false;
            }
            if(((FlightControllerState)object0).homeLocation != null) {
                return false;
            }
        label_75:
            LocationCoordinate3D locationCoordinate3D0 = this.aircraftLocation;
            if(locationCoordinate3D0 != null) {
                if(locationCoordinate3D0.equals(((FlightControllerState)object0).aircraftLocation)) {
                    goto label_81;
                }
                return false;
            }
            if(((FlightControllerState)object0).aircraftLocation != null) {
                return false;
            }
        label_81:
            if(this.flightMode != ((FlightControllerState)object0).flightMode) {
                return false;
            }
            GoHomeAssessment goHomeAssessment0 = this.goHomeAssessment;
            if(goHomeAssessment0 != null) {
                if(goHomeAssessment0.equals(((FlightControllerState)object0).goHomeAssessment)) {
                    goto label_89;
                }
                return false;
            }
            if(((FlightControllerState)object0).goHomeAssessment != null) {
                return false;
            }
        label_89:
            String s = this.flightModeString;
            if(s != null) {
                if(s.equals(((FlightControllerState)object0).flightModeString)) {
                    return this.batteryThresholdBehavior != ((FlightControllerState)object0).batteryThresholdBehavior ? false : this.flightWindWarning == ((FlightControllerState)object0).flightWindWarning;
                }
                return false;
            }
            if(((FlightControllerState)object0).flightModeString != null) {
                return false;
            }
            return this.batteryThresholdBehavior != ((FlightControllerState)object0).batteryThresholdBehavior ? false : this.flightWindWarning == ((FlightControllerState)object0).flightWindWarning;
        }
        return false;
    }

    public int getAircraftHeadDirection() {
    }

    public LocationCoordinate3D getAircraftLocation() {
    }

    public Attitude getAttitude() {
        return this.attitude;
    }

    public BatteryThresholdBehavior getBatteryThresholdBehavior() {
        return this.batteryThresholdBehavior;
    }

    public int getFlightCount() {
    }

    public int getFlightLogIndex() {
    }

    public FlightMode getFlightMode() {
        return this.flightMode;
    }

    public String getFlightModeString() {
    }

    public int getFlightTimeInSeconds() {
        return this.flightTimeInSeconds;
    }

    public FlightWindWarning getFlightWindWarning() {
    }

    public GPSSignalLevel getGPSSignalLevel() {
    }

    public GoHomeAssessment getGoHomeAssessment() {
        return this.goHomeAssessment == null ? new Builder().build() : this.goHomeAssessment;
    }

    public GoHomeExecutionState getGoHomeExecutionState() {
    }

    public int getGoHomeHeight() {
        return this.goHomeHeight;
    }

    public LocationCoordinate2D getHomeLocation() {
    }

    public FlightOrientationMode getOrientationMode() {
    }

    public int getSatelliteCount() {
    }

    public float getTakeoffLocationAltitude() {
    }

    public float getUltrasonicHeightInMeters() {
    }

    public float getVelocityX() {
    }

    public float getVelocityY() {
    }

    public float getVelocityZ() {
    }

    public boolean hasReachedMaxFlightHeight() {
    }

    public boolean hasReachedMaxFlightRadius() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isActiveBrakeEngaged() {
    }

    public boolean isFailsafeEnabled() {
    }

    public boolean isFlying() {
    }

    public boolean isGoingHome() {
    }

    public boolean isHomeLocationSet() {
    }

    public boolean isIMUPreheating() {
    }

    public boolean isLandingConfirmationNeeded() {
    }

    public boolean isLowerThanBatteryWarningThreshold() {
    }

    public boolean isLowerThanSeriousBatteryWarningThreshold() {
    }

    public boolean isMultipleModeOpen() {
    }

    public boolean isUltrasonicBeingUsed() {
    }

    public boolean isVisionPositioningSensorBeingUsed() {
        return this.isVisionPositioningSensorBeingUsed;
    }

    public void setActiveBrakeEngaged(boolean z) {
        this.activeBrakeEngaged = z;
    }

    public void setAircraftHeadDirection(int v) {
    }

    public void setAircraftLocation(LocationCoordinate3D locationCoordinate3D0) {
    }

    public void setAttitude(Attitude attitude0) {
    }

    public void setBatteryThresholdBehavior(BatteryThresholdBehavior batteryThresholdBehavior0) {
    }

    public void setDoesUltrasonicHaveError(boolean z) {
        this.doesUltrasonicHaveError = z;
    }

    public void setFailsafeEnabled(boolean z) {
        this.isFailsafeEnabled = z;
    }

    public void setFlightCount(int v) {
    }

    public void setFlightLogIndex(int v) {
    }

    public void setFlightMode(FlightMode flightMode0) {
    }

    public void setFlightModeString(String s) {
    }

    public void setFlightTimeInSeconds(int v) {
    }

    public void setFlightWindWarning(FlightWindWarning flightWindWarning0) {
    }

    public void setFlying(boolean z) {
    }

    public void setGPSSignalLevel(GPSSignalLevel gPSSignalLevel0) {
        this.gpsSignalLevel = gPSSignalLevel0;
    }

    public void setGoHomeAssessment(GoHomeAssessment goHomeAssessment0) {
        this.goHomeAssessment = goHomeAssessment0;
    }

    public void setGoHomeExecutionState(GoHomeExecutionState goHomeExecutionState0) {
    }

    public void setGoHomeHeight(int v) {
    }

    public void setGoingHome(boolean z) {
    }

    public void setHasReachedMaxFlightHeight(boolean z) {
    }

    public void setHasReachedMaxFlightRadius(boolean z) {
        this.hasReachedMaxFlightRadius = z;
    }

    public void setHomeLocation(LocationCoordinate2D locationCoordinate2D0) {
    }

    public void setHomeLocationSet(boolean z) {
        this.isHomeLocationSet = z;
    }

    public void setIMUPreheating(boolean z) {
    }

    public void setIslandingConfirmationNeeded(boolean z) {
    }

    public void setLowerThanBatteryWarningThreshold(boolean z) {
    }

    public void setLowerThanSeriousBatteryWarningThreshold(boolean z) {
    }

    public void setMotorsOn(boolean z) {
        this.motorsOn = z;
    }

    public void setMultipModeOpen(boolean z) {
    }

    public void setOrientationMode(FlightOrientationMode flightOrientationMode0) {
    }

    public void setSatelliteCount(int v) {
    }

    public void setTakeoffLocationAltitude(float f) {
    }

    public void setUltrasonicBeingUsed(boolean z) {
    }

    public void setUltrasonicHeightInMeters(float f) {
    }

    public void setVelocityX(float f) {
    }

    public void setVelocityY(float f) {
    }

    public void setVelocityZ(float f) {
    }

    public void setVisionPositioningSensorBeingUsed(boolean z) {
    }

    @Override
    public String toString() {
    }
}

