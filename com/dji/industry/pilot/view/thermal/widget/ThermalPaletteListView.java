package com.dji.industry.pilot.view.thermal.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class ThermalPaletteListView extends RecyclerView implements KeyView {
    class PaletteAdapter extends BaseQuickAdapter {
        final ThermalPaletteListView gLH;

        public PaletteAdapter(int v) {
            super(v);
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, PaletteModel thermalPaletteListView$PaletteModel0) {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(BaseViewHolder baseViewHolder0, Object object0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseViewHolder0, ((PaletteModel)object0));
        }
    }

    class PaletteModel {
        final ThermalPaletteListView gLH;
        public int gLI;
        public String name;
        public int value;

        public PaletteModel(String s, int v, int v1) {
            this.name = s;
            this.gLI = v;
            this.value = v1;
        }
    }

    private KeyPresenter drg;
    private int dwT;
    private DJIKey flK;
    private DJIKey flL;
    private DJIKey flQ;
    private ThermalPalette flR;
    private ThermalPalette[] flS;
    private TypedArray flT;
    private boolean flZ;
    private String[] gLE;
    private PaletteAdapter gLF;
    private ThermalPalette gLG;
    private CompositeDisposable mCompositeDisposable;

    public ThermalPaletteListView(Context context0) {
    }

    public ThermalPaletteListView(Context context0, AttributeSet attributeSet0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.flR = this.gLG;
            this.gLF.notifyDataSetChanged();
        }
    }

    static ThermalPalette Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalPaletteListView thermalPaletteListView0) {
    }

    private void arZ() {
    }

    private void asD() {
    }

    private List getPaletteModels() {
    }

    public static void lambda$65vkgCkpKTCKA_EJqMX7C19hLs8(ThermalPaletteListView thermalPaletteListView0, Boolean boolean0) {
        thermalPaletteListView0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0);
    }

    public static void lambda$JWGTxZopKyJg4l7PogJ0Uk_poOo(ThermalPaletteListView thermalPaletteListView0, BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView
    public void onAttachedToWindow() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView
    public void onDetachedFromWindow() {
    }

    public void setComponentIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

