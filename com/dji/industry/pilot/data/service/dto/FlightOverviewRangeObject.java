package com.dji.industry.pilot.data.service.dto;

import com.dji.industry.pilot.data.cache.po.FlightOverviewRangeEntity;
import java.util.ArrayList;
import java.util.List;

public class FlightOverviewRangeObject {
    public static class DroneList {
        private String boardNum;
        private List countryList;
        private int droneType;
        private float flyHeight;
        private long flyHeightDate;
        private float maxFlyDistance;
        private long maxFlyDistanceDate;
        private long maxFlyTime;
        private long maxFlyTimeDate;
        private float maxHeight;
        private long maxHeightDate;
        private float maxHorizontalSpeed;
        private long maxHorizontalSpeedDate;
        private float maxVerticalSpeed;
        private long maxVerticalSpeedDate;
        private float takeOffAltitude;
        private long takeOffAltitudeDate;
        private int totalFlyCount;
        private float totalFlyDistance;
        private float totalFlyTime;

        static String access$000(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static List access$100(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static long access$1000(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static float access$1100(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static long access$1200(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static float access$1300(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static long access$1400(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static float access$1500(DroneList flightOverviewRangeObject$DroneList0) {
            return flightOverviewRangeObject$DroneList0.takeOffAltitude;
        }

        static long access$1600(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static int access$1700(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static float access$1800(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static float access$1900(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static int access$200(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static float access$300(DroneList flightOverviewRangeObject$DroneList0) {
            return flightOverviewRangeObject$DroneList0.flyHeight;
        }

        static long access$400(DroneList flightOverviewRangeObject$DroneList0) {
            return flightOverviewRangeObject$DroneList0.flyHeightDate;
        }

        static float access$500(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static long access$600(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static long access$700(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static long access$800(DroneList flightOverviewRangeObject$DroneList0) {
        }

        static float access$900(DroneList flightOverviewRangeObject$DroneList0) {
        }

        public String getBoardNum() {
            return this.boardNum;
        }

        public List getCountryList() {
        }

        public int getDroneType() {
        }

        public float getFlyHeight() {
        }

        public long getFlyHeightDate() {
            return this.flyHeightDate;
        }

        public float getMaxFlyDistance() {
        }

        public long getMaxFlyDistanceDate() {
        }

        public long getMaxFlyTime() {
            return this.maxFlyTime;
        }

        public long getMaxFlyTimeDate() {
        }

        public float getMaxHeight() {
        }

        public long getMaxHeightDate() {
            return this.maxHeightDate;
        }

        public float getMaxHorizontalSpeed() {
        }

        public long getMaxHorizontalSpeedDate() {
        }

        public float getMaxVerticalSpeed() {
            return this.maxVerticalSpeed;
        }

        public long getMaxVerticalSpeedDate() {
        }

        public float getTakeOffAltitude() {
        }

        public long getTakeOffAltitudeDate() {
        }

        public int getTotalFlyCount() {
        }

        public float getTotalFlyDistance() {
        }

        public float getTotalFlyTime() {
            return this.totalFlyTime;
        }

        public void setBoardNum(String s) {
        }

        public void setCountryList(List list0) {
        }

        public void setDroneType(int v) {
            this.droneType = v;
        }

        public void setFlyHeight(float f) {
        }

        public void setFlyHeightDate(long v) {
        }

        public void setMaxFlyDistance(float f) {
        }

        public void setMaxFlyDistanceDate(long v) {
        }

        public void setMaxFlyTime(long v) {
        }

        public void setMaxFlyTimeDate(long v) {
        }

        public void setMaxHeight(float f) {
            this.maxHeight = f;
        }

        public void setMaxHeightDate(long v) {
            this.maxHeightDate = v;
        }

        public void setMaxHorizontalSpeed(float f) {
        }

        public void setMaxHorizontalSpeedDate(long v) {
            this.maxHorizontalSpeedDate = v;
        }

        public void setMaxVerticalSpeed(float f) {
        }

        public void setMaxVerticalSpeedDate(long v) {
        }

        public void setTakeOffAltitude(float f) {
        }

        public void setTakeOffAltitudeDate(long v) {
        }

        public void setTotalFlyCount(int v) {
        }

        public void setTotalFlyDistance(float f) {
        }

        public void setTotalFlyTime(float f) {
        }
    }

    private List droneList;
    private String email;

    public List getDroneList() {
    }

    public String getEmail() {
    }

    public void setDroneList(List list0) {
    }

    public void setEmail(String s) {
    }

    public List toEntity() {
        List list0 = new ArrayList();
        if(this.droneList != null && !this.droneList.isEmpty()) {
            for(Object object0: this.droneList) {
                FlightOverviewRangeEntity flightOverviewRangeEntity0 = new FlightOverviewRangeEntity();
                flightOverviewRangeEntity0.setEmail(this.email);
                flightOverviewRangeEntity0.setBoardNum(DroneList.access$000(((DroneList)object0)));
                flightOverviewRangeEntity0.setCountryList(DroneList.access$100(((DroneList)object0)));
                flightOverviewRangeEntity0.Wwwwwwwwwwwww(Integer.valueOf(DroneList.access$200(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(DroneList.access$300(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwww(Long.valueOf(DroneList.access$400(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(DroneList.access$500(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwww(Long.valueOf(DroneList.access$600(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwww(Long.valueOf(DroneList.access$700(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwww(Long.valueOf(DroneList.access$800(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(DroneList.access$900(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwww(Long.valueOf(DroneList.access$1000(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(DroneList.access$1100(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwww(Long.valueOf(DroneList.access$1200(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(DroneList.access$1300(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwww(Long.valueOf(DroneList.access$1400(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(DroneList.access$1500(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwww(Long.valueOf(DroneList.access$1600(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwwww(Integer.valueOf(DroneList.access$1700(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(DroneList.access$1800(((DroneList)object0))));
                flightOverviewRangeEntity0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(DroneList.access$1900(((DroneList)object0))));
                list0.add(flightOverviewRangeEntity0);
            }
        }
        return list0;
    }
}

