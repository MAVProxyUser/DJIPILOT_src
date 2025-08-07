package com.dji.industry.pilot.upgrade2.firmware;

import android.util.SparseArray;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import javax.inject.Inject;

public class ComponentVersionHelper {
    private CameraRepository cNe;
    private KeyManagerDataRepository eiX;
    private DJIKey gAN;
    private DJIKey gAO;
    private SparseArray gAP;
    private SparseArray gAQ;
    private SparseArray gAR;

    @Inject
    public ComponentVersionHelper(KeyManagerDataRepository keyManagerDataRepository0, CameraRepository cameraRepository0) {
        this.gAP = new SparseArray();
        this.gAQ = new SparseArray();
        this.gAR = new SparseArray();
        this.eiX = keyManagerDataRepository0;
        this.cNe = cameraRepository0;
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) throws Exception {
    }

    public boolean acg() {
    }

    public String aci() {
        ProductKey productKey0 = ProductKey.create("ModelName");
        return ((Model)this.eiX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(productKey0, Model.UNKNOWN_AIRCRAFT)).getDisplayName();
    }

    public Observable alo() {
    }

    public String bCL() {
    }

    public Observable bLH() {
    }

    public String bLI() {
    }

    public Observable bLJ() {
    }

    public boolean bLK() {
    }

    public boolean bLL() {
    }

    public String bLM() {
    }

    private static Boolean cI(Object object0) throws Exception {
    }

    private static Boolean cJ(Object object0) throws Exception {
    }

    private static String cK(Object object0) throws Exception {
    }

    private static String cL(Object object0) throws Exception {
    }

    private static Boolean lG(String s) throws Exception {
    }

    public static Boolean lambda$4xImPZ0EO6w6UAwVu3R0xFbV33o(Object object0) {
    }

    public static Boolean lambda$Cv1gC89SXvbijox8e9YSG9BUaN0(String s) {
    }

    public static ObservableSource lambda$DI86XMPDkGDCTIPu5iXIFG39yaI(ComponentVersionHelper componentVersionHelper0, int v, Object object0) {
    }

    public static Boolean lambda$JP71lWEJvOFce6EnXAboFhxUExI(Object object0) {
        return (Boolean)object0;
    }

    public static String lambda$YRmzv_jvohUsCQLLdnJAPWfeoFE(Object object0) {
    }

    public static String lambda$eXBKqk7b38kZKgrv33ASYLICYt0(Object object0) {
    }

    public String vi(int v) {
    }

    public String wA(int v) {
    }

    public String wB(int v) {
    }

    public String wC(int v) {
    }

    public Observable wD(int v) {
    }

    public Observable wE(int v) {
    }

    public String wF(int v) {
    }

    private int wG(int v) {
    }

    public String wz(int v) {
    }
}

