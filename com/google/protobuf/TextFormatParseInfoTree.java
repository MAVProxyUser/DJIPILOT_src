package com.google.protobuf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TextFormatParseInfoTree {
    public static class Builder {
        private Map locationsFromField;
        private Map subtreeBuildersFromField;

        private Builder() {
        }

        Builder(com.google.protobuf.TextFormatParseInfoTree.1 textFormatParseInfoTree$10) {
        }

        public TextFormatParseInfoTree build() {
        }

        public Builder getBuilderForSubMessageField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder setLocation(FieldDescriptor descriptors$FieldDescriptor0, TextFormatParseLocation textFormatParseLocation0) {
            List list0 = (List)this.locationsFromField.get(descriptors$FieldDescriptor0);
            if(list0 == null) {
                list0 = new ArrayList();
                this.locationsFromField.put(descriptors$FieldDescriptor0, list0);
            }
            list0.add(textFormatParseLocation0);
            return this;
        }
    }

    private Map locationsFromField;
    Map subtreesFromField;

    private TextFormatParseInfoTree(Map map0, Map map1) {
    }

    TextFormatParseInfoTree(Map map0, Map map1, com.google.protobuf.TextFormatParseInfoTree.1 textFormatParseInfoTree$10) {
    }

    public static Builder builder() {
        return new Builder(null);
    }

    private static Object getFromList(List list0, int v, FieldDescriptor descriptors$FieldDescriptor0) {
    }

    public TextFormatParseLocation getLocation(FieldDescriptor descriptors$FieldDescriptor0, int v) {
    }

    public List getLocations(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    public TextFormatParseInfoTree getNestedTree(FieldDescriptor descriptors$FieldDescriptor0, int v) {
    }

    public List getNestedTrees(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    class com.google.protobuf.TextFormatParseInfoTree.1 {
    }

}

