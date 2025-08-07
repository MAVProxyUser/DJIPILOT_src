package dji.ui.base;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.widget.ImageButton;
import android.widget.ImageView;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.utils.DJIUnitUtil.UnitType;

public abstract class DULButtonWidget extends DULFrameLayoutWidget implements View.OnClickListener {
    protected static final float msA;
    protected static final float msB;
    protected int msC;
    protected ImageButton msD;
    protected ImageView msE;
    protected static UnitType msF;

    static {
    }

    public DULButtonWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void BH(String s) {

        class dji.ui.base.DULButtonWidget.1 implements OnEventListener {
            final DULButtonWidget msG;

            dji.ui.base.DULButtonWidget.1(DULButtonWidget dULButtonWidget0) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    public static void setWidgetUnitType(UnitType dJIUnitUtil$UnitType0) {
    }
}

