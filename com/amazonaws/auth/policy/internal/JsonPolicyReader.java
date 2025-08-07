package com.amazonaws.auth.policy.internal;

import com.amazonaws.auth.policy.Action;
import com.amazonaws.auth.policy.Condition;
import com.amazonaws.auth.policy.Policy;
import com.amazonaws.auth.policy.Principal;
import com.amazonaws.auth.policy.Statement;
import com.amazonaws.util.json.AwsJsonReader;
import com.amazonaws.util.json.JsonUtils;
import java.io.IOException;
import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;

public class JsonPolicyReader {
    static class NamedAction implements Action {
        private final String actionName;

        public NamedAction(String s) {
        }

        @Override  // com.amazonaws.auth.policy.Action
        public String getActionName() {
        }
    }

    private static final String PRINCIPAL_SCHEMA_SERVICE;
    private static final String PRINCIPAL_SCHEMA_USER;
    private static final String PRINICIPAL_SCHEMA_FEDERATED;
    private AwsJsonReader reader;

    private List actionsOf(AwsJsonReader awsJsonReader0) throws IOException {
    }

    private List conditionsOf(AwsJsonReader awsJsonReader0) throws IOException {
    }

    private void convertConditionRecord(List list0, String s, AwsJsonReader awsJsonReader0) throws IOException {
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            String s1 = awsJsonReader0.nextName();
            LinkedList linkedList0 = new LinkedList();
            if(awsJsonReader0.isContainer()) {
                awsJsonReader0.beginArray();
                while(awsJsonReader0.hasNext()) {
                    linkedList0.add(awsJsonReader0.nextString());
                }
                awsJsonReader0.endArray();
            }
            else {
                linkedList0.add(awsJsonReader0.nextString());
            }
            list0.add(new Condition().withType(s).withConditionKey(s1).withValues(linkedList0));
        }
        awsJsonReader0.endObject();
    }

    public Policy createPolicyFromJsonString(String s) {
        if(s != null) {
            this.reader = JsonUtils.getJsonReader(new StringReader(s));
            Policy policy0 = new Policy();
            LinkedList linkedList0 = new LinkedList();
            try {
                this.reader.beginObject();
                while(this.reader.hasNext()) {
                    String s1 = this.reader.nextName();
                    if("Id".equals(s1)) {
                        policy0.setId(this.reader.nextString());
                        continue;
                    }
                    if("Statement".equals(s1)) {
                        this.reader.beginArray();
                        while(this.reader.hasNext()) {
                            linkedList0.add(this.statementOf(this.reader));
                        }
                        this.reader.endArray();
                        continue;
                    }
                    this.reader.skipValue();
                }
                this.reader.endObject();
            }
            catch(Exception exception0) {
                try {
                    throw new IllegalArgumentException("Unable to generate policy object fron JSON string " + exception0.getMessage(), exception0);
                }
                catch(Throwable throwable0) {
                    try {
                    label_25:
                        this.reader.close();
                    }
                    catch(IOException unused_ex) {
                    }
                    throw throwable0;
                }
            }
            catch(Throwable throwable0) {
                goto label_25;
            }
            try {
                this.reader.close();
            }
            catch(IOException unused_ex) {
            }
            policy0.setStatements(linkedList0);
            return policy0;
        }
        throw new IllegalArgumentException("JSON string cannot be null");
    }

    private Principal createPrincipal(String s, String s1) {
    }

    private List principalOf(AwsJsonReader awsJsonReader0) throws IOException {
    }

    private List resourcesOf(AwsJsonReader awsJsonReader0) throws IOException {
    }

    private Statement statementOf(AwsJsonReader awsJsonReader0) throws IOException {
    }
}

