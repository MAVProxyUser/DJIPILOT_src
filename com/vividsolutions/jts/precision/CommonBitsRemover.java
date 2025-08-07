package com.vividsolutions.jts.precision;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateFilter;
import com.vividsolutions.jts.geom.Geometry;

public class CommonBitsRemover {
    class CommonCoordinateFilter implements CoordinateFilter {
        private CommonBits iKE;
        private CommonBits iKF;
        private final CommonBitsRemover iKG;

        CommonCoordinateFilter(CommonBitsRemover commonBitsRemover0) {
        }

        @Override  // com.vividsolutions.jts.geom.CoordinateFilter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
        }

        public Coordinate cLc() {
            double f = this.iKF.cLb();
            return new Coordinate(this.iKE.cLb(), f);
        }
    }

    class Translater implements CoordinateFilter {
        private final CommonBitsRemover iKG;
        Coordinate iKH;

        public Translater(CommonBitsRemover commonBitsRemover0, Coordinate coordinate0) {
        }

        @Override  // com.vividsolutions.jts.geom.CoordinateFilter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
            coordinate0.x += this.iKH.x;
            coordinate0.y += this.iKH.y;
        }
    }

    private Coordinate iKC;
    private CommonCoordinateFilter iKD;

    public void Kkkkkkkkkkkk(Geometry geometry0) {
    }

    public Geometry Kkkkkkkkkkkkk(Geometry geometry0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    public Coordinate cLc() {
        return this.iKC;
    }
}

