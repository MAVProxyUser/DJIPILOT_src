package com.dji.industry.pilot.playback.fragments;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.pano.object.OnSpherePanoramaViewClickListener;
import com.dji.industry.pilot.pano.object.OnViewerModeChangeListener;
import com.dji.industry.pilot.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.pano.view.SpherePanoramaView;
import com.dji.industry.pilot.playback.PlayBackContract.Presenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class SpherePanoramaFragment extends Fragment implements OnSpherePanoramaViewClickListener, OnViewerModeChangeListener {
    public interface SpherePanoramaCallback extends OnSpherePanoramaViewClickListener, OnViewerModeChangeListener {
    }

    private Media gcE;
    private Presenter gda;
    private static final String gga;
    private SpherePanoramaView ggb;
    private SpherePanoramaCallback ggc;
    private final CompositeDisposable mCompositeDisposable;

    private void Wwwwwwwwwwwwwwwwwww(Media media0) throws Exception {
        this.ggb.setImagePath(this.gcE.getPreview());
        this.ggb.setup();
    }

    public static SpherePanoramaFragment Wwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    @Override  // com.dji.industry.pilot.pano.object.OnViewerModeChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode panoramaViewerMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter playBackContract$Presenter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaCallback spherePanoramaFragment$SpherePanoramaCallback0) {
    }

    private void destroy() {
    }

    public PanoramaViewerMode getViewerMode() {
    }

    public static void lambda$-O8gGUo8ZWexOR8m3zRXl-K2Sdw(SpherePanoramaFragment spherePanoramaFragment0, Media media0) {
    }

    @Override  // com.dji.industry.pilot.pano.object.OnSpherePanoramaViewClickListener
    public void onClick() {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if(z) {
            this.setup();
            return;
        }
        this.destroy();
    }

    public void setViewerMode(PanoramaViewerMode panoramaViewerMode0) {
    }

    private void setup() {
        if(this.gcE == null) {
            this.gcE = (Media)this.getArguments().getSerializable("key_media");
        }
        Media media0 = this.gcE;
        if(media0 != null) {
            if(this.ggb == null) {
                return;
            }
            if(!TextUtils.isEmpty(media0.getOrigin())) {
                this.ggb.setImagePath(this.gcE.getOrigin());
                this.ggb.setup();
                return;
            }
            if(!TextUtils.isEmpty(this.gcE.getPreview())) {
                this.ggb.setImagePath(this.gcE.getPreview());
                this.ggb.setup();
                return;
            }
            Presenter playBackContract$Presenter0 = this.gda;
            if(playBackContract$Presenter0 != null) {
                Disposable disposable0 = playBackContract$Presenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gcE).subscribe(new -..Lambda.SpherePanoramaFragment.-O8gGUo8ZWexOR8m3zRXl-K2Sdw(this));
                this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            }
        }
    }
}

