package dji.common.flightcontroller.virtualfence;

public class VirtualFenceArea {
    public static final class Builder {
        private int areaId;
        private AreaShape areaShape;
        private VirtualCircleFenceArea circleFenceArea;
        private int flightHeight;
        private FlightHeightType flightHeightType;
        private boolean isFlightAllowed;
        private VirtualPolygonFenceArea polygonFenceArea;

        static int access$000(Builder virtualFenceArea$Builder0) {
            return virtualFenceArea$Builder0.areaId;
        }

        static boolean access$100(Builder virtualFenceArea$Builder0) {
            return virtualFenceArea$Builder0.isFlightAllowed;
        }

        static FlightHeightType access$200(Builder virtualFenceArea$Builder0) {
            return virtualFenceArea$Builder0.flightHeightType;
        }

        static int access$300(Builder virtualFenceArea$Builder0) {
        }

        static VirtualPolygonFenceArea access$400(Builder virtualFenceArea$Builder0) {
        }

        static VirtualCircleFenceArea access$500(Builder virtualFenceArea$Builder0) {
        }

        static AreaShape access$600(Builder virtualFenceArea$Builder0) {
        }

        public Builder areaId(int v) {
        }

        public Builder areaShape(AreaShape areaShape0) {
        }

        public VirtualFenceArea build() {
            return new VirtualFenceArea(this, null);
        }

        public Builder circleFenceArea(VirtualCircleFenceArea virtualCircleFenceArea0) {
        }

        public Builder flightHeight(int v) {
        }

        public Builder flightHeightType(FlightHeightType flightHeightType0) {
        }

        public Builder isFlightAllowed(boolean z) {
            this.isFlightAllowed = z;
            return this;
        }

        public Builder polygonFenceArea(VirtualPolygonFenceArea virtualPolygonFenceArea0) {
        }
    }

    private int areaId;
    private AreaShape areaShape;
    private VirtualCircleFenceArea circleFenceArea;
    private int flightHeight;
    private FlightHeightType flightHeightType;
    private boolean isFlightAllowed;
    private VirtualPolygonFenceArea polygonFenceArea;

    private VirtualFenceArea(Builder virtualFenceArea$Builder0) {
    }

    VirtualFenceArea(Builder virtualFenceArea$Builder0, dji.common.flightcontroller.virtualfence.VirtualFenceArea.1 virtualFenceArea$10) {
    }

    public int getAreaId() {
    }

    public AreaShape getAreaShape() {
    }

    public VirtualCircleFenceArea getCircleFenceArea() {
        return this.circleFenceArea;
    }

    public int getFlightHeight() {
    }

    public FlightHeightType getFlightHeightType() {
    }

    public VirtualPolygonFenceArea getPolygonFenceArea() {
    }

    public boolean isFlightAllowed() {
        return this.isFlightAllowed;
    }

    class dji.common.flightcontroller.virtualfence.VirtualFenceArea.1 {
    }

}

