package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

public class RepeatedFieldBuilder implements BuilderParent {
    static class BuilderExternalList extends AbstractList implements List {
        RepeatedFieldBuilder builder;

        BuilderExternalList(RepeatedFieldBuilder repeatedFieldBuilder0) {
        }

        public Builder get(int v) {
            return this.builder.getBuilder(v);
        }

        @Override
        public Object get(int v) {
            return this.get(v);
        }

        void incrementModCount() {
            ++this.modCount;
        }

        @Override
        public int size() {
            return this.builder.getCount();
        }
    }

    static class MessageExternalList extends AbstractList implements List {
        RepeatedFieldBuilder builder;

        MessageExternalList(RepeatedFieldBuilder repeatedFieldBuilder0) {
        }

        public GeneratedMessage get(int v) {
            return this.builder.getMessage(v);
        }

        @Override
        public Object get(int v) {
        }

        void incrementModCount() {
        }

        @Override
        public int size() {
        }
    }

    static class MessageOrBuilderExternalList extends AbstractList implements List {
        RepeatedFieldBuilder builder;

        MessageOrBuilderExternalList(RepeatedFieldBuilder repeatedFieldBuilder0) {
        }

        public MessageOrBuilder get(int v) {
        }

        @Override
        public Object get(int v) {
        }

        void incrementModCount() {
        }

        @Override
        public int size() {
            return this.builder.getCount();
        }
    }

    private List builders;
    private BuilderExternalList externalBuilderList;
    private MessageExternalList externalMessageList;
    private MessageOrBuilderExternalList externalMessageOrBuilderList;
    private boolean isClean;
    private boolean isMessagesListMutable;
    private List messages;
    private BuilderParent parent;

    public RepeatedFieldBuilder(List list0, boolean z, BuilderParent generatedMessage$BuilderParent0, boolean z1) {
    }

    public RepeatedFieldBuilder addAllMessages(Iterable iterable0) {
    }

    public Builder addBuilder(int v, GeneratedMessage generatedMessage0) {
        this.ensureMutableMessageList();
        this.ensureBuilders();
        SingleFieldBuilder singleFieldBuilder0 = new SingleFieldBuilder(generatedMessage0, this, this.isClean);
        this.messages.add(v, null);
        this.builders.add(v, singleFieldBuilder0);
        this.onChanged();
        this.incrementModCounts();
        return singleFieldBuilder0.getBuilder();
    }

    public Builder addBuilder(GeneratedMessage generatedMessage0) {
        this.ensureMutableMessageList();
        this.ensureBuilders();
        SingleFieldBuilder singleFieldBuilder0 = new SingleFieldBuilder(generatedMessage0, this, this.isClean);
        this.messages.add(null);
        this.builders.add(singleFieldBuilder0);
        this.onChanged();
        this.incrementModCounts();
        return singleFieldBuilder0.getBuilder();
    }

    public RepeatedFieldBuilder addMessage(int v, GeneratedMessage generatedMessage0) {
    }

    public RepeatedFieldBuilder addMessage(GeneratedMessage generatedMessage0) {
    }

    public List build() {
    }

    public void clear() {
    }

    public void dispose() {
        this.parent = null;
    }

    private void ensureBuilders() {
    }

    private void ensureMutableMessageList() {
        if(!this.isMessagesListMutable) {
            this.messages = new ArrayList(this.messages);
            this.isMessagesListMutable = true;
        }
    }

    public Builder getBuilder(int v) {
    }

    public List getBuilderList() {
    }

    public int getCount() {
        return this.messages.size();
    }

    private GeneratedMessage getMessage(int v, boolean z) {
    }

    public GeneratedMessage getMessage(int v) {
    }

    public List getMessageList() {
    }

    public MessageOrBuilder getMessageOrBuilder(int v) {
        List list0 = this.builders;
        if(list0 == null) {
            return (MessageOrBuilder)this.messages.get(v);
        }
        SingleFieldBuilder singleFieldBuilder0 = (SingleFieldBuilder)list0.get(v);
        return singleFieldBuilder0 == null ? ((MessageOrBuilder)this.messages.get(v)) : singleFieldBuilder0.getMessageOrBuilder();
    }

    public List getMessageOrBuilderList() {
    }

    private void incrementModCounts() {
    }

    public boolean isEmpty() {
    }

    @Override  // com.google.protobuf.AbstractMessage$BuilderParent
    public void markDirty() {
    }

    private void onChanged() {
    }

    public void remove(int v) {
    }

    public RepeatedFieldBuilder setMessage(int v, GeneratedMessage generatedMessage0) {
        Internal.checkNotNull(generatedMessage0);
        this.ensureMutableMessageList();
        this.messages.set(v, generatedMessage0);
        List list0 = this.builders;
        if(list0 != null) {
            SingleFieldBuilder singleFieldBuilder0 = (SingleFieldBuilder)list0.set(v, null);
            if(singleFieldBuilder0 != null) {
                singleFieldBuilder0.dispose();
            }
        }
        this.onChanged();
        this.incrementModCounts();
        return this;
    }
}

