package com.google.firebase.components;

import java.util.List;

public class DependencyCycleException extends DependencyException {
    private final List componentsInCycle;

    public DependencyCycleException(List list0) {
    }

    public List getComponentsInCycle() {
    }
}

