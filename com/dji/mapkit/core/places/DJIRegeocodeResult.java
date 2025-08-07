package com.dji.mapkit.core.places;

public class DJIRegeocodeResult {
    private String address;
    private String city;
    private String country;
    private String district;
    private String region;
    private String street;
    private String subStreet;

    public String getAddress() {
    }

    public String getCity() {
    }

    public String getCountry() {
        return this.country;
    }

    public String getDistrict() {
    }

    public String getRegion() {
    }

    public String getStreet() {
    }

    public String getSubStreet() {
    }

    public void setAddress(String s) {
    }

    public void setCity(String s) {
        this.city = s;
    }

    public void setCountry(String s) {
        this.country = s;
    }

    public void setDistrict(String s) {
    }

    public void setRegion(String s) {
    }

    public void setStreet(String s) {
    }

    public void setSubStreet(String s) {
    }

    @Override
    public String toString() {
        return "DJIRegeocodeResult{country=\'" + this.country + '\'' + ", region=\'" + this.region + '\'' + ", city=\'" + this.city + '\'' + ", district=\'" + this.district + '\'' + ", street=\'" + this.street + '\'' + ", subStreet=\'" + this.subStreet + '\'' + ", address=\'" + this.address + '\'' + '}';
    }
}

