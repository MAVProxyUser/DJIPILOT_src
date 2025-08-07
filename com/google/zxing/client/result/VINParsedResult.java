package com.google.zxing.client.result;

public final class VINParsedResult extends ParsedResult {
    private final String countryCode;
    private final int modelYear;
    private final char plantCode;
    private final String sequentialNumber;
    private final String vehicleAttributes;
    private final String vehicleDescriptorSection;
    private final String vehicleIdentifierSection;
    private final String vin;
    private final String worldManufacturerID;

    public VINParsedResult(String s, String s1, String s2, String s3, String s4, String s5, int v, char c, String s6) {
        super(ParsedResultType.VIN);
        this.vin = s;
        this.worldManufacturerID = s1;
        this.vehicleDescriptorSection = s2;
        this.vehicleIdentifierSection = s3;
        this.countryCode = s4;
        this.vehicleAttributes = s5;
        this.modelYear = v;
        this.plantCode = c;
        this.sequentialNumber = s6;
    }

    public String getCountryCode() {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder stringBuilder0 = new StringBuilder(50);
        stringBuilder0.append(this.worldManufacturerID);
        stringBuilder0.append(' ');
        stringBuilder0.append(this.vehicleDescriptorSection);
        stringBuilder0.append(' ');
        stringBuilder0.append(this.vehicleIdentifierSection);
        stringBuilder0.append('\n');
        String s = this.countryCode;
        if(s != null) {
            stringBuilder0.append(s);
            stringBuilder0.append(' ');
        }
        stringBuilder0.append(this.modelYear);
        stringBuilder0.append(' ');
        stringBuilder0.append(this.plantCode);
        stringBuilder0.append(' ');
        stringBuilder0.append(this.sequentialNumber);
        stringBuilder0.append('\n');
        return stringBuilder0.toString();
    }

    public int getModelYear() {
    }

    public char getPlantCode() {
    }

    public String getSequentialNumber() {
        return this.sequentialNumber;
    }

    public String getVIN() {
        return this.vin;
    }

    public String getVehicleAttributes() {
    }

    public String getVehicleDescriptorSection() {
        return this.vehicleDescriptorSection;
    }

    public String getVehicleIdentifierSection() {
    }

    public String getWorldManufacturerID() {
        return this.worldManufacturerID;
    }
}

