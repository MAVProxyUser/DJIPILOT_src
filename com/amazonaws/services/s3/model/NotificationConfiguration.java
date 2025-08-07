package com.amazonaws.services.s3.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class NotificationConfiguration {
    private Set events;
    private Filter filter;
    private List objectPrefixes;

    protected NotificationConfiguration() {
    }

    protected NotificationConfiguration(EnumSet enumSet0) {
        this.events = new HashSet();
        this.objectPrefixes = new ArrayList();
        if(enumSet0 != null) {
            for(Object object0: enumSet0) {
                this.events.add(((S3Event)object0).toString());
            }
        }
    }

    protected NotificationConfiguration(String[] arr_s) {
    }

    public void addEvent(S3Event s3Event0) {
    }

    public void addEvent(String s) {
    }

    public void addObjectPrefix(String s) {
    }

    public Set getEvents() {
    }

    public Filter getFilter() {
    }

    @Deprecated
    public List getObjectPrefixes() {
        return this.objectPrefixes;
    }

    public void setEvents(Set set0) {
    }

    public void setFilter(Filter filter0) {
    }

    public void setObjectPrefixes(List list0) {
    }

    public NotificationConfiguration withEvents(Set set0) {
    }

    public NotificationConfiguration withFilter(Filter filter0) {
    }

    @Deprecated
    public NotificationConfiguration withObjectPrefixes(String[] arr_s) {
        this.objectPrefixes.clear();
        if(arr_s != null && arr_s.length > 0) {
            this.objectPrefixes.addAll(Arrays.asList(arr_s));
        }
        return this;
    }
}

