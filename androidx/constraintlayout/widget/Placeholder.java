package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

public class Placeholder extends View {
    private int Ik;
    private View Im;
    private int In;

    public Placeholder(Context context0) {
        super(context0);
        this.Ik = -1;
        this.Im = null;
        this.In = 4;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }

    public Placeholder(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.Ik = -1;
        this.Im = null;
        this.In = 4;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0);
    }

    public Placeholder(Context context0, AttributeSet attributeSet0, int v) {
    }

    public Placeholder(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0) {
        if(this.Im == null) {
            return;
        }
        LayoutParams constraintLayout$LayoutParams0 = (LayoutParams)this.getLayoutParams();
        LayoutParams constraintLayout$LayoutParams1 = (LayoutParams)this.Im.getLayoutParams();
        constraintLayout$LayoutParams1.Ff.setVisibility(0);
        constraintLayout$LayoutParams0.Ff.setWidth(constraintLayout$LayoutParams1.Ff.getWidth());
        constraintLayout$LayoutParams0.Ff.setHeight(constraintLayout$LayoutParams1.Ff.getHeight());
        constraintLayout$LayoutParams1.Ff.setVisibility(8);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0) {
    }

    public View getContent() {
    }

    public int getEmptyVisibility() {
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
    }

    public void setContentId(int v) {
    }

    public void setEmptyVisibility(int v) {
    }
}

