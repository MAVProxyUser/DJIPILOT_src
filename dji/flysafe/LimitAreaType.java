package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class LimitAreaType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum LimitAreaType AirMapCommercialAirport;
    public static final enum LimitAreaType ClassB;
    public static final enum LimitAreaType ClassC;
    public static final enum LimitAreaType ClassD;
    public static final enum LimitAreaType ClassE;
    public static final enum LimitAreaType CriticalAirport;
    public static final enum LimitAreaType DJIAirport;
    public static final enum LimitAreaType DJISpecialZone;
    public static final enum LimitAreaType DJISpecialZoneNew;
    public static final enum LimitAreaType Heliports;
    public static final enum LimitAreaType HeliportsNew;
    public static final enum LimitAreaType MilitaryZone;
    public static final enum LimitAreaType MilitaryZoneNew;
    public static final enum LimitAreaType NOAA;
    public static final enum LimitAreaType NationalPark;
    public static final enum LimitAreaType NuclearPowerPlant;
    public static final enum LimitAreaType Parcel;
    public static final enum LimitAreaType PowerPlant;
    public static final enum LimitAreaType Prison;
    public static final enum LimitAreaType PrivateCommercialAirport;
    public static final enum LimitAreaType PrivateRecreationalAirport;
    public static final enum LimitAreaType ProhibitedSpecial;
    public static final enum LimitAreaType RecreationalAirport;
    public static final enum LimitAreaType RestrictedSpecial;
    public static final enum LimitAreaType School;
    public static final enum LimitAreaType SeaplaneBase;
    public static final enum LimitAreaType Stadium;
    public static final enum LimitAreaType TFR;
    public static final enum LimitAreaType TFR2;
    public static final enum LimitAreaType UnpavedAirports;
    private static final LimitAreaType[] jcI;
    private final int value;

    static {
        LimitAreaType.DJIAirport = new LimitAreaType("DJIAirport", 0, 0);
        LimitAreaType.DJISpecialZone = new LimitAreaType("DJISpecialZone", 1, 1);
        LimitAreaType.MilitaryZone = new LimitAreaType("MilitaryZone", 2, 2);
        LimitAreaType.CriticalAirport = new LimitAreaType("CriticalAirport", 3, 10);
        LimitAreaType.AirMapCommercialAirport = new LimitAreaType("AirMapCommercialAirport", 4, 11);
        LimitAreaType.PrivateCommercialAirport = new LimitAreaType("PrivateCommercialAirport", 5, 12);
        LimitAreaType.RecreationalAirport = new LimitAreaType("RecreationalAirport", 6, 13);
        LimitAreaType.PrivateRecreationalAirport = new LimitAreaType("PrivateRecreationalAirport", 7, 14);
        LimitAreaType.ClassB = new LimitAreaType("ClassB", 8, 15);
        LimitAreaType.ClassC = new LimitAreaType("ClassC", 9, 16);
        LimitAreaType.ClassD = new LimitAreaType("ClassD", 10, 17);
        LimitAreaType.ClassE = new LimitAreaType("ClassE", 11, 18);
        LimitAreaType.Heliports = new LimitAreaType("Heliports", 12, 19);
        LimitAreaType.NationalPark = new LimitAreaType("NationalPark", 13, 20);
        LimitAreaType.NOAA = new LimitAreaType("NOAA", 14, 21);
        LimitAreaType.Parcel = new LimitAreaType("Parcel", 15, 22);
        LimitAreaType.PowerPlant = new LimitAreaType("PowerPlant", 16, 23);
        LimitAreaType.Prison = new LimitAreaType("Prison", 17, 24);
        LimitAreaType.School = new LimitAreaType("School", 18, 25);
        LimitAreaType.Stadium = new LimitAreaType("Stadium", 19, 26);
        LimitAreaType.ProhibitedSpecial = new LimitAreaType("ProhibitedSpecial", 20, 27);
        LimitAreaType.RestrictedSpecial = new LimitAreaType("RestrictedSpecial", 21, 28);
        LimitAreaType.TFR = new LimitAreaType("TFR", 22, 29);
        LimitAreaType.NuclearPowerPlant = new LimitAreaType("NuclearPowerPlant", 23, 30);
        LimitAreaType.UnpavedAirports = new LimitAreaType("UnpavedAirports", 24, 0x1F);
        LimitAreaType.DJISpecialZoneNew = new LimitAreaType("DJISpecialZoneNew", 25, 0x20);
        LimitAreaType.MilitaryZoneNew = new LimitAreaType("MilitaryZoneNew", 26, 33);
        LimitAreaType.HeliportsNew = new LimitAreaType("HeliportsNew", 27, 34);
        LimitAreaType.SeaplaneBase = new LimitAreaType("SeaplaneBase", 28, 35);
        LimitAreaType.TFR2 = new LimitAreaType("TFR2", 29, 36);
        LimitAreaType.jcI = new LimitAreaType[]{LimitAreaType.DJIAirport, LimitAreaType.DJISpecialZone, LimitAreaType.MilitaryZone, LimitAreaType.CriticalAirport, LimitAreaType.AirMapCommercialAirport, LimitAreaType.PrivateCommercialAirport, LimitAreaType.RecreationalAirport, LimitAreaType.PrivateRecreationalAirport, LimitAreaType.ClassB, LimitAreaType.ClassC, LimitAreaType.ClassD, LimitAreaType.ClassE, LimitAreaType.Heliports, LimitAreaType.NationalPark, LimitAreaType.NOAA, LimitAreaType.Parcel, LimitAreaType.PowerPlant, LimitAreaType.Prison, LimitAreaType.School, LimitAreaType.Stadium, LimitAreaType.ProhibitedSpecial, LimitAreaType.RestrictedSpecial, LimitAreaType.TFR, LimitAreaType.NuclearPowerPlant, LimitAreaType.UnpavedAirports, LimitAreaType.DJISpecialZoneNew, LimitAreaType.MilitaryZoneNew, LimitAreaType.HeliportsNew, LimitAreaType.SeaplaneBase, LimitAreaType.TFR2};
        LimitAreaType.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(LimitAreaType.class);
    }

    private LimitAreaType(String s, int v, int v1) {
    }

    public static LimitAreaType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static LimitAreaType valueOf(String s) {
        return (LimitAreaType)Enum.valueOf(LimitAreaType.class, s);
    }

    public static LimitAreaType[] values() {
    }
}

