package djimrtc.natives.receiver;

public interface MRTCEventCallback {
    void onCtrlStreamEvent(MRTCCtrlStreamEvent arg1);

    void onMRTCCtrlPtzEvent(MRTCCtrlPtzEvent arg1);

    void onMRTCLiveStatusEvent(MRTCLiveStatus arg1);

    void onMRTCLiveVideoParamInfoEvent(MRTCLiveVideoStreamInfo arg1);

    void onMRTCPinPointEvent(MRTCPinPointEvent arg1);

    void onMRTCPlayEvent(MRTCPlayEvent arg1);

    void onMRTCRegisterEvent(MRTCRegisterEvent arg1);

    void onMRTCVideoAttributeEvent(MRTCVideoAttributeEvent arg1);
}

