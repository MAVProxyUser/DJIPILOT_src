package com.google.zxing.client.result;

public final class AddressBookParsedResult extends ParsedResult {
    private final String[] addressTypes;
    private final String[] addresses;
    private final String birthday;
    private final String[] emailTypes;
    private final String[] emails;
    private final String[] geo;
    private final String instantMessenger;
    private final String[] names;
    private final String[] nicknames;
    private final String note;
    private final String org;
    private final String[] phoneNumbers;
    private final String[] phoneTypes;
    private final String pronunciation;
    private final String title;
    private final String[] urls;

    public AddressBookParsedResult(String[] arr_s, String[] arr_s1, String s, String[] arr_s2, String[] arr_s3, String[] arr_s4, String[] arr_s5, String s1, String s2, String[] arr_s6, String[] arr_s7, String s3, String s4, String s5, String[] arr_s8, String[] arr_s9) {
    }

    public AddressBookParsedResult(String[] arr_s, String[] arr_s1, String[] arr_s2, String[] arr_s3, String[] arr_s4, String[] arr_s5, String[] arr_s6) {
    }

    public String[] getAddressTypes() {
    }

    public String[] getAddresses() {
    }

    public String getBirthday() {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
    }

    public String[] getEmailTypes() {
    }

    public String[] getEmails() {
    }

    public String[] getGeo() {
    }

    public String getInstantMessenger() {
    }

    public String[] getNames() {
    }

    public String[] getNicknames() {
    }

    public String getNote() {
    }

    public String getOrg() {
        return this.org;
    }

    public String[] getPhoneNumbers() {
    }

    public String[] getPhoneTypes() {
        return this.phoneTypes;
    }

    public String getPronunciation() {
    }

    public String getTitle() {
    }

    public String[] getURLs() {
        return this.urls;
    }
}

