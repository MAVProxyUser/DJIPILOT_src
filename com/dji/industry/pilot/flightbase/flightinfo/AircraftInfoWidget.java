package com.dji.industry.pilot.flightbase.flightinfo;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.R.styleable;

public class AircraftInfoWidget extends ConstraintLayout {
    private boolean chq;
    private int chs;
    private int chu;
    private int chw;
    private Paint chx;
    private TextView dxZ;
    private ImageView mIcon;
    private TextView mTitle;

    public AircraftInfoWidget(Context context0) {
    }

    public AircraftInfoWidget(Context context0, AttributeSet attributeSet0) {
    }

    public AircraftInfoWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        AircraftInfoWidget.inflate(context0, 0x7F0D0040, this);  // layout:activity_aircraft_info_item
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, styleable.AircraftInfoWidget, v, 0);
        this.mIcon = (ImageView)this.findViewById(0x7F0A0126);  // id:aircraft_info_icon
        this.mTitle = (TextView)this.findViewById(0x7F0A0127);  // id:aircraft_info_title
        this.dxZ = (TextView)this.findViewById(0x7F0A0128);  // id:aircraft_info_value
        if(typedArray0.hasValue(4)) {
            this.mIcon.setBackgroundResource(typedArray0.getResourceId(4, 0));
        }
        this.mTitle.setText(typedArray0.getString(5));
        this.mTitle.setTextSize(0, typedArray0.getDimension(7, 14.0f));
        this.mTitle.setTextColor(typedArray0.getColor(6, this.getResources().getColor(0x7F060185)));  // color:list_item_title
        this.dxZ.setText(typedArray0.getString(8));
        this.dxZ.setTextSize(0, typedArray0.getDimension(10, 14.0f));
        this.dxZ.setTextColor(typedArray0.getColor(9, this.getResources().getColor(0x7F060185)));  // color:list_item_title
        this.chq = typedArray0.getBoolean(1, false);
        this.chs = typedArray0.getColor(0, this.getResources().getColor(0x7F0600D6));  // color:dic_color_c20_divider
        this.chu = typedArray0.getDimensionPixelSize(2, AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, 1.0f));
        this.chw = typedArray0.getDimensionPixelSize(3, 0);
        this.chx.setColor(this.chs);
        typedArray0.recycle();
        this.setWillNotDraw(false);
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    public void setValue(String s) {
    }
}

