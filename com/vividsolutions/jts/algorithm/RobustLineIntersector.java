package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;

public class RobustLineIntersector extends LineIntersector {
    private double Wwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    @Override  // com.vividsolutions.jts.algorithm.LineIntersector
    public void Wwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
        this.iBP = false;
        if((Envelope.intersects(coordinate1, coordinate2, coordinate0)) && CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate1, coordinate2, coordinate0) == 0 && CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate2, coordinate1, coordinate0) == 0) {
            this.iBP = true;
            if((coordinate0.equals(coordinate1)) || (coordinate0.equals(coordinate2))) {
                this.iBP = false;
            }
            this.result = 1;
            return;
        }
        this.result = 0;
    }

    private Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    private Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    @Override  // com.vividsolutions.jts.algorithm.LineIntersector
    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    private Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3, Coordinate coordinate4) {
        double f = coordinate0.x < coordinate1.x ? coordinate0.x : coordinate1.x;
        double f1 = coordinate0.x > coordinate1.x ? coordinate0.x : coordinate1.x;
        double f2 = coordinate0.y > coordinate1.y ? coordinate0.y : coordinate1.y;
        double f3 = coordinate2.x < coordinate3.x ? coordinate2.x : coordinate3.x;
        double f4 = coordinate2.y < coordinate3.y ? coordinate2.y : coordinate3.y;
        double f5 = coordinate0.y < coordinate1.y ? coordinate0.y : coordinate1.y;
        double f6 = coordinate2.x > coordinate3.x ? coordinate2.x : coordinate3.x;
        double f7 = coordinate2.y > coordinate3.y ? coordinate2.y : coordinate3.y;
        if((f > f3)) {
            f3 = f;
        }
        if((f1 < f6)) {
            f6 = f1;
        }
        if(f5 <= f4) {
            f5 = f4;
        }
        if((f2 < f7)) {
            f7 = f2;
        }
        coordinate4.x = (f3 + f6) / 2.0;
        coordinate4.y = (f5 + f7) / 2.0;
        coordinate0.x -= coordinate4.x;
        coordinate0.y -= coordinate4.y;
        coordinate1.x -= coordinate4.x;
        coordinate1.y -= coordinate4.y;
        coordinate2.x -= coordinate4.x;
        coordinate2.y -= coordinate4.y;
        coordinate3.x -= coordinate4.x;
        coordinate3.y -= coordinate4.y;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3, Coordinate coordinate4) {
    }
}

