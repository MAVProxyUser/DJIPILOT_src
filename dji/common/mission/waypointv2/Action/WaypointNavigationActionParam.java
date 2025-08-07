package dji.common.mission.waypointv2.Action;

public class WaypointNavigationActionParam {
    public static final class Builder {
        private NavigationAccurateShootPhotoOperationParam param;
        private NavigationType type;

        static NavigationType access$000(Builder waypointNavigationActionParam$Builder0) {
            return waypointNavigationActionParam$Builder0.type;
        }

        static NavigationAccurateShootPhotoOperationParam access$100(Builder waypointNavigationActionParam$Builder0) {
            return waypointNavigationActionParam$Builder0.param;
        }

        public WaypointNavigationActionParam build() {
        }

        public Builder param(NavigationAccurateShootPhotoOperationParam navigationAccurateShootPhotoOperationParam0) {
            this.param = navigationAccurateShootPhotoOperationParam0;
            return this;
        }

        public Builder type(NavigationType actionTypes$NavigationType0) {
            this.type = actionTypes$NavigationType0;
            return this;
        }
    }

    private NavigationAccurateShootPhotoOperationParam param;
    private NavigationType type;

    private WaypointNavigationActionParam(Builder waypointNavigationActionParam$Builder0) {
    }

    WaypointNavigationActionParam(Builder waypointNavigationActionParam$Builder0, dji.common.mission.waypointv2.Action.WaypointNavigationActionParam.1 waypointNavigationActionParam$10) {
    }

    public NavigationAccurateShootPhotoOperationParam getParam() {
    }

    public NavigationType getType() {
    }

    class dji.common.mission.waypointv2.Action.WaypointNavigationActionParam.1 {
    }

}

