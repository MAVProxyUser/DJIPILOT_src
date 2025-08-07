package com.dji.industry.pilot.playback.ui.photogroup.adapter;

import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.dji.industry.pilot.playback.data.model.Media;
import java.util.List;

public abstract class PhotoGroupAdapter extends Adapter {
    public interface Callback {
        void onClickItem(Media arg1);
    }

    protected List gel;
    protected Callback gjC;
    protected List gjv;

    public void Wwwwwwwwwww(Media media0) {
        this.gjv.remove(media0);
    }

    public boolean Wwwwwwwwwwwwwwww(Media media0) {
        return this.gjv.contains(media0);
    }

    public void Wwwwwwwwwwwwwwwwww(Media media0) {
        if(!this.gjv.contains(media0)) {
            this.gjv.add(media0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback photoGroupAdapter$Callback0) {
    }

    public List bAf() {
    }

    public Callback bBX() {
        return this.gjC;
    }

    public List bBY() {
        return this.gjv;
    }

    public void bT(List list0) {
    }
}

