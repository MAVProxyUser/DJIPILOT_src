package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

final class GeneralAppIdDecoder {
    private final StringBuilder buffer;
    private final CurrentParsingState current;
    private final BitArray information;

    GeneralAppIdDecoder(BitArray bitArray0) {
        this.current = new CurrentParsingState();
        this.buffer = new StringBuilder();
        this.information = bitArray0;
    }

    String decodeAllCodes(StringBuilder stringBuilder0, int v) throws NotFoundException, FormatException {
    }

    private DecodedChar decodeAlphanumeric(int v) {
    }

    DecodedInformation decodeGeneralPurposeField(int v, String s) throws FormatException {
    }

    private DecodedChar decodeIsoIec646(int v) throws FormatException {
        int v1 = this.extractNumericValueFromBitArray(v, 5);
        if(v1 == 15) {
            return new DecodedChar(v + 5, '$');
        }
        if(v1 >= 5 && v1 < 15) {
            return new DecodedChar(v + 5, ((char)(v1 + 43)));
        }
        int v2 = this.extractNumericValueFromBitArray(v, 7);
        if(v2 >= 0x40 && v2 < 90) {
            return new DecodedChar(v + 7, ((char)(v2 + 1)));
        }
        if(v2 >= 90 && v2 < 0x74) {
            return new DecodedChar(v + 7, ((char)(v2 + 7)));
        }
        switch(this.extractNumericValueFromBitArray(v, 8)) {
            case 0xE8: {
                return new DecodedChar(v + 8, '!');
            }
            case 0xE9: {
                return new DecodedChar(v + 8, '\"');
            }
            case 0xEA: {
                return new DecodedChar(v + 8, '%');
            }
            case 0xEB: {
                return new DecodedChar(v + 8, '&');
            }
            case 0xEC: {
                return new DecodedChar(v + 8, '\'');
            }
            case 0xED: {
                return new DecodedChar(v + 8, '(');
            }
            case 0xEE: {
                return new DecodedChar(v + 8, ')');
            }
            case 0xEF: {
                return new DecodedChar(v + 8, '*');
            }
            case 0xF0: {
                return new DecodedChar(v + 8, '+');
            }
            case 0xF1: {
                return new DecodedChar(v + 8, ',');
            }
            case 0xF2: {
                return new DecodedChar(v + 8, '-');
            }
            case 0xF3: {
                return new DecodedChar(v + 8, '.');
            }
            case 0xF4: {
                return new DecodedChar(v + 8, '/');
            }
            case 0xF5: {
                return new DecodedChar(v + 8, ':');
            }
            case 0xF6: {
                return new DecodedChar(v + 8, ';');
            }
            case 0xF7: {
                return new DecodedChar(v + 8, '<');
            }
            case 0xF8: {
                return new DecodedChar(v + 8, '=');
            }
            case 0xF9: {
                return new DecodedChar(v + 8, '>');
            }
            case 0xFA: {
                return new DecodedChar(v + 8, '?');
            }
            case 0xFB: {
                return new DecodedChar(v + 8, '_');
            }
            case 0xFC: {
                return new DecodedChar(v + 8, ' ');
            }
            default: {
                throw FormatException.getFormatInstance();
            }
        }
    }

    private DecodedNumeric decodeNumeric(int v) throws FormatException {
        if(v + 7 > this.information.getSize()) {
            int v1 = this.extractNumericValueFromBitArray(v, 4);
            return v1 == 0 ? new DecodedNumeric(this.information.getSize(), 10, 10) : new DecodedNumeric(this.information.getSize(), v1 - 1, 10);
        }
        int v2 = this.extractNumericValueFromBitArray(v, 7) - 8;
        return new DecodedNumeric(v + 7, v2 / 11, v2 % 11);
    }

    static int extractNumericValueFromBitArray(BitArray bitArray0, int v, int v1) {
        int v3 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(bitArray0.get(v + v2)) {
                v3 |= 1 << v1 - v2 - 1;
            }
        }
        return v3;
    }

    int extractNumericValueFromBitArray(int v, int v1) {
        return GeneralAppIdDecoder.extractNumericValueFromBitArray(this.information, v, v1);
    }

    private boolean isAlphaOr646ToNumericLatch(int v) {
    }

    private boolean isAlphaTo646ToAlphaLatch(int v) {
    }

    private boolean isNumericToAlphaNumericLatch(int v) {
    }

    private boolean isStillAlpha(int v) {
    }

    private boolean isStillIsoIec646(int v) {
    }

    private boolean isStillNumeric(int v) {
    }

    private BlockParsedResult parseAlphaBlock() {
    }

    private DecodedInformation parseBlocks() throws FormatException {
    }

    private BlockParsedResult parseIsoIec646Block() throws FormatException {
    }

    private BlockParsedResult parseNumericBlock() throws FormatException {
    }
}

