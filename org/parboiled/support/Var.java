package org.parboiled.support;

import java.util.LinkedList;
import org.parboiled.common.Factory;
import org.parboiled.common.Reference;

public class Var extends Reference {
    private Factory initialValueFactory;
    private int level;
    private String name;
    private LinkedList stack;

    public Var() {
    }

    public Var(Object object0) {
        super(object0);
        this.initialValueFactory = new Factory(object0) {
            final Object val$value;

            @Override  // org.parboiled.common.Factory
            public Object create() {
                return this.val$value;
            }
        };
    }

    public Var(Factory factory0) {
    }

    public boolean enterFrame() {
    }

    public boolean exitFrame() {
    }

    public int getLevel() {
    }

    public String getName() {
        return this.name;
    }

    public void setName(String s) {
    }

    @Override
    public String toString() {
    }
}

