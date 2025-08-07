package com.amazonaws.regions;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.w3c.dom.Element;

public class RegionMetadataParser {
    private static final String DOMAIN_TAG;
    private static final String ENDPOINT_TAG;
    private static final String HOSTNAME_TAG;
    private static final String HTTPS_TAG;
    private static final String HTTP_TAG;
    private static final String REGION_ID_TAG;
    private static final String REGION_TAG;
    private static final String SERVICE_TAG;

    private static void addRegionEndpoint(Region region0, Element element0, boolean z) {
    }

    private static String getChildElementValue(String s, Element element0) {
    }

    private static List internalParse(InputStream inputStream0, boolean z) throws IOException {
    }

    public static RegionMetadata parse(InputStream inputStream0) throws IOException {
        return new RegionMetadata(RegionMetadataParser.internalParse(inputStream0, false));
    }

    private static Region parseRegionElement(Element element0, boolean z) {
    }

    public List parseRegionMetadata(InputStream inputStream0) throws IOException {
    }

    public List parseRegionMetadata(InputStream inputStream0, boolean z) throws IOException {
    }

    private static boolean verifyLegacyEndpoint(String s) {
    }
}

