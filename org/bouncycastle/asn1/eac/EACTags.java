package org.bouncycastle.asn1.eac;

import org.bouncycastle.asn1.ASN1ApplicationSpecific;

public class EACTags {
    public static final int ADDRESS;
    public static final int ANSWER_TO_RESET;
    public static final int APPLICATION_EFFECTIVE_DATE;
    public static final int APPLICATION_EXPIRATION_DATE;
    public static final int APPLICATION_IDENTIFIER;
    public static final int APPLICATION_IMAGE;
    public static final int APPLICATION_IMAGE_TEMPLATE;
    public static final int APPLICATION_LABEL;
    public static final int APPLICATION_RELATED_DATA;
    public static final int APPLICATION_TEMPLATE;
    public static final int AUTHENTIFICATION_DATA;
    public static final int BIOMETRIC_DATA_TEMPLATE;
    public static final int BIOMETRIC_INFORMATION_GROUP_TEMPLATE;
    public static final int BIOMETRIC_INFORMATION_TEMPLATE;
    public static final int CARDHOLDER_BIOMETRIC_DATA;
    public static final int CARDHOLDER_CERTIFICATE;
    public static final int CARDHOLDER_HANDWRITTEN_SIGNATURE;
    public static final int CARDHOLDER_IMAGE_TEMPLATE;
    public static final int CARDHOLDER_NAME;
    public static final int CARDHOLDER_NATIONALITY;
    public static final int CARDHOLDER_PORTRAIT_IMAGE;
    public static final int CARDHOLDER_PRIVATE_KEY;
    public static final int CARDHOLDER_PRIVATE_KEY_TEMPLATE;
    public static final int CARDHOLDER_PUBLIC_KEY;
    public static final int CARDHOLDER_PUBLIC_KEY_TEMPLATE;
    public static final int CARDHOLDER_RELATIVE_DATA;
    public static final int CARDHOLER_REQUIREMENTS_EXCLUDED_FEATURES;
    public static final int CARDHOLER_REQUIREMENTS_INCLUDED_FEATURES;
    public static final int CARD_CAPABILITIES;
    public static final int CARD_DATA;
    public static final int CARD_EFFECTIVE_DATE;
    public static final int CARD_EXPIRATION_DATA;
    public static final int CARD_ISSUER_DATA;
    public static final int CARD_SEQUENCE_NUMBER;
    public static final int CARD_SERVICE_DATA;
    public static final int CERTIFICATE_BODY;
    public static final int CERTIFICATE_CONTENT;
    public static final int CERTIFICATE_CONTENT_TEMPLATE;
    public static final int CERTIFICATE_HOLDER_AUTHORIZATION;
    public static final int CERTIFICATE_HOLDER_AUTHORIZATION_TEMPLATE;
    public static final int CERTIFICATION_AUTHORITY_PUBLIC_KEY;
    public static final int COEXISTANT_TAG_ALLOCATION_AUTHORITY;
    public static final int COMMAND_TO_PERFORM;
    public static final int COMPATIBLE_TAG_ALLOCATION_AUTHORITY;
    public static final int COUNTRY_CODE;
    public static final int COUNTRY_CODE_NATIONAL_DATA;
    public static final int CURRENCY_CODE;
    public static final int CURRENCY_EXPONENT;
    public static final int CV_CERTIFICATE;
    public static final int DATE_OF_BIRTH;
    public static final int DEPRECATED;
    public static final int DIGITAL_SIGNATURE;
    public static final int DIGITAL_SIGNATURE_BLOCK;
    public static final int DISCRETIONARY_DATA;
    public static final int DISCRETIONARY_DATA_OBJECTS;
    public static final int DISPLAY_CONTROL;
    public static final int DISPLAY_IMAGE;
    public static final int DYNAMIC_AUTHENTIFICATION_TEMPLATE;
    public static final int DYNAMIC_EXTERNAL_AUTHENTIFICATION;
    public static final int DYNAMIC_INTERNAL_AUTHENTIFICATION;
    public static final int DYNAMIC_MUTUAL_AUTHENTIFICATION;
    public static final int ELEMENT_LIST;
    public static final int EXTENDED_HEADER_LIST;
    public static final int FCI_TEMPLATE;
    public static final int FCP_TEMPLATE;
    public static final int FILE_REFERENCE;
    public static final int FMD_TEMPLATE;
    public static final int HEADER_LIST;
    public static final int HISTORICAL_BYTES;
    public static final int INITIAL_ACCESS_DATA;
    public static final int INTEGRATED_CIRCUIT_MANUFACTURER_ID;
    public static final int INTERCHANGE_CONTROL;
    public static final int INTERCHANGE_PROFILE;
    public static final int ISSUER_IDENTIFICATION_NUMBER;
    public static final int LANGUAGE_PREFERENCES;
    public static final int LOGIN_DATA;
    public static final int LOGIN_TEMPLATE;
    public static final int MESSAGE_REFERENCE;
    public static final int NAME;
    public static final int NON_INTERINDUSTRY_DATA_OBJECT_NESTING_TEMPLATE;
    public static final int OFFSET_DATA_OBJECT;
    public static final int PIN_USAGE_POLICY;
    public static final int PRE_ISSUING_DATA;
    public static final int PRIMARY_ACCOUNT_NUMBER;
    public static final int QUALIFIED_NAME;
    public static final int SECURE_MESSAGING_TEMPLATE;
    public static final int SECURITY_ENVIRONMENT_TEMPLATE;
    public static final int SECURITY_SUPPORT_TEMPLATE;
    public static final int SERVICE_CODE;
    public static final int SEX;
    public static final int SIGNATURE;
    public static final int SPECIAL_USER_REQUIREMENTS;
    public static final int STATIC_INTERNAL_AUTHENTIFICATION_FIRST_DATA;
    public static final int STATIC_INTERNAL_AUTHENTIFICATION_ONE_STEP;
    public static final int STATIC_INTERNAL_AUTHENTIFICATION_SECOND_DATA;
    public static final int STATUS_INFORMATION;
    public static final int TAG_LIST;
    public static final int TIMER;
    public static final int TRACK1_APPLICATION;
    public static final int TRACK1_CARD;
    public static final int TRACK2_APPLICATION;
    public static final int TRACK2_CARD;
    public static final int TRACK3_APPLICATION;
    public static final int TRACK3_CARD;
    public static final int TRANSACTION_COUNTER;
    public static final int TRANSACTION_DATE;
    public static final int UNIFORM_RESOURCE_LOCATOR;
    public static final int WRAPPER;

    public static int decodeTag(int v) {
        int v1 = 0;
        int v2 = 0;
        int v3 = 24;
        while(v3 >= 0) {
            int v4 = v >> v3 & 0xFF;
            if(v4 != 0) {
                if(v2 == 0) {
                    if((v4 & 0x1F) == 0x1F) {
                        v2 = 1;
                        goto label_13;
                    }
                    return v4 & 0x1F;
                }
                else {
                    v1 = v1 << 7 | v4 & 0x7F;
                }
            }
        label_13:
            v3 += -8;
        }
        return v1;
    }

    public static int encodeTag(ASN1ApplicationSpecific aSN1ApplicationSpecific0) {
    }

    public static int getTag(int v) {
        return EACTags.decodeTag(v);
    }

    public static int getTagNo(int v) {
        for(int v1 = 24; v1 >= 0; v1 += -8) {
            if((0xFF << v1 & v) != 0) {
                return v & ~(0xFF << v1);
            }
        }
        return 0;
    }
}

