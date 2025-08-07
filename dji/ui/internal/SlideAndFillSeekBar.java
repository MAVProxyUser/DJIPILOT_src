package dji.ui.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;

public class SlideAndFillSeekBar extends SeekBar {
    private SeekBar.OnSeekBarChangeListener mxi;

    public SlideAndFillSeekBar(Context context0) {
        this(context0, null);
    }

    public SlideAndFillSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    public SlideAndFillSeekBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void initListener() {

        class dji.ui.internal.SlideAndFillSeekBar.1 implements SeekBar.OnSeekBarChangeListener {
            final SlideAndFillSeekBar mxj;

            dji.ui.internal.SlideAndFillSeekBar.1() {
                SlideAndFillSeekBar.this = slideAndFillSeekBar0;
                super();
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
                if(SlideAndFillSeekBar.this.mxi != null) {
                    SlideAndFillSeekBar.this.mxi.onProgressChanged(SlideAndFillSeekBar.this, v, z);
                }
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar0) {
                if(SlideAndFillSeekBar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlideAndFillSeekBar.this) != null) {
                    SlideAndFillSeekBar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlideAndFillSeekBar.this).onStartTrackingTouch(SlideAndFillSeekBar.this);
                }
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar0) {
            }
        }

    }

    @Override  // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener seekBar$OnSeekBarChangeListener0) {
    }
}

