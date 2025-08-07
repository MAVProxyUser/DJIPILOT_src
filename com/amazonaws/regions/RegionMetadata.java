package com.amazonaws.regions;

import java.net.URI;
import java.util.List;

public class RegionMetadata {
    private final List regions;

    public RegionMetadata(List list0) {
    }

    private static String getHost(String s) {
        String s1 = URI.create(s).getHost();
        return s1 == null ? URI.create(("http://" + s)).getHost() : s1;
    }

    public Region getRegion(String s) {
    }

    public Region getRegionByEndpoint(String s) {
    }

    public List getRegions() {
    }

    public List getRegionsForService(String s) {
    }

    @Override
    public String toString() {
    }
}

