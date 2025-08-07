package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataFlightGetVFenceData extends DataBase implements DJIDataSyncListener {
    public static final class VirtualFenceArea {
        public static final class Builder {
            private int areaId;
            private AreaShape areaShape;
            private VirtualCircleFenceArea circleFenceArea;
            private int flightHeight;
            private FlightHeightType flightHeightType;
            private boolean isFlightAllowed;
            private VirtualPolygonFenceArea polygonFenceArea;

            static int access$000(Builder dataFlightGetVFenceData$VirtualFenceArea$Builder0) {
            }

            static boolean access$100(Builder dataFlightGetVFenceData$VirtualFenceArea$Builder0) {
            }

            static FlightHeightType access$200(Builder dataFlightGetVFenceData$VirtualFenceArea$Builder0) {
                return dataFlightGetVFenceData$VirtualFenceArea$Builder0.flightHeightType;
            }

            static int access$300(Builder dataFlightGetVFenceData$VirtualFenceArea$Builder0) {
            }

            static VirtualPolygonFenceArea access$400(Builder dataFlightGetVFenceData$VirtualFenceArea$Builder0) {
            }

            static VirtualCircleFenceArea access$500(Builder dataFlightGetVFenceData$VirtualFenceArea$Builder0) {
            }

            static AreaShape access$600(Builder dataFlightGetVFenceData$VirtualFenceArea$Builder0) {
            }

            public Builder areaId(int v) {
            }

            public Builder areaShape(AreaShape dataFlightSetVFenceData$AreaShape0) {
                this.areaShape = dataFlightSetVFenceData$AreaShape0;
                return this;
            }

            public VirtualFenceArea build() {
            }

            public Builder circleFenceArea(VirtualCircleFenceArea dataFlightSetVFenceData$VirtualCircleFenceArea0) {
            }

            public Builder flightHeight(int v) {
            }

            public Builder flightHeightType(FlightHeightType dataFlightSetVFenceData$FlightHeightType0) {
            }

            public Builder isFlightAllowed(boolean z) {
            }

            public Builder polygonFenceArea(VirtualPolygonFenceArea dataFlightSetVFenceData$VirtualPolygonFenceArea0) {
            }
        }

        private int areaId;
        private AreaShape areaShape;
        private VirtualCircleFenceArea circleFenceArea;
        private int flightHeight;
        private FlightHeightType flightHeightType;
        private boolean isFlightAllowed;
        private VirtualPolygonFenceArea polygonFenceArea;

        private VirtualFenceArea(Builder dataFlightGetVFenceData$VirtualFenceArea$Builder0) {
        }

        VirtualFenceArea(Builder dataFlightGetVFenceData$VirtualFenceArea$Builder0, dji.midware.data.model.P3.DataFlightGetVFenceData.1 dataFlightGetVFenceData$10) {
        }

        public int getAreaId() {
        }

        public AreaShape getAreaShape() {
        }

        public VirtualCircleFenceArea getCircleFenceArea() {
        }

        public int getFlightHeight() {
            return this.flightHeight;
        }

        public FlightHeightType getFlightHeightType() {
            return this.flightHeightType;
        }

        public VirtualPolygonFenceArea getPolygonFenceArea() {
        }

        public boolean isFlightAllowed() {
            return this.isFlightAllowed;
        }
    }

    private static final int FLIGHT_HEIGHT_TYPE;
    private static final int IS_ALLOWABLE;
    private static final int SHAPE;
    private static DataFlightGetVFenceData mInstance;
    private boolean shouldGet;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlightGetVFenceData getInstance() {
    }

    public boolean getRspResult() {
    }

    public int getVersion() {
    }

    public List getVirtualFenceArea() {
    }

    public int getVirtualFenceAreaCount() {
    }

    public boolean isVFenceEnabled() {
    }

    public DataFlightGetVFenceData setGet(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.P3.DataFlightGetVFenceData.1 {
    }

}

