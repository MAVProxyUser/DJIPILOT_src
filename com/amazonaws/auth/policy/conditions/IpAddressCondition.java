package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;

public class IpAddressCondition extends Condition {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class IpAddressComparisonType extends Enum {
        private static final IpAddressComparisonType[] $VALUES;
        public static final enum IpAddressComparisonType IpAddress;
        public static final enum IpAddressComparisonType NotIpAddress;

        static {
            IpAddressComparisonType.IpAddress = new IpAddressComparisonType("IpAddress", 0);
            IpAddressComparisonType.NotIpAddress = new IpAddressComparisonType("NotIpAddress", 1);
            IpAddressComparisonType.$VALUES = new IpAddressComparisonType[]{IpAddressComparisonType.IpAddress, IpAddressComparisonType.NotIpAddress};
        }

        private IpAddressComparisonType(String s, int v) {
            super(s, v);
        }

        public static IpAddressComparisonType valueOf(String s) {
        }

        public static IpAddressComparisonType[] values() {
        }
    }

    public IpAddressCondition(IpAddressComparisonType ipAddressCondition$IpAddressComparisonType0, String s) {
    }

    public IpAddressCondition(String s) {
    }
}

