package dji.ui.model.base;

public class ImageAppearance extends Appearance {
    public static abstract class Builder extends dji.ui.model.base.Appearance.Builder {
        public Builder(ImageAppearance imageAppearance0) {
        }

        public abstract ImageAppearance ebO();

        @Override  // dji.ui.model.base.Appearance$Builder
        public Appearance eby() {
        }
    }

    public ImageAppearance(int v, int v1, int v2, int v3, int v4) {
    }

    private ImageAppearance(Builder imageAppearance$Builder0) {
    }

    ImageAppearance(Builder imageAppearance$Builder0, dji.ui.model.base.ImageAppearance.1 imageAppearance$10) {
    }

    public Builder ebN() {
        return new Builder(this) {
            final ImageAppearance mLO;

            {
                ImageAppearance.this = imageAppearance0;
                super(imageAppearance1);
            }

            @Override  // dji.ui.model.base.ImageAppearance$Builder
            public ImageAppearance ebO() {
            }

            @Override  // dji.ui.model.base.ImageAppearance$Builder
            public Appearance eby() {
            }
        };
    }

    @Override  // dji.ui.model.base.Appearance
    public dji.ui.model.base.Appearance.Builder ebx() {
    }
}

