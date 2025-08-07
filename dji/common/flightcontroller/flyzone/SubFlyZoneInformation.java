package dji.common.flightcontroller.flyzone;

import dji.common.model.LocationCoordinate2D;
import java.util.List;

public class SubFlyZoneInformation {
    public static final class Builder {
        private int areaID;
        private LocationCoordinate2D center;
        private int maximumFlightHeight;
        private double radius;
        private SubFlyZoneShape shape;
        private List vertices;

        static int access$000(Builder subFlyZoneInformation$Builder0) {
        }

        static SubFlyZoneShape access$100(Builder subFlyZoneInformation$Builder0) {
        }

        static List access$200(Builder subFlyZoneInformation$Builder0) {
        }

        static int access$300(Builder subFlyZoneInformation$Builder0) {
        }

        static LocationCoordinate2D access$400(Builder subFlyZoneInformation$Builder0) {
        }

        static double access$500(Builder subFlyZoneInformation$Builder0) {
        }

        public SubFlyZoneInformation build() {
            return new SubFlyZoneInformation(this, null);
        }

        public Builder coordinate(LocationCoordinate2D locationCoordinate2D0) {
            this.center = locationCoordinate2D0;
            return this;
        }

        public Builder graphic(SubFlyZoneShape subFlyZoneShape0) {
        }

        public Builder maximumFlightHeight(int v) {
            this.maximumFlightHeight = v;
            return this;
        }

        public Builder polygonPoints(List list0) {
        }

        public Builder radius(double f) {
            this.radius = f;
            return this;
        }

        public Builder subAreaID(int v) {
            this.areaID = v;
            return this;
        }
    }

    private int areaID;
    private LocationCoordinate2D center;
    private int maximumFlightHeight;
    private double radius;
    private SubFlyZoneShape shape;
    private List vertices;

    private SubFlyZoneInformation(Builder subFlyZoneInformation$Builder0) {
    }

    SubFlyZoneInformation(Builder subFlyZoneInformation$Builder0, dji.common.flightcontroller.flyzone.SubFlyZoneInformation.1 subFlyZoneInformation$10) {
        this(subFlyZoneInformation$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getAreaID() {
    }

    public LocationCoordinate2D getCenter() {
    }

    public int getMaxFlightHeight() {
    }

    public double getRadius() {
    }

    public SubFlyZoneShape getShape() {
    }

    public List getVertices() {
    }

    @Override
    public int hashCode() {
    }

    class dji.common.flightcontroller.flyzone.SubFlyZoneInformation.1 {
    }

}

