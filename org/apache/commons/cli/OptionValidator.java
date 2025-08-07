package org.apache.commons.cli;

class OptionValidator {
    private static boolean isValidChar(char c) {
        return Character.isJavaIdentifierPart(c);
    }

    private static boolean isValidOpt(char c) {
    }

    static void validateOption(String s) throws IllegalArgumentException {
    }
}

