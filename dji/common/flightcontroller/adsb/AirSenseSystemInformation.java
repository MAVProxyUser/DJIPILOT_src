package dji.common.flightcontroller.adsb;

public class AirSenseSystemInformation {
    public interface Callback {
        void onUpdate(AirSenseSystemInformation arg1);
    }

    private final AirSenseAirplaneState[] airplaneStates;
    private final AirSenseWarningLevel warningLevel;

    public AirSenseSystemInformation(AirSenseWarningLevel airSenseWarningLevel0, AirSenseAirplaneState[] arr_airSenseAirplaneState) {
        this.warningLevel = airSenseWarningLevel0;
        this.airplaneStates = arr_airSenseAirplaneState;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof AirSenseSystemInformation))) {
            if(this == object0) {
                return true;
            }
            if(this.warningLevel != ((AirSenseSystemInformation)object0).warningLevel) {
                return false;
            }
            AirSenseAirplaneState[] arr_airSenseAirplaneState = this.airplaneStates;
            if(arr_airSenseAirplaneState != null) {
                AirSenseAirplaneState[] arr_airSenseAirplaneState1 = ((AirSenseSystemInformation)object0).airplaneStates;
                if(arr_airSenseAirplaneState1 == null) {
                    return this.airplaneStates != null && ((AirSenseSystemInformation)object0).airplaneStates != null;
                }
                if(arr_airSenseAirplaneState.length != arr_airSenseAirplaneState1.length) {
                    return false;
                }
                for(int v = 0; true; ++v) {
                    AirSenseAirplaneState[] arr_airSenseAirplaneState2 = this.airplaneStates;
                    if(v >= arr_airSenseAirplaneState2.length) {
                        return true;
                    }
                    if(!arr_airSenseAirplaneState2[v].equals(((AirSenseSystemInformation)object0).airplaneStates[v])) {
                        return false;
                    }
                }
                return true;
            }
            return this.airplaneStates != null && ((AirSenseSystemInformation)object0).airplaneStates != null;
        }
        return false;
    }

    public AirSenseAirplaneState[] getAirplaneStates() {
        return (AirSenseAirplaneState[])this.airplaneStates.clone();
    }

    public AirSenseWarningLevel getWarningLevel() {
        return this.warningLevel;
    }

    @Override
    public int hashCode() {
    }
}

