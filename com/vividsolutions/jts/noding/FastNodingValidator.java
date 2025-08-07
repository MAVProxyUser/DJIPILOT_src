package com.vividsolutions.jts.noding;

import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.TopologyException;
import java.util.Collection;

public class FastNodingValidator {
    private LineIntersector iEx;
    private Collection iGm;
    private InteriorIntersectionFinder iGn;
    private boolean isValid;

    public FastNodingValidator(Collection collection0) {
    }

    public void cGV() {
        this.execute();
        if(this.isValid) {
            return;
        }
        throw new TopologyException(this.getErrorMessage(), this.iGn.cIT());
    }

    private void cIS() {
    }

    private void execute() {
    }

    public String getErrorMessage() {
    }

    public boolean isValid() {
    }
}

