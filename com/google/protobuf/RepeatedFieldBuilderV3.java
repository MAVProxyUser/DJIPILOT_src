package com.google.protobuf;

import java.util.AbstractList;
import java.util.List;

public class RepeatedFieldBuilderV3 implements BuilderParent {
    static class BuilderExternalList extends AbstractList implements List {
        RepeatedFieldBuilderV3 builder;

        BuilderExternalList(RepeatedFieldBuilderV3 repeatedFieldBuilderV30) {
        }

        public Builder get(int v) {
        }

        @Override
        public Object get(int v) {
            return this.get(v);
        }

        void incrementModCount() {
        }

        @Override
        public int size() {
        }
    }

    static class MessageExternalList extends AbstractList implements List {
        RepeatedFieldBuilderV3 builder;

        MessageExternalList(RepeatedFieldBuilderV3 repeatedFieldBuilderV30) {
        }

        public AbstractMessage get(int v) {
        }

        @Override
        public Object get(int v) {
        }

        void incrementModCount() {
            ++this.modCount;
        }

        @Override
        public int size() {
        }
    }

    static class MessageOrBuilderExternalList extends AbstractList implements List {
        RepeatedFieldBuilderV3 builder;

        MessageOrBuilderExternalList(RepeatedFieldBuilderV3 repeatedFieldBuilderV30) {
            this.builder = repeatedFieldBuilderV30;
        }

        public MessageOrBuilder get(int v) {
            return this.builder.getMessageOrBuilder(v);
        }

        @Override
        public Object get(int v) {
        }

        void incrementModCount() {
            ++this.modCount;
        }

        @Override
        public int size() {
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

    public RepeatedFieldBuilderV3(List list0, boolean z, BuilderParent abstractMessage$BuilderParent0, boolean z1) {
    }

    public RepeatedFieldBuilderV3 addAllMessages(Iterable iterable0) {
    }

    public Builder addBuilder(int v, AbstractMessage abstractMessage0) {
        this.ensureMutableMessageList();
        this.ensureBuilders();
        SingleFieldBuilderV3 singleFieldBuilderV30 = new SingleFieldBuilderV3(abstractMessage0, this, this.isClean);
        this.messages.add(v, null);
        this.builders.add(v, singleFieldBuilderV30);
        this.onChanged();
        this.incrementModCounts();
        return singleFieldBuilderV30.getBuilder();
    }

    public Builder addBuilder(AbstractMessage abstractMessage0) {
    }

    public RepeatedFieldBuilderV3 addMessage(int v, AbstractMessage abstractMessage0) {
    }

    public RepeatedFieldBuilderV3 addMessage(AbstractMessage abstractMessage0) {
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
    }

    public Builder getBuilder(int v) {
    }

    public List getBuilderList() {
    }

    public int getCount() {
    }

    private AbstractMessage getMessage(int v, boolean z) {
        List list0 = this.builders;
        if(list0 == null) {
            return (AbstractMessage)this.messages.get(v);
        }
        SingleFieldBuilderV3 singleFieldBuilderV30 = (SingleFieldBuilderV3)list0.get(v);
        if(singleFieldBuilderV30 == null) {
            return (AbstractMessage)this.messages.get(v);
        }
        return z ? singleFieldBuilderV30.build() : singleFieldBuilderV30.getMessage();
    }

    public AbstractMessage getMessage(int v) {
    }

    public List getMessageList() {
    }

    public MessageOrBuilder getMessageOrBuilder(int v) {
    }

    public List getMessageOrBuilderList() {
    }

    private void incrementModCounts() {
    }

    public boolean isEmpty() {
    }

    @Override  // com.google.protobuf.AbstractMessage$BuilderParent
    public void markDirty() {
        this.onChanged();
    }

    private void onChanged() {
    }

    public void remove(int v) {
    }

    public RepeatedFieldBuilderV3 setMessage(int v, AbstractMessage abstractMessage0) {
    }
}

