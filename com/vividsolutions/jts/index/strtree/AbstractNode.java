package com.vividsolutions.jts.index.strtree;

import com.vividsolutions.jts.util.Assert;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractNode implements Boundable {
    private ArrayList iFf;
    private Object iFg;
    private int level;

    public AbstractNode(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boundable boundable0) {
        Assert.isTrue(this.iFg == null);
        this.iFf.add(boundable0);
    }

    public List cHS() {
    }

    protected abstract Object cHT();

    @Override  // com.vividsolutions.jts.index.strtree.Boundable
    public Object cHU() {
        if(this.iFg == null) {
            this.iFg = this.cHT();
        }
        return this.iFg;
    }

    public int getLevel() {
    }
}

