package com.google.android.material.shape;

public class ShapePathModel {
    private static final CornerTreatment DEFAULT_CORNER_TREATMENT;
    private static final EdgeTreatment DEFAULT_EDGE_TREATMENT;
    private EdgeTreatment bottomEdge;
    private CornerTreatment bottomLeftCorner;
    private CornerTreatment bottomRightCorner;
    private EdgeTreatment leftEdge;
    private EdgeTreatment rightEdge;
    private EdgeTreatment topEdge;
    private CornerTreatment topLeftCorner;
    private CornerTreatment topRightCorner;

    static {
        ShapePathModel.DEFAULT_CORNER_TREATMENT = new CornerTreatment();
        ShapePathModel.DEFAULT_EDGE_TREATMENT = new EdgeTreatment();
    }

    public EdgeTreatment getBottomEdge() {
    }

    public CornerTreatment getBottomLeftCorner() {
    }

    public CornerTreatment getBottomRightCorner() {
    }

    public EdgeTreatment getLeftEdge() {
        return this.leftEdge;
    }

    public EdgeTreatment getRightEdge() {
    }

    public EdgeTreatment getTopEdge() {
    }

    public CornerTreatment getTopLeftCorner() {
    }

    public CornerTreatment getTopRightCorner() {
    }

    public void setAllCorners(CornerTreatment cornerTreatment0) {
    }

    public void setAllEdges(EdgeTreatment edgeTreatment0) {
    }

    public void setBottomEdge(EdgeTreatment edgeTreatment0) {
    }

    public void setBottomLeftCorner(CornerTreatment cornerTreatment0) {
    }

    public void setBottomRightCorner(CornerTreatment cornerTreatment0) {
    }

    public void setCornerTreatments(CornerTreatment cornerTreatment0, CornerTreatment cornerTreatment1, CornerTreatment cornerTreatment2, CornerTreatment cornerTreatment3) {
    }

    public void setEdgeTreatments(EdgeTreatment edgeTreatment0, EdgeTreatment edgeTreatment1, EdgeTreatment edgeTreatment2, EdgeTreatment edgeTreatment3) {
        this.leftEdge = edgeTreatment0;
        this.topEdge = edgeTreatment1;
        this.rightEdge = edgeTreatment2;
        this.bottomEdge = edgeTreatment3;
    }

    public void setLeftEdge(EdgeTreatment edgeTreatment0) {
        this.leftEdge = edgeTreatment0;
    }

    public void setRightEdge(EdgeTreatment edgeTreatment0) {
    }

    public void setTopEdge(EdgeTreatment edgeTreatment0) {
    }

    public void setTopLeftCorner(CornerTreatment cornerTreatment0) {
    }

    public void setTopRightCorner(CornerTreatment cornerTreatment0) {
    }
}

