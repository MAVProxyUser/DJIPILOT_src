package org.apache.commons.net.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SubnetUtils {
    public final class SubnetInfo {
        private static final long UNSIGNED_INT_MASK;

        private SubnetInfo(SubnetUtils subnetUtils0) {
        }

        SubnetInfo(SubnetUtils subnetUtils0, org.apache.commons.net.util.SubnetUtils.1 subnetUtils$10) {
        }

        private int address() {
        }

        public int asInteger(String s) {
        }

        private int broadcast() {
        }

        private long broadcastLong() {
        }

        public String getAddress() {
        }

        public int getAddressCount() {
        }

        public long getAddressCountLong() {
        }

        public String[] getAllAddresses() {
        }

        public String getBroadcastAddress() {
        }

        public String getCidrSignature() {
        }

        public String getHighAddress() {
        }

        public String getLowAddress() {
        }

        public String getNetmask() {
        }

        public String getNetworkAddress() {
        }

        private int high() {
        }

        public boolean isInRange(int v) {
        }

        public boolean isInRange(String s) {
        }

        private int low() {
        }

        private int netmask() {
        }

        private int network() {
        }

        private long networkLong() {
        }

        @Override
        public String toString() {
        }
    }

    private static final String IP_ADDRESS;
    private static final int NBITS;
    private static final String SLASH_FORMAT;
    private int address;
    private static final Pattern addressPattern;
    private int broadcast;
    private static final Pattern cidrPattern;
    private boolean inclusiveHostCount;
    private int netmask;
    private int network;

    static {
    }

    public SubnetUtils(String s) {
    }

    public SubnetUtils(String s, String s1) {
    }

    static int access$000(SubnetUtils subnetUtils0) {
    }

    static int access$100(SubnetUtils subnetUtils0) {
    }

    static int access$200(SubnetUtils subnetUtils0) {
        return subnetUtils0.address;
    }

    static int access$300(SubnetUtils subnetUtils0) {
    }

    static int access$400(SubnetUtils subnetUtils0, String s) {
    }

    static int[] access$500(SubnetUtils subnetUtils0, int v) {
    }

    static String access$600(SubnetUtils subnetUtils0, int[] arr_v) {
    }

    static String access$700(SubnetUtils subnetUtils0, String s, String s1) {
        return subnetUtils0.toCidrNotation(s, s1);
    }

    private void calculate(String s) {
    }

    private String format(int[] arr_v) {
    }

    public final SubnetInfo getInfo() {
        return new SubnetInfo(this, null);
    }

    public boolean isInclusiveHostCount() {
        return this.inclusiveHostCount;
    }

    private int matchAddress(Matcher matcher0) {
    }

    int pop(int v) {
    }

    private int rangeCheck(int v, int v1, int v2) {
        if(v >= v1 && v <= v2) {
            return v;
        }
        throw new IllegalArgumentException("Value [" + v + "] not in range [" + v1 + "," + v2 + "]");
    }

    public void setInclusiveHostCount(boolean z) {
    }

    private int[] toArray(int v) {
    }

    private String toCidrNotation(String s, String s1) {
    }

    private int toInteger(String s) {
    }

    class org.apache.commons.net.util.SubnetUtils.1 {
    }

}

