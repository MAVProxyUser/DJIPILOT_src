package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public final class Headers {
    public static final class Builder {
        final List namesAndValues;

        public Builder() {
            this.namesAndValues = new ArrayList(20);
        }

        public Builder add(String s) {
        }

        public Builder add(String s, String s1) {
        }

        public Builder add(String s, Date date0) {
        }

        public Builder addAll(Headers headers0) {
            int v = headers0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                this.addLenient(headers0.name(v1), headers0.value(v1));
            }
            return this;
        }

        Builder addLenient(String s) {
        }

        Builder addLenient(String s, String s1) {
        }

        public Builder addUnsafeNonAscii(String s, String s1) {
        }

        public Headers build() {
            return new Headers(this);
        }

        public String get(String s) {
        }

        public Builder removeAll(String s) {
        }

        public Builder set(String s, String s1) {
        }

        public Builder set(String s, Date date0) {
        }
    }

    private final String[] namesAndValues;

    Headers(Builder headers$Builder0) {
    }

    private Headers(String[] arr_s) {
    }

    public long byteCount() {
    }

    static void checkName(String s) {
    }

    static void checkValue(String s, String s1) {
    }

    @Override
    public boolean equals(@Nullable Object object0) {
        return ((object0 instanceof Headers)) && (Arrays.equals(((Headers)object0).namesAndValues, this.namesAndValues));
    }

    private static String get(String[] arr_s, String s) {
    }

    public String get(String s) {
    }

    public Date getDate(String s) {
    }

    @Override
    public int hashCode() {
    }

    public String name(int v) {
    }

    public Set names() {
    }

    public Builder newBuilder() {
    }

    public static Headers of(Map map0) {
        if(map0 != null) {
            String[] arr_s = new String[map0.size() * 2];
            int v = 0;
            for(Object object0: map0.entrySet()) {
                if(((Map.Entry)object0).getKey() != null && ((Map.Entry)object0).getValue() != null) {
                    String s = ((String)((Map.Entry)object0).getKey()).trim();
                    String s1 = ((String)((Map.Entry)object0).getValue()).trim();
                    Headers.checkName(s);
                    Headers.checkValue(s1, s);
                    arr_s[v] = s;
                    arr_s[v + 1] = s1;
                    v += 2;
                    continue;
                }
                throw new IllegalArgumentException("Headers cannot be null");
            }
            return new Headers(arr_s);
        }
        throw new NullPointerException("headers == null");
    }

    public static Headers of(String[] arr_s) {
    }

    public int size() {
    }

    public Map toMultimap() {
    }

    @Override
    public String toString() {
    }

    public String value(int v) {
        return this.namesAndValues[v * 2 + 1];
    }

    public List values(String s) {
        int v = this.size();
        List list0 = null;
        for(int v1 = 0; v1 < v; ++v1) {
            if(s.equalsIgnoreCase(this.name(v1))) {
                if(list0 == null) {
                    list0 = new ArrayList(2);
                }
                list0.add(this.value(v1));
            }
        }
        return list0 == null ? Collections.emptyList() : Collections.unmodifiableList(list0);
    }
}

