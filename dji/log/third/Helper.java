package dji.log.third;

final class Helper {
    static boolean equals(CharSequence charSequence0, CharSequence charSequence1) {
        if(charSequence0 == charSequence1) {
            return true;
        }
        if(charSequence0 != null && charSequence1 != null) {
            int v = charSequence0.length();
            if(v == charSequence1.length()) {
                if(((charSequence0 instanceof String)) && ((charSequence1 instanceof String))) {
                    return charSequence0.equals(charSequence1);
                }
                for(int v1 = 0; v1 < v; ++v1) {
                    if(charSequence0.charAt(v1) != charSequence1.charAt(v1)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    static String getStackTraceString(Throwable throwable0) {
    }

    static boolean isEmpty(CharSequence charSequence0) {
        return charSequence0 == null || charSequence0.length() == 0;
    }
}

