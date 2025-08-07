package com.dji.diagnostic.faq.model;

import dji.common.product.Model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AircraftModel extends Enum {
    public static final enum AircraftModel MATRICE_210_RTK;
    public static final enum AircraftModel MATRICE_210_RTK_V2;
    public static final enum AircraftModel MATRICE_210_V2;
    public static final enum AircraftModel MATRICE_300_RTK;
    public static final enum AircraftModel UNKNOWN;
    private static final AircraftModel[] bXg;
    private Model model;
    private int typeId;

    static {
        AircraftModel.MATRICE_210_V2 = new AircraftModel("MATRICE_210_V2", 0, 600, Model.MATRICE_210_V2);
        AircraftModel.MATRICE_210_RTK = new AircraftModel("MATRICE_210_RTK", 1, 610, Model.MATRICE_210_RTK);
        AircraftModel.MATRICE_210_RTK_V2 = new AircraftModel("MATRICE_210_RTK_V2", 2, 620, Model.MATRICE_210_RTK_V2);
        AircraftModel.MATRICE_300_RTK = new AircraftModel("MATRICE_300_RTK", 3, 700, Model.MATRICE_300_RTK);
        AircraftModel.UNKNOWN = new AircraftModel("UNKNOWN", 4, 0, Model.UNKNOWN_AIRCRAFT);
        AircraftModel.bXg = new AircraftModel[]{AircraftModel.MATRICE_210_V2, AircraftModel.MATRICE_210_RTK, AircraftModel.MATRICE_210_RTK_V2, AircraftModel.MATRICE_300_RTK, AircraftModel.UNKNOWN};
    }

    private AircraftModel(String s, int v, int v1, Model model0) {
    }

    public static AircraftModel find(int v) {
    }

    public static AircraftModel find(Model model0) {
    }

    public Model getModel() {
    }

    public int getTypeId() {
    }

    public static AircraftModel valueOf(String s) {
    }

    public static AircraftModel[] values() {
    }
}

