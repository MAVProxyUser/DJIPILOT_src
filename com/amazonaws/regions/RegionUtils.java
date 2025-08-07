package com.amazonaws.regions;

import com.amazonaws.logging.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URI;
import java.util.List;

public class RegionUtils {
    private static final Log log;
    private static List regions;

    static {
    }

    public static Region getRegion(String s) {
        for(Object object0: RegionUtils.getRegions()) {
            Region region0 = (Region)object0;
            if(!region0.getName().equals(s)) {
                continue;
            }
            return region0;
        }
        return null;
    }

    public static Region getRegionByEndpoint(String s) {
    }

    public static List getRegions() {
    }

    public static List getRegionsForService(String s) {
    }

    private static URI getUriByEndpoint(String s) {
    }

    public static void init() {
    }

    private static void initRegions(InputStream inputStream0) {
        try {
            RegionUtils.regions = new RegionMetadataParser().parseRegionMetadata(inputStream0);
        }
        catch(Exception exception0) {
            RegionUtils.log.warn("Failed to parse regional endpoints", exception0);
        }
    }

    private static void initSDKRegions() {
        if(RegionUtils.log.isDebugEnabled()) {
            RegionUtils.log.debug("Initializing the regions with default regions");
        }
        RegionUtils.regions = RegionDefaults.getRegions();
    }

    private static void loadRegionsFromOverrideFile() throws FileNotFoundException {
        String s = System.getProperty("com.amazonaws.regions.RegionUtils.fileOverride");
        if(RegionUtils.log.isDebugEnabled()) {
            RegionUtils.log.debug("Using local override of the regions file (" + s + ") to initiate regions data...");
        }
        RegionUtils.initRegions(new FileInputStream(new File(s)));
    }
}

