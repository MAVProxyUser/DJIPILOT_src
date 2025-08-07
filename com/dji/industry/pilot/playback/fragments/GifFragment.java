package com.dji.industry.pilot.playback.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.playback.MediaPreviewActivity;
import uk.co.senab.photoview.PhotoViewAttacher.OnPhotoTapListener;

public class GifFragment extends Fragment {
    private Media gfU;

    public static GifFragment Wwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {

        class com.dji.industry.pilot.playback.fragments.GifFragment.1 implements OnPhotoTapListener {
            final GifFragment gfV;

            com.dji.industry.pilot.playback.fragments.GifFragment.1() {
                GifFragment.this = gifFragment0;
                super();
            }

            @Override  // uk.co.senab.photoview.PhotoViewAttacher$OnPhotoTapListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, float f1) {
                ((MediaPreviewActivity)GifFragment.this.getActivity()).bxX();
            }

            @Override  // uk.co.senab.photoview.PhotoViewAttacher$OnPhotoTapListener
            public void bAP() {
            }
        }

    }
}

