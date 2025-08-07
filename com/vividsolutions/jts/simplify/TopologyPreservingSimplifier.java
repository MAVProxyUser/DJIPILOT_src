package com.vividsolutions.jts.simplify;

import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryComponentFilter;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.util.GeometryTransformer;
import java.util.HashMap;
import java.util.Map;

public class TopologyPreservingSimplifier {
    class LineStringMapBuilderFilter implements GeometryComponentFilter {
        private final TopologyPreservingSimplifier iLc;

        LineStringMapBuilderFilter(TopologyPreservingSimplifier topologyPreservingSimplifier0) {
        }

        @Override  // com.vividsolutions.jts.geom.GeometryComponentFilter
        public void Wwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
            if((geometry0 instanceof LinearRing)) {
                TaggedLineString taggedLineString0 = new TaggedLineString(((LineString)geometry0), 4);
                TopologyPreservingSimplifier.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iLc).put(geometry0, taggedLineString0);
                return;
            }
            if((geometry0 instanceof LineString)) {
                TaggedLineString taggedLineString1 = new TaggedLineString(((LineString)geometry0), 2);
                TopologyPreservingSimplifier.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iLc).put(geometry0, taggedLineString1);
            }
        }
    }

    class LineStringTransformer extends GeometryTransformer {
        private final TopologyPreservingSimplifier iLc;

        LineStringTransformer(TopologyPreservingSimplifier topologyPreservingSimplifier0) {
        }

        @Override  // com.vividsolutions.jts.geom.util.GeometryTransformer
        public CoordinateSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0, Geometry geometry0) {
        }
    }

    private Geometry iBY;
    private TaggedLinesSimplifier iLa;
    private Map iLb;

    public TopologyPreservingSimplifier(Geometry geometry0) {
    }

    public void O00(double f) {
    }

    public static Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f) {
    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TopologyPreservingSimplifier topologyPreservingSimplifier0) {
    }

    public Geometry cLe() {
        this.iLb = new HashMap();
        this.iBY.apply(new LineStringMapBuilderFilter(this));
        this.iLa.Wwwwww(this.iLb.values());
        return new LineStringTransformer(this).Wwwwwwwwwwwwwwwwwwwwwww(this.iBY);
    }
}

