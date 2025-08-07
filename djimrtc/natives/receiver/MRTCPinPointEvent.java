package djimrtc.natives.receiver;

import java.util.Arrays;

public class MRTCPinPointEvent {
    MRTCPinPointInformation[] informations;
    int pinNumber;
    String sourceName;
    int streamID;
    int version;

    public MRTCPinPointInformation[] getInformations() {
    }

    public int getPinNumber() {
    }

    public String getSourceName() {
    }

    public int getStreamID() {
    }

    public int getVersion() {
        return this.version;
    }

    public void setInformations(MRTCPinPointInformation[] arr_mRTCPinPointInformation) {
    }

    public void setPinNumber(int v) {
    }

    public void setSourceName(String s) {
    }

    public void setStreamID(int v) {
        this.streamID = v;
    }

    public void setVersion(int v) {
    }

    @Override
    public String toString() {
        return "MRTCPinPointEvent{streamID=" + this.streamID + ", pinNumber=" + this.pinNumber + ", version=" + this.version + ", sourceName=\'" + this.sourceName + '\'' + ", informations=" + Arrays.toString(this.informations) + '}';
    }
}

