package com.dji.industry.pilot.flightbase.setting.payload.view;

import android.content.Context;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell.OnValueChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.PayloadWidgetModel;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class PayloadEditorCell extends EditorCell implements OnValueChangedListener, KeyView {
    private static final String TAG;
    private PayloadDataRepository dLW;
    private CompositeDisposable dTP;
    private KeyPresenter drg;
    private PayloadWidgetModel eha;
    private DJIKey ehb;

    public PayloadEditorCell(Context context0, PayloadWidgetModel payloadWidgetModel0) {
        super(context0);
        this.eha = payloadWidgetModel0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadWidgetModel0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetModel payloadWidgetModel0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.EditorCell$OnValueChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0, int v, int v1) {
    }

    public static void lambda$N4CHqln6DGr9EKHiFWFiQNY9US0(PayloadEditorCell payloadEditorCell0, int v, Boolean boolean0) {
    }

    private void oV(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

