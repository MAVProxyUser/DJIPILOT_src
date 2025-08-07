package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.os.Build.VERSION;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class ImageViewUtils {
    private static final String TAG;
    private static Method aNK;
    private static boolean aNL;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, Animator animator0) {

        final class androidx.transition.ImageViewUtils.1 extends AnimatorListenerAdapter {
            final ImageView aNM;

            androidx.transition.ImageViewUtils.1(ImageView imageView0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                ImageView.ScaleType imageView$ScaleType0 = (ImageView.ScaleType)this.aNM.getTag(id.save_scale_type);
                this.aNM.setScaleType(imageView$ScaleType0);
                this.aNM.setTag(id.save_scale_type, null);
                if(imageView$ScaleType0 == ImageView.ScaleType.MATRIX) {
                    Matrix matrix0 = (Matrix)this.aNM.getTag(id.save_image_matrix);
                    this.aNM.setImageMatrix(matrix0);
                    this.aNM.setTag(id.save_image_matrix, null);
                }
                animator0.removeListener(this);
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, Matrix matrix0) {
        if(Build.VERSION.SDK_INT < 21) {
            imageView0.setImageMatrix(matrix0);
            return;
        }
        ImageViewUtils.qA();
        Method method0 = ImageViewUtils.aNK;
        if(method0 != null) {
            try {
                method0.invoke(imageView0, matrix0);
                return;
            }
            catch(IllegalAccessException unused_ex) {
                return;
            }
            catch(InvocationTargetException invocationTargetException0) {
            }
            throw new RuntimeException(invocationTargetException0.getCause());
        }
    }

    private static void qA() {
    }
}

