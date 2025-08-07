package dji.common.remotecontroller;

public class AircraftMapping {
    private static final int DJI_RC_CONTROL_CHANNEL_SIZE;
    public AircraftMappingStyle aircraftMappingStyle;
    public AircraftStickMapping leftHorizontal;
    public AircraftStickMapping leftVertical;
    public AircraftStickMapping rightHorizontal;
    public AircraftStickMapping rightVertical;

    public AircraftMapping(AircraftMappingStyle aircraftMappingStyle0) {
    }

    public AircraftMapping(AircraftStickMapping aircraftStickMapping0, AircraftStickMapping aircraftStickMapping1, AircraftStickMapping aircraftStickMapping2, AircraftStickMapping aircraftStickMapping3) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }
}

