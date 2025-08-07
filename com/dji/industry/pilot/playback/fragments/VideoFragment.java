package com.dji.industry.pilot.playback.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.playback.PlayBackContract.Presenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class VideoFragment extends Fragment {
    private Presenter gda;
    private Media ggd;
    private CompositeDisposable mCompositeDisposable;
    private View.OnClickListener onClickListener;

    public static VideoFragment Wwwwwwwwwwwwwwwwww(Media media0) {
        VideoFragment videoFragment0 = new VideoFragment();
        Bundle bundle0 = new Bundle();
        bundle0.putSerializable("video", media0);
        videoFragment0.setArguments(bundle0);
        return videoFragment0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    static Media Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFragment videoFragment0) {
        return videoFragment0.ggd;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, boolean z, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFragment videoFragment0, ImageView imageView0, boolean z, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter playBackContract$Presenter0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {

        class com.dji.industry.pilot.playback.fragments.VideoFragment.1 implements Consumer {
            final ImageView gge;
            final VideoFragment ggf;

            com.dji.industry.pilot.playback.fragments.VideoFragment.1(ImageView imageView0) {
                VideoFragment.this = videoFragment0;
                this.gge = imageView0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwww(Media media0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.playback.fragments.VideoFragment.2 implements Consumer {
            final VideoFragment ggf;

            com.dji.industry.pilot.playback.fragments.VideoFragment.2() {
                VideoFragment.this = videoFragment0;
                super();
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
                LogUtil.e((VideoFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFragment.this).getName() + " " + throwable0.getMessage()), new Object[0]);
            }
        }


        class com.dji.industry.pilot.playback.fragments.VideoFragment.3 implements View.OnClickListener {
            final VideoFragment ggf;

            com.dji.industry.pilot.playback.fragments.VideoFragment.3(VideoFragment videoFragment0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }

    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
    }
}

