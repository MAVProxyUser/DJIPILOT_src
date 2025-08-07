package com.dji.scan.qr;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.dji.pubmodule.R.id;
import com.dji.pubmodule.R.layout;
import com.dji.pubmodule.R.styleable;
import com.google.zxing.ResultPoint;
import java.util.List;

public class DecoratedBarcodeView extends FrameLayout {
    public interface TorchListener {
        void caL();

        void caM();
    }

    class WrappedCallback implements BarcodeCallback {
        private BarcodeCallback hkI;
        final DecoratedBarcodeView hkJ;

        public WrappedCallback(DecoratedBarcodeView decoratedBarcodeView0, BarcodeCallback barcodeCallback0) {
        }

        @Override  // com.dji.scan.qr.BarcodeCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeResult barcodeResult0) {
        }

        @Override  // com.dji.scan.qr.BarcodeCallback
        public void dC(List list0) {
            for(Object object0: list0) {
                DecoratedBarcodeView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hkJ).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ResultPoint)object0));
            }
            this.hkI.dC(list0);
        }
    }

    private BarcodeView hkE;
    private ViewfinderView hkF;
    private TextView hkG;
    private TorchListener hkH;

    public DecoratedBarcodeView(Context context0) {
        super(context0);
        this.initialize();
    }

    public DecoratedBarcodeView(Context context0, AttributeSet attributeSet0) {
    }

    public DecoratedBarcodeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwww(Intent intent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, styleable.zxing_view);
        int v = typedArray0.getResourceId(styleable.zxing_view_zxing_scanner_layout, layout.zxing_barcode_scanner);
        typedArray0.recycle();
        DecoratedBarcodeView.inflate(this.getContext(), v, this);
        this.hkE = (BarcodeView)this.findViewById(id.zxing_barcode_surface);
        BarcodeView barcodeView0 = this.hkE;
        if(barcodeView0 != null) {
            barcodeView0.Wwwwwwwwwwwwwwwwwwwwwwww(attributeSet0);
            this.hkF = (ViewfinderView)this.findViewById(id.zxing_viewfinder_view);
            ViewfinderView viewfinderView0 = this.hkF;
            if(viewfinderView0 != null) {
                viewfinderView0.setCameraPreview(this.hkE);
                this.hkG = (TextView)this.findViewById(id.zxing_status_view);
                return;
            }
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeCallback barcodeCallback0) {
    }

    static ViewfinderView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DecoratedBarcodeView decoratedBarcodeView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BarcodeCallback barcodeCallback0) {
    }

    public void caJ() {
        this.hkE.setTorch(true);
        TorchListener decoratedBarcodeView$TorchListener0 = this.hkH;
        if(decoratedBarcodeView$TorchListener0 != null) {
            decoratedBarcodeView$TorchListener0.caL();
        }
    }

    public void caK() {
    }

    public void cao() {
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView)this.findViewById(id.zxing_barcode_surface);
    }

    public TextView getStatusView() {
        return this.hkG;
    }

    public ViewfinderView getViewFinder() {
    }

    private void initialize() {
    }

    @Override  // android.view.View
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    public void pause() {
    }

    public void resume() {
    }

    public void setStatusText(String s) {
    }

    public void setTorchListener(TorchListener decoratedBarcodeView$TorchListener0) {
    }
}

