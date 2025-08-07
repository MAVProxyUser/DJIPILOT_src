package com.vividsolutions.jts.index.strtree;

import com.vividsolutions.jts.index.ItemVisitor;
import com.vividsolutions.jts.util.Assert;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public abstract class AbstractSTRtree {
    public interface IntersectsOp {
        boolean Kkkkkkkkkkkkkkkkk(Object arg1, Object arg2);
    }

    protected AbstractNode iFh;
    private boolean iFi;
    private ArrayList iFj;
    private int iFk;

    public AbstractSTRtree(int v) {
    }

    protected abstract AbstractNode DT(int arg1);

    protected List DU(int v) {
    }

    protected int Illlllllllllllll(double f, double f1) {
    }

    protected void Kkkkkkkkkkkkkkkkkk(Object object0, Object object1) {
    }

    private AbstractNode Wwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    protected List Wwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractNode abstractNode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, AbstractNode abstractNode0, Collection collection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, AbstractNode abstractNode0, ItemVisitor itemVisitor0) {
        for(Object object1: abstractNode0.cHS()) {
            Boundable boundable0 = (Boundable)object1;
            if(!this.cHX().Kkkkkkkkkkkkkkkkk(boundable0.cHU(), object0)) {
                continue;
            }
            if((boundable0 instanceof AbstractNode)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, ((AbstractNode)boundable0), itemVisitor0);
                continue;
            }
            if((boundable0 instanceof ItemBoundable)) {
                itemVisitor0.eB(((ItemBoundable)boundable0).cHZ());
                continue;
            }
            Assert.cLn();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, AbstractNode abstractNode0, List list0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractNode abstractNode0, Object object0) {
        Iterator iterator0 = abstractNode0.cHS().iterator();
        Object object1 = null;
        while(iterator0.hasNext()) {
            Object object2 = iterator0.next();
            Boundable boundable0 = (Boundable)object2;
            if(!(boundable0 instanceof ItemBoundable) || ((ItemBoundable)boundable0).cHZ() != object0) {
                continue;
            }
            object1 = boundable0;
        }
        if(object1 != null) {
            abstractNode0.cHS().remove(object1);
            return true;
        }
        return false;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, AbstractNode abstractNode0, Object object1) {
        boolean z1;
        AbstractNode abstractNode1;
        boolean z = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(abstractNode0, object1);
        if(z) {
            return true;
        }
        for(Object object2: abstractNode0.cHS()) {
            Boundable boundable0 = (Boundable)object2;
            if(!this.cHX().Kkkkkkkkkkkkkkkkk(boundable0.cHU(), object0) || !(boundable0 instanceof AbstractNode)) {
                continue;
            }
            abstractNode1 = (AbstractNode)boundable0;
            z1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, abstractNode1, object1);
            if(z1) {
                goto label_15;
            }
            z = z1;
        }
        z1 = z;
        abstractNode1 = null;
    label_15:
        if(abstractNode1 != null && (abstractNode1.cHS().isEmpty())) {
            abstractNode0.cHS().remove(abstractNode1);
        }
        return z1;
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractNode abstractNode0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ItemVisitor itemVisitor0) {
        if(!this.iFi) {
            this.build();
        }
        if(this.iFj.isEmpty()) {
            Assert.isTrue(this.iFh.cHU() == null);
        }
        if(this.cHX().Kkkkkkkkkkkkkkkkk(this.iFh.cHU(), object0)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, this.iFh, itemVisitor0);
        }
    }

    public void build() {
    }

    protected int cHG() {
    }

    protected AbstractNode cHV() {
    }

    public int cHW() {
    }

    protected abstract IntersectsOp cHX();

    protected List eC(Object object0) {
    }

    protected AbstractNode el(List list0) {
    }

    protected abstract Comparator getComparator();

    protected boolean remove(Object object0, Object object1) {
    }

    protected int size() {
    }
}

