package com.google.zxing.oned;

import java.util.List;

final class EANManufacturerOrgSupport {
    private final List countryIdentifiers;
    private final List ranges;

    private void add(int[] arr_v, String s) {
        this.ranges.add(arr_v);
        this.countryIdentifiers.add(s);
    }

    private void initIfNeeded() {
        synchronized(this) {
            if(!this.ranges.isEmpty()) {
                return;
            }
            goto label_4;
        }
        return;
        try {
        label_4:
            this.add(new int[]{0, 19}, "US/CA");
            this.add(new int[]{30, 39}, "US");
            this.add(new int[]{60, 0x8B}, "US/CA");
            this.add(new int[]{300, 379}, "FR");
            this.add(new int[]{380}, "BG");
            this.add(new int[]{0x17F}, "SI");
            this.add(new int[]{385}, "HR");
            this.add(new int[]{387}, "BA");
            this.add(new int[]{400, 440}, "DE");
            this.add(new int[]{450, 459}, "JP");
            this.add(new int[]{460, 469}, "RU");
            this.add(new int[]{471}, "TW");
            this.add(new int[]{474}, "EE");
            this.add(new int[]{475}, "LV");
            this.add(new int[]{476}, "AZ");
            this.add(new int[]{477}, "LT");
            this.add(new int[]{478}, "UZ");
            this.add(new int[]{0x1DF}, "LK");
            this.add(new int[]{480}, "PH");
            this.add(new int[]{481}, "BY");
            this.add(new int[]{482}, "UA");
            this.add(new int[]{484}, "MD");
            this.add(new int[]{485}, "AM");
            this.add(new int[]{486}, "GE");
            this.add(new int[]{487}, "KZ");
            this.add(new int[]{489}, "HK");
            this.add(new int[]{490, 0x1F3}, "JP");
            this.add(new int[]{500, 509}, "GB");
            this.add(new int[]{520}, "GR");
            this.add(new int[]{0x210}, "LB");
            this.add(new int[]{529}, "CY");
            this.add(new int[]{531}, "MK");
            this.add(new int[]{535}, "MT");
            this.add(new int[]{539}, "IE");
            this.add(new int[]{540, 549}, "BE/LU");
            this.add(new int[]{560}, "PT");
            this.add(new int[]{569}, "IS");
            this.add(new int[]{570, 579}, "DK");
            this.add(new int[]{590}, "PL");
            this.add(new int[]{594}, "RO");
            this.add(new int[]{599}, "HU");
            this.add(new int[]{600, 601}, "ZA");
            this.add(new int[]{603}, "GH");
            this.add(new int[]{608}, "BH");
            this.add(new int[]{609}, "MU");
            this.add(new int[]{611}, "MA");
            this.add(new int[]{613}, "DZ");
            this.add(new int[]{616}, "KE");
            this.add(new int[]{618}, "CI");
            this.add(new int[]{619}, "TN");
            this.add(new int[]{621}, "SY");
            this.add(new int[]{622}, "EG");
            this.add(new int[]{0x270}, "LY");
            this.add(new int[]{625}, "JO");
            this.add(new int[]{626}, "IR");
            this.add(new int[]{627}, "KW");
            this.add(new int[]{628}, "SA");
            this.add(new int[]{629}, "AE");
            this.add(new int[]{640, 649}, "FI");
            this.add(new int[]{690, 695}, "CN");
            this.add(new int[]{700, 709}, "NO");
            this.add(new int[]{729}, "IL");
            this.add(new int[]{730, 739}, "SE");
            this.add(new int[]{740}, "GT");
            this.add(new int[]{741}, "SV");
            this.add(new int[]{742}, "HN");
            this.add(new int[]{743}, "NI");
            this.add(new int[]{744}, "CR");
            this.add(new int[]{745}, "PA");
            this.add(new int[]{746}, "DO");
            this.add(new int[]{750}, "MX");
            this.add(new int[]{0x2F2, 0x2F3}, "CA");
            this.add(new int[]{0x2F7}, "VE");
            this.add(new int[]{760, 0x301}, "CH");
            this.add(new int[]{770}, "CO");
            this.add(new int[]{0x305}, "UY");
            this.add(new int[]{0x307}, "PE");
            this.add(new int[]{0x309}, "BO");
            this.add(new int[]{0x30B}, "AR");
            this.add(new int[]{780}, "CL");
            this.add(new int[]{0x310}, "PY");
            this.add(new int[]{785}, "PE");
            this.add(new int[]{786}, "EC");
            this.add(new int[]{789, 790}, "BR");
            this.add(new int[]{800, 839}, "IT");
            this.add(new int[]{840, 849}, "ES");
            this.add(new int[]{850}, "CU");
            this.add(new int[]{858}, "SK");
            this.add(new int[]{859}, "CZ");
            this.add(new int[]{860}, "YU");
            this.add(new int[]{865}, "MN");
            this.add(new int[]{867}, "KP");
            this.add(new int[]{868, 869}, "TR");
            this.add(new int[]{870, 0x36F}, "NL");
            this.add(new int[]{880}, "KR");
            this.add(new int[]{885}, "TH");
            this.add(new int[]{888}, "SG");
            this.add(new int[]{890}, "IN");
            this.add(new int[]{893}, "VN");
            this.add(new int[]{0x380}, "PK");
            this.add(new int[]{899}, "ID");
            this.add(new int[]{900, 919}, "AT");
            this.add(new int[]{930, 939}, "AU");
            this.add(new int[]{940, 949}, "AZ");
            this.add(new int[]{955}, "MY");
            this.add(new int[]{958}, "MO");
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    String lookupCountryIdentifier(String s) {
    }
}

