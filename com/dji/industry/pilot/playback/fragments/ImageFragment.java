package com.dji.industry.pilot.playback.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import com.dji.industry.pandora.utils.StringUtil;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.playback.MediaPreviewActivity;
import com.dji.industry.pilot.playback.PlayBackContract.Presenter;
import uk.co.senab.photoview.PhotoView;
import uk.co.senab.photoview.PhotoViewAttacher.OnPhotoTapListener;

public class ImageFragment extends Fragment {
    private Presenter gda;
    private Media gfW;
    private boolean gfX;
    private PhotoView gfY;

    private void Wwwwwwwwwwwwwwwwwwwww(Media media0) throws Exception {
    }

    public static ImageFragment Wwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoView photoView0, boolean z, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoView photoView0, boolean z, String s, String s1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter playBackContract$Presenter0) {
    }

    private void bAQ() {
        Media media0 = this.gfW;
        if(media0 != null && !this.gfX && this.gfY != null) {
            if(!StringUtil.isEmpty(media0.getOrigin())) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gfY, false, this.gfW.getOrigin());
                return;
            }
            if(!StringUtil.isEmpty(this.gfW.getPreview())) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gfY, false, this.gfW.getPreview());
                return;
            }
            this.gda.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gfW).subscribe(new -..Lambda.ImageFragment.OYv9jmik9-4dCBug8oJBJnAls2I(this), new -..Lambda.ImageFragment.fjHiexLYz4YD6N3alXPaUC8_eog(this));
        }
    }

    public static void lambda$OYv9jmik9-4dCBug8oJBJnAls2I(ImageFragment imageFragment0, Media media0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {

        class com.dji.industry.pilot.playback.fragments.ImageFragment.1 implements View.OnClickListener {
            final ImageFragment gfZ;

            com.dji.industry.pilot.playback.fragments.ImageFragment.1(ImageFragment imageFragment0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                ((MediaPreviewActivity)this.gfZ.getActivity()).bxX();
            }
        }


        class com.dji.industry.pilot.playback.fragments.ImageFragment.2 implements OnPhotoTapListener {
            final ImageFragment gfZ;

            com.dji.industry.pilot.playback.fragments.ImageFragment.2(ImageFragment imageFragment0) {
            }

            @Override  // uk.co.senab.photoview.PhotoViewAttacher$OnPhotoTapListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, float f1) {
                ((MediaPreviewActivity)this.gfZ.getActivity()).bxX();
            }

            @Override  // uk.co.senab.photoview.PhotoViewAttacher$OnPhotoTapListener
            public void bAP() {
            }
        }

    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        PhotoView photoView0 = this.gfY;
        if(photoView0 != null) {
            Glide.t(photoView0);
        }
    }

    private void sometimesNaive(Throwable throwable0) throws Exception {
    }
}

