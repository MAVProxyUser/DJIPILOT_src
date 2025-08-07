package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.http.HttpDate;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public final class Headers {
    public static final class Builder {
        final List namesAndValues;

        public Builder add(String s) {
        }

        public Builder add(String s, String s1) {
            this.checkNameAndValue(s, s1);
            return this.addLenient(s, s1);
        }

        public Builder addAll(Headers headers0) {
        }

        Builder addLenient(String s) {
        }

        Builder addLenient(String s, String s1) {
        }

        public Headers build() {
        }

        private void checkNameAndValue(String s, String s1) {
        }

        public String get(String s) {
            for(int v = this.namesAndValues.size() - 2; v >= 0; v += -2) {
                if(s.equalsIgnoreCase(((String)this.namesAndValues.get(v)))) {
                    return (String)this.namesAndValues.get(v + 1);
                }
            }
            return null;
        }

        public Builder removeAll(String s) {
            for(int v = 0; v < this.namesAndValues.size(); v += 2) {
                if(s.equalsIgnoreCase(((String)this.namesAndValues.get(v)))) {
                    this.namesAndValues.remove(v);
                    this.namesAndValues.remove(v);
                    v += -2;
                }
            }
            return this;
        }

        public Builder set(String s, String s1) {
            this.checkNameAndValue(s, s1);
            this.removeAll(s);
            this.addLenient(s, s1);
            return this;
        }
    }

    private final String[] namesAndValues;

    Headers(Builder headers$Builder0) {
    }

    private Headers(String[] arr_s) {
        this.namesAndValues = arr_s;
    }

    public long byteCount() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private static String get(String[] arr_s, String s) {
    }

    public String get(String s) {
    }

    @Nullable
    public Date getDate(String s) {
        String s1 = this.get(s);
        return s1 == null ? null : HttpDate.parse(s1);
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
    }

    public static Headers of(String[] arr_s) {
    }

    public int size() {
    }

    public Map toMultimap() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        int v = this.size();
        for(int v1 = 0; v1 < v; ++v1) {
            stringBuilder0.append(this.name(v1));
            stringBuilder0.append(": ");
            stringBuilder0.append(this.value(v1));
            stringBuilder0.append("\n");
        }
        return stringBuilder0.toString();
    }

    public String value(int v) {
    }

    public List values(String s) {
    }
}

