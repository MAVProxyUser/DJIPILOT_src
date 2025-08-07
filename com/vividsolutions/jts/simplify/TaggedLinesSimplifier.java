package com.vividsolutions.jts.simplify;

import java.util.Collection;
import java.util.Iterator;

public class TaggedLinesSimplifier {
    private double iKN;
    private LineSegmentIndex iKV;
    private LineSegmentIndex iKW;

    public void O00(double f) {
        this.iKN = f;
    }

    public void Wwwwww(Collection collection0) {
        Iterator iterator0 = collection0.iterator();
        while(iterator0.hasNext()) {
            LineSegmentIndex lineSegmentIndex0 = this.iKV;
            Object object0 = iterator0.next();
            lineSegmentIndex0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TaggedLineString)object0));
        }
        Iterator iterator1 = collection0.iterator();
        while(iterator1.hasNext()) {
            TaggedLineStringSimplifier taggedLineStringSimplifier0 = new TaggedLineStringSimplifier(this.iKV, this.iKW);
            taggedLineStringSimplifier0.O00(this.iKN);
            Object object1 = iterator1.next();
            taggedLineStringSimplifier0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TaggedLineString)object1));
        }
    }
}

