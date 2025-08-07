package com.dji.industry.pilot.data.repository.mapper;

import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.domain.model.AircraftBindingStatus;
import com.dji.industry.pilot.domain.model.AppActivationState;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraAperture;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraExposureCompensation;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraExposureMode;
import com.dji.industry.pilot.domain.model.CameraSetting.Orientation;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalProfile;
import com.dji.industry.pilot.domain.model.FlightControllerState;
import com.dji.industry.pilot.domain.model.GimbalStateModel;
import com.dji.industry.pilot.domain.model.HDInterference;
import com.dji.industry.pilot.domain.model.IMUState;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.industry.pilot.domain.model.LogicMessage;
import com.dji.industry.pilot.domain.model.PayloadDeviceType;
import com.dji.industry.pilot.domain.model.RcMasterSlaverState;
import com.dji.industry.pilot.domain.model.RcResponseForGimbalControl;
import com.dji.industry.pilot.domain.model.RemoteVideoPlayState;
import com.dji.industry.pilot.domain.model.SDCardState;
import com.dji.industry.pilot.domain.model.StabilizationState;
import com.dji.industry.pilot.domain.model.TemperatureAggregation;
import com.dji.industry.pilot.domain.model.UserAccountState;
import dji.common.airlink.ChannelInterference;
import dji.common.airlink.FrequencyInterference;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.StorageState;
import dji.common.camera.ThermalAreaTemperatureAggregations;
import dji.common.flightcontroller.IOStateOnBoard;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.gimbal.GimbalState;
import dji.common.model.LocationCoordinate2D;
import dji.common.realname.AircraftBindingState;
import dji.common.remotecontroller.MasterSlaveState;
import dji.common.remotecontroller.ResponseForGimbalControl;
import dji.internal.logics.Message;
import dji.sdk.media.MediaManager.VideoPlaybackState;
import java.util.List;

public class AircraftDataMapper {
    public static IOStateOnBoard Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    public static PayloadDeviceType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.payload.PayloadDeviceType payloadDeviceType0) {
    }

    public static IOStatesOnBoard Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0) {
    }

    public static AircraftBindingStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingState aircraftBindingState0) {
    }

    public static AppActivationState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.realname.AppActivationState appActivationState0) {
    }

    public static ThermalProfile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.camera.SettingsDefinitions.ThermalProfile settingsDefinitions$ThermalProfile0) {
    }

    public static GimbalStateModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalState gimbalState0) {
    }

    public static LogicMessage Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    public static RemoteVideoPlayState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackState mediaManager$VideoPlaybackState0) {
    }

    public static SDCardState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageState storageState0) {
        if(storageState0 == null) {
            return null;
        }
        SDCardState sDCardState0 = new SDCardState();
        sDCardState0.da(storageState0.isInitializing());
        sDCardState0.setHasError(storageState0.hasError());
        sDCardState0.setReadOnly(storageState0.isReadOnly());
        sDCardState0.db(storageState0.isInvalidFormat());
        sDCardState0.dc(storageState0.isFormatted());
        sDCardState0.dd(storageState0.isFormatting());
        sDCardState0.de(storageState0.isFull());
        sDCardState0.df(storageState0.isVerified());
        sDCardState0.dg(storageState0.isInserted());
        sDCardState0.mx(storageState0.getTotalSpaceInMB());
        sDCardState0.my(storageState0.getRemainingSpaceInMB());
        sDCardState0.QQO(storageState0.getAvailableCaptureCount());
        sDCardState0.mz(storageState0.getAvailableRecordingTimeInSeconds());
        return sDCardState0;
    }

    public static TemperatureAggregation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalAreaTemperatureAggregations thermalAreaTemperatureAggregations0) {
    }

    public static ResponseForGimbalControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcResponseForGimbalControl rcResponseForGimbalControl0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeFrequencyBand[] arr_lightbridgeFrequencyBand) {
    }

    public static CameraAperture Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0) {
    }

    public static CameraExposureCompensation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation settingsDefinitions$ExposureCompensation0) {
    }

    public static CameraExposureMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode settingsDefinitions$ExposureMode0) {
    }

    public static Orientation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.camera.SettingsDefinitions.Orientation settingsDefinitions$Orientation0) {
    }

    public static FlightControllerState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.flightcontroller.FlightControllerState flightControllerState0) {
        if(flightControllerState0 == null) {
            return null;
        }
        FlightControllerState flightControllerState1 = new FlightControllerState();
        flightControllerState1.setGoingHome(flightControllerState0.isGoingHome());
        flightControllerState1.cE(flightControllerState0.isMultipleModeOpen());
        flightControllerState1.cF(flightControllerState0.hasReachedMaxFlightHeight());
        flightControllerState1.cG(flightControllerState0.hasReachedMaxFlightRadius());
        flightControllerState1.cH(flightControllerState0.isHomeLocationSet());
        flightControllerState1.cI(flightControllerState0.isFailsafeEnabled());
        flightControllerState1.cJ(flightControllerState0.areMotorsOn());
        flightControllerState1.setUltrasonicBeingUsed(flightControllerState0.isUltrasonicBeingUsed());
        flightControllerState1.setIMUPreheating(flightControllerState0.isIMUPreheating());
        flightControllerState1.cK(flightControllerState0.isVisionPositioningSensorBeingUsed());
        flightControllerState1.setFlying(flightControllerState0.isFlying());
        flightControllerState1.cL(flightControllerState0.isLandingConfirmationNeeded());
        flightControllerState1.setGoHomeHeight(flightControllerState0.getGoHomeHeight());
        flightControllerState1.setAircraftHeadDirection(flightControllerState0.getAircraftHeadDirection());
        flightControllerState1.lU(flightControllerState0.getFlightTimeInSeconds());
        flightControllerState1.Llllllllllll(flightControllerState0.getUltrasonicHeightInMeters());
        flightControllerState1.setVelocityX(flightControllerState0.getVelocityX());
        flightControllerState1.setVelocityY(flightControllerState0.getVelocityY());
        flightControllerState1.setVelocityZ(flightControllerState0.getVelocityZ());
        flightControllerState1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftDataMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerState0.getHomeLocation()));
        flightControllerState1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftDataMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerState0.getAircraftLocation()));
        return flightControllerState1;
    }

    public static HDInterference Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelInterference channelInterference0) {
    }

    public static HDInterference Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrequencyInterference frequencyInterference0) {
    }

    public static IMUState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.flightcontroller.imu.IMUState iMUState0) {
    }

    public static Location2D Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0) {
    }

    public static Location3D Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0) {
        return locationCoordinate3D0 == null ? null : new Location3D(locationCoordinate3D0.getLatitude(), locationCoordinate3D0.getLongitude(), locationCoordinate3D0.getAltitude());
    }

    public static RcMasterSlaverState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MasterSlaveState masterSlaveState0) {
    }

    public static StabilizationState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.camera.StabilizationState stabilizationState0) {
    }

    public static UserAccountState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.useraccount.UserAccountState userAccountState0) {
        return userAccountState0 == null ? UserAccountState.UNKNOWN : UserAccountState.find(userAccountState0.value());
    }

    public static Aperture Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraAperture cameraSetting$CameraAperture0) {
        return cameraSetting$CameraAperture0 == null ? Aperture.UNKNOWN : Aperture.find(cameraSetting$CameraAperture0.value());
    }

    public static ExposureCompensation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraExposureCompensation cameraSetting$CameraExposureCompensation0) {
    }

    public static ExposureMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraExposureMode cameraSetting$CameraExposureMode0) {
    }

    public static dji.common.camera.SettingsDefinitions.Orientation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Orientation cameraSetting$Orientation0) {
    }

    public static CameraAperture[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture[] arr_settingsDefinitions$Aperture) {
    }

    public static CameraExposureCompensation[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation[] arr_settingsDefinitions$ExposureCompensation) {
    }

    public static Orientation[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.camera.SettingsDefinitions.Orientation[] arr_settingsDefinitions$Orientation) {
    }

    public static HDInterference[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelInterference[] arr_channelInterference) {
    }

    public static HDInterference[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrequencyInterference[] arr_frequencyInterference) {
    }

    class com.dji.industry.pilot.data.repository.mapper.AircraftDataMapper.1 {
        static final int[] cSi;

        static {
        }
    }

}

