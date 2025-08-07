package com.dji.industry.pilot.playback;

import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.SeekBar;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import com.dji.industry.pandora.utils.ConfigurationEvent;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.playback.util.ColorPalette;
import com.dji.industry.pilot.playback.util.ThemeHelper;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.typeface.IIcon;
import java.util.ArrayList;

public abstract class ThemedActivity extends AppActivity {
    private ThemeHelper gde;
    private boolean gdf;
    private boolean gdg;
    private boolean gdh;

    public void Kkkkkkkkkkkkkkkkkkkk(int v, boolean z) {
    }

    protected ArrayAdapter Wwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, int v) {
        ThemeHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(editText0, v);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioButton radioButton0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollView scrollView0) {
    }

    public IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIcon iIcon0) {
        return this.gde.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iIcon0);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioButton radioButton0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBar seekBar0) {
        this.gde.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(seekBar0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchCompat switchCompat0, int v) {
    }

    public void bxV() {
        if(Build.VERSION.SDK_INT >= 21) {
            if(this.bzh()) {
                this.getWindow().setNavigationBarColor(this.getPrimaryColor());
                return;
            }
            this.getWindow().setNavigationBarColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.getApplicationContext(), 0x7F0601B9));  // color:md_black_1000
        }
    }

    protected void bxW() {
        if(Build.VERSION.SDK_INT >= 21) {
            if(this.bzi()) {
                this.getWindow().setStatusBarColor(ColorPalette.vE(this.getPrimaryColor()));
                return;
            }
            this.getWindow().setStatusBarColor(this.getPrimaryColor());
        }
    }

    public void bzg() {
    }

    public boolean bzh() {
    }

    public boolean bzi() {
    }

    protected boolean bzj() {
    }

    protected boolean bzk() {
        return 0xFF - SharedPreferencesUtil.getInt("set_alpha", 0, false) == 0xFF;
    }

    public int bzl() {
        return 0xFF - SharedPreferencesUtil.getInt("set_alpha", 0, false);
    }

    public int bzm() {
    }

    public int bzn() {
    }

    protected Drawable bzo() {
    }

    protected int bzp() {
    }

    public int bzq() {
    }

    public int bzr() {
    }

    public int bzs() {
    }

    protected int bzt() {
    }

    public int bzu() {
    }

    protected int bzv() {
    }

    protected int bzw() {
    }

    protected int getBackgroundColor() {
        return this.gde.getBackgroundColor();
    }

    public int getPrimaryColor() {
    }

    public int getTextColor() {
    }

    public void kF(String s) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onEvent3MainThread(ConfigurationEvent configurationEvent0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onResume() {
    }
}

