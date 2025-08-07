package com.dji.industry.pilot.missionflight.waypoint.utils;

import com.dji.industry.pilot.data.cache.converter.PreciseShotInfo;
import dji.common.mission.waypointv2.Action.ActionTypes.ActionActuatorType;
import dji.common.mission.waypointv2.Action.ActionTypes.AircraftControlType;
import dji.common.mission.waypointv2.Action.ActionTypes.NavigationType;
import dji.common.mission.waypointv2.Action.WaypointActuator.Builder;
import dji.common.mission.waypointv2.Action.WaypointActuator;
import dji.common.mission.waypointv2.Action.WaypointTrigger;

public class ActionUtils {
    public static WaypointActuator Kkkkkkkkk(String s, int v) {
    }

    public static WaypointActuator Kkkkkkkkkk(String s, int v) {
    }

    public static WaypointActuator L(float f) {
        return new Builder().setActuatorType(ActionActuatorType.AIRCRAFT_CONTROL).setAircraftControlActuatorParam(new dji.common.mission.waypointv2.Action.WaypointAircraftControlParam.Builder().setAircraftControlType(AircraftControlType.ROTATE_YAW).setRotateYawParam(new dji.common.mission.waypointv2.Action.WaypointAircraftControlRotateYawParam.Builder().setYawAngle(f).setRelative(false).build()).build()).build();
    }

    public static WaypointTrigger U(int v, int v1) {
    }

    public static WaypointTrigger V(int v, int v1) {
    }

    public static WaypointActuator W(int v, int v1) {
    }

    public static WaypointActuator Wwwwwww(int v, int v1, int v2, int v3) {
    }

    public static WaypointTrigger Wwwwwww(int v, float f) {
    }

    public static WaypointTrigger Wwwwwwww(int v, float f) {
    }

    public static WaypointActuator Wwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    public static WaypointActuator Wwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    public static WaypointActuator Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    public static WaypointActuator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseShotInfo preciseShotInfo0, int v) {
        return new Builder().setActuatorType(ActionActuatorType.NAVIGATION).setActuatorIndex(0).setSubActuatorIndex(0).setNavigationActionParam(new dji.common.mission.waypointv2.Action.WaypointNavigationActionParam.Builder().type(NavigationType.ACCURATE_SHOOT_PHOTO).param(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.Builder().imageWidth(((float)preciseShotInfo0.getImageWidth())).imageHeight(((float)preciseShotInfo0.getImageHeight())).cameraStateInfo(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoCameraStateInfo.Builder().AFPosition(preciseShotInfo0.getAfPosition()).focalDistance(preciseShotInfo0.getFocalDistance()).build()).gimbalStateInfo(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoGimbalStateInfo.Builder().pitch(preciseShotInfo0.getGimbalPitch()).roll(preciseShotInfo0.getGimbalRoll()).yaw(preciseShotInfo0.getGimbalYaw()).build()).deviceInfo(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoDeviceInfo.Builder().cameraType(preciseShotInfo0.getCameraType()).gimbalPort(preciseShotInfo0.getGimbalPort()).build()).fileInfo(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoFileInfo.Builder().fileName(preciseShotInfo0.getCacheFileName()).fileNameLength(preciseShotInfo0.getCacheFileName().length()).fileSize(((int)preciseShotInfo0.getFileSize())).build()).targetRect(new dji.common.mission.waypointv2.Action.NavigationAccurateShootPhotoOperationParam.AccurateShootPhotoTargetRect.Builder().width(preciseShotInfo0.getCropWidth()).height(preciseShotInfo0.getCropHeight()).positionX(preciseShotInfo0.getCropPosX()).positionY(preciseShotInfo0.getCropPosY()).angle(preciseShotInfo0.getCropAngle()).build()).actionID(v).build()).build()).build();
    }

    public static WaypointActuator bvD() {
    }

    public static WaypointActuator bvE() {
    }

    public static WaypointTrigger tZ(int v) {
    }

    public static WaypointTrigger ua(int v) {
    }

    public static WaypointTrigger ub(int v) {
    }

    public static WaypointTrigger uc(int v) {
    }

    public static WaypointActuator ud(int v) {
    }

    public static WaypointActuator ue(int v) {
    }

    public static WaypointActuator uf(int v) {
    }
}

