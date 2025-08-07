package org.parboiled.support;

public class Characters {
    public static final Characters ALL;
    public static final Characters NONE;
    private static final char[] NO_CHARS;
    private final char[] chars;
    private final boolean subtractive;

    static {
    }

    private Characters(boolean z, char[] arr_c) {
    }

    public Characters add(char c) {
    }

    public Characters add(Characters characters0) {
    }

    private Characters addToChars(char c) {
    }

    private Characters addToChars(char[] arr_c) {
    }

    public static Characters allBut(char c) {
    }

    public static Characters allBut(String s) {
    }

    public static Characters allBut(char[] arr_c) {
    }

    public boolean contains(char c) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private static boolean equivalent(char[] arr_c, char[] arr_c1) {
    }

    public char[] getChars() {
    }

    @Override
    public int hashCode() {
    }

    private static int indexOf(char[] arr_c, char c) {
        for(int v = 0; v < arr_c.length; ++v) {
            if(arr_c[v] == c) {
                return v;
            }
        }
        return -1;
    }

    public boolean isSubtractive() {
    }

    public static Characters of(char c) {
    }

    public static Characters of(String s) {
    }

    public static Characters of(char[] arr_c) {
    }

    public Characters remove(char c) {
    }

    public Characters remove(Characters characters0) {
    }

    private Characters removeFromChars(char c) {
    }

    private Characters removeFromChars(char[] arr_c) {
        Characters characters0 = this;
        for(int v = 0; v < arr_c.length; ++v) {
            characters0 = characters0.removeFromChars(arr_c[v]);
        }
        return characters0;
    }

    private Characters retainAllChars(char[] arr_c) {
    }

    @Override
    public String toString() {
    }
}

