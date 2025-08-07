package dji.common.flightcontroller.rtk;

import dji.common.error.DJIRTKNetworkServiceError;

public class NetworkServiceState {
    public interface Callback {
        void onNetworkServiceStateUpdate(NetworkServiceState arg1);
    }

    private final NetworkServiceChannelState channelState;
    private final DJIRTKNetworkServiceError error;

    public NetworkServiceState(NetworkServiceChannelState networkServiceChannelState0, DJIRTKNetworkServiceError dJIRTKNetworkServiceError0) {
        this.channelState = networkServiceChannelState0;
        this.error = dJIRTKNetworkServiceError0;
    }

    public NetworkServiceChannelState getChannelState() {
    }

    public DJIRTKNetworkServiceError getError() {
    }
}

