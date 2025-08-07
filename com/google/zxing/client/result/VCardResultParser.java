package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class VCardResultParser extends ResultParser {
    private static final Pattern BEGIN_VCARD;
    private static final Pattern COMMA;
    private static final Pattern CR_LF_SPACE_TAB;
    private static final Pattern EQUALS;
    private static final Pattern NEWLINE_ESCAPE;
    private static final Pattern SEMICOLON;
    private static final Pattern SEMICOLON_OR_COMMA;
    private static final Pattern UNESCAPED_SEMICOLONS;
    private static final Pattern VCARD_ESCAPES;
    private static final Pattern VCARD_LIKE_DATE;

    static {
    }

    private static String decodeQuotedPrintable(CharSequence charSequence0, String s) {
        int v = charSequence0.length();
        StringBuilder stringBuilder0 = new StringBuilder(v);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = charSequence0.charAt(v1);
            switch(v2) {
                case 10: 
                case 13: {
                    break;
                }
                case 61: {
                    if(v1 < v - 2) {
                        int v3 = charSequence0.charAt(v1 + 1);
                        switch(v3) {
                            case 10: 
                            case 13: {
                                break;
                            }
                            default: {
                                v1 += 2;
                                int v4 = charSequence0.charAt(v1);
                                int v5 = VCardResultParser.parseHexDigit(((char)v3));
                                int v6 = VCardResultParser.parseHexDigit(((char)v4));
                                if(v5 >= 0 && v6 >= 0) {
                                    byteArrayOutputStream0.write((v5 << 4) + v6);
                                }
                            }
                        }
                    }
                    break;
                }
                default: {
                    VCardResultParser.maybeAppendFragment(byteArrayOutputStream0, s, stringBuilder0);
                    stringBuilder0.append(((char)v2));
                }
            }
        }
        VCardResultParser.maybeAppendFragment(byteArrayOutputStream0, s, stringBuilder0);
        return stringBuilder0.toString();
    }

    private static void formatNames(Iterable iterable0) {
    }

    private static boolean isLikeVCardDate(CharSequence charSequence0) {
        return charSequence0 == null || (VCardResultParser.VCARD_LIKE_DATE.matcher(charSequence0).matches());
    }

    static List matchSingleVCardPrefixedField(CharSequence charSequence0, String s, boolean z, boolean z1) {
    }

    static List matchVCardPrefixedField(CharSequence charSequence0, String s, boolean z, boolean z1) {
    }

    private static void maybeAppendComponent(String[] arr_s, int v, StringBuilder stringBuilder0) {
        if(arr_s[v] != null && !arr_s[v].isEmpty()) {
            if(stringBuilder0.length() > 0) {
                stringBuilder0.append(' ');
            }
            stringBuilder0.append(arr_s[v]);
        }
    }

    private static void maybeAppendFragment(ByteArrayOutputStream byteArrayOutputStream0, String s, StringBuilder stringBuilder0) {
    }

    public AddressBookParsedResult parse(Result result0) {
        String[] arr_s;
        String s = VCardResultParser.getMassagedText(result0);
        Matcher matcher0 = VCardResultParser.BEGIN_VCARD.matcher(s);
        if((matcher0.find()) && matcher0.start() == 0) {
            List list0 = VCardResultParser.matchVCardPrefixedField("FN", s, true, false);
            if(list0 == null) {
                list0 = VCardResultParser.matchVCardPrefixedField("N", s, true, false);
                VCardResultParser.formatNames(list0);
            }
            List list1 = VCardResultParser.matchSingleVCardPrefixedField("NICKNAME", s, true, false);
            if(list1 == null) {
                arr_s = null;
            }
            else {
                CharSequence charSequence0 = (CharSequence)list1.get(0);
                arr_s = VCardResultParser.COMMA.split(charSequence0);
            }
            List list2 = VCardResultParser.matchVCardPrefixedField("TEL", s, true, false);
            List list3 = VCardResultParser.matchVCardPrefixedField("EMAIL", s, true, false);
            List list4 = VCardResultParser.matchSingleVCardPrefixedField("NOTE", s, false, false);
            List list5 = VCardResultParser.matchVCardPrefixedField("ADR", s, true, true);
            List list6 = VCardResultParser.matchSingleVCardPrefixedField("ORG", s, true, true);
            List list7 = VCardResultParser.matchSingleVCardPrefixedField("BDAY", s, true, false);
            List list8 = list7 == null || (VCardResultParser.isLikeVCardDate(((CharSequence)list7.get(0)))) ? list7 : null;
            List list9 = VCardResultParser.matchSingleVCardPrefixedField("TITLE", s, true, false);
            List list10 = VCardResultParser.matchVCardPrefixedField("URL", s, true, false);
            List list11 = VCardResultParser.matchSingleVCardPrefixedField("IMPP", s, true, false);
            List list12 = VCardResultParser.matchSingleVCardPrefixedField("GEO", s, true, false);
            if(list12 == null) {
                return new AddressBookParsedResult(VCardResultParser.toPrimaryValues(list0), arr_s, null, VCardResultParser.toPrimaryValues(list2), VCardResultParser.toTypes(list2), VCardResultParser.toPrimaryValues(list3), VCardResultParser.toTypes(list3), VCardResultParser.toPrimaryValue(list11), VCardResultParser.toPrimaryValue(list4), VCardResultParser.toPrimaryValues(list5), VCardResultParser.toTypes(list5), VCardResultParser.toPrimaryValue(list6), VCardResultParser.toPrimaryValue(list8), VCardResultParser.toPrimaryValue(list9), VCardResultParser.toPrimaryValues(list10), null);
            }
            CharSequence charSequence1 = (CharSequence)list12.get(0);
            String[] arr_s1 = VCardResultParser.SEMICOLON_OR_COMMA.split(charSequence1);
            return arr_s1 == null || arr_s1.length == 2 ? new AddressBookParsedResult(VCardResultParser.toPrimaryValues(list0), arr_s, null, VCardResultParser.toPrimaryValues(list2), VCardResultParser.toTypes(list2), VCardResultParser.toPrimaryValues(list3), VCardResultParser.toTypes(list3), VCardResultParser.toPrimaryValue(list11), VCardResultParser.toPrimaryValue(list4), VCardResultParser.toPrimaryValues(list5), VCardResultParser.toTypes(list5), VCardResultParser.toPrimaryValue(list6), VCardResultParser.toPrimaryValue(list8), VCardResultParser.toPrimaryValue(list9), VCardResultParser.toPrimaryValues(list10), arr_s1) : new AddressBookParsedResult(VCardResultParser.toPrimaryValues(list0), arr_s, null, VCardResultParser.toPrimaryValues(list2), VCardResultParser.toTypes(list2), VCardResultParser.toPrimaryValues(list3), VCardResultParser.toTypes(list3), VCardResultParser.toPrimaryValue(list11), VCardResultParser.toPrimaryValue(list4), VCardResultParser.toPrimaryValues(list5), VCardResultParser.toTypes(list5), VCardResultParser.toPrimaryValue(list6), VCardResultParser.toPrimaryValue(list8), VCardResultParser.toPrimaryValue(list9), VCardResultParser.toPrimaryValues(list10), null);
        }
        return null;
    }

    @Override  // com.google.zxing.client.result.ResultParser
    public ParsedResult parse(Result result0) {
    }

    private static String toPrimaryValue(List list0) {
    }

    private static String[] toPrimaryValues(Collection collection0) {
    }

    private static String[] toTypes(Collection collection0) {
    }
}

