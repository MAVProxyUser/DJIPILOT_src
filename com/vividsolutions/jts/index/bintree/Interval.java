package com.vividsolutions.jts.index.bintree;

public class Interval {
    public double iEO;
    public double iEP;

    public Interval() {
    }

    public Interval(double f, double f1) {
        this.Illllllllllllllllll(f, f1);
    }

    public Interval(Interval interval0) {
    }

    public boolean IIlllllll(double f) {
    }

    public void Illllllllllllllllll(double f, double f1) {
        this.iEO = f;
        this.iEP = f1;
        if((f > f1)) {
            this.iEO = f1;
            this.iEP = f;
        }
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interval interval0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interval interval0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interval interval0) {
    }

    public boolean contains(double f, double f1) {
        return ((f >= this.iEO)) && ((f1 <= this.iEP));
    }

    public double getMax() {
    }

    public double getMin() {
    }

    public double getWidth() {
    }

    public boolean overlaps(double f, double f1) {
    }

    @Override
    public String toString() {
    }
}

