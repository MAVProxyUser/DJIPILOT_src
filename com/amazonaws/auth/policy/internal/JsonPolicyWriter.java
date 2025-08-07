package com.amazonaws.auth.policy.internal;

import com.amazonaws.auth.policy.Policy;
import com.amazonaws.auth.policy.Principal;
import com.amazonaws.logging.Log;
import com.amazonaws.util.json.AwsJsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class JsonPolicyWriter {
    static class ConditionsByKey {
        private Map conditionsByKey;

        public ConditionsByKey() {
            this.conditionsByKey = new HashMap();
        }

        public void addValuesToKey(String s, List list0) {
        }

        public boolean containsKey(String s) {
            return this.conditionsByKey.containsKey(s);
        }

        public List getConditionsByKey(String s) {
            return (List)this.conditionsByKey.get(s);
        }

        public Map getConditionsByKey() {
        }

        public Set keySet() {
            return this.conditionsByKey.keySet();
        }

        public void setConditionsByKey(Map map0) {
        }
    }

    private AwsJsonWriter jsonWriter;
    private static final Log log;
    private final Writer writer;

    static {
    }

    private Map groupConditionsByTypeAndKey(List list0) {
    }

    private Map groupPrincipalByScheme(List list0) {
        Map map0 = new HashMap();
        for(Object object0: list0) {
            String s = ((Principal)object0).getProvider();
            if(!map0.containsKey(s)) {
                map0.put(s, new ArrayList());
            }
            ((List)map0.get(s)).add(((Principal)object0).getId());
        }
        return map0;
    }

    private boolean isNotNull(Object object0) {
    }

    private String jsonStringOf(Policy policy0) throws IOException {
    }

    private void writeActions(List list0) throws IOException {
    }

    private void writeConditions(List list0) throws IOException {
    }

    private void writeJsonArray(String s, List list0) throws IOException {
    }

    private void writeJsonArrayEnd() throws IOException {
    }

    private void writeJsonArrayStart(String s) throws IOException {
    }

    private void writeJsonKeyValue(String s, String s1) throws IOException {
        this.jsonWriter.name(s);
        this.jsonWriter.value(s1);
    }

    private void writeJsonObjectEnd() throws IOException {
    }

    private void writeJsonObjectStart(String s) throws IOException {
    }

    public String writePolicyToString(Policy policy0) {
    }

    private void writePrincipals(List list0) throws IOException {
    }

    private void writeResources(List list0) throws IOException {
    }
}

