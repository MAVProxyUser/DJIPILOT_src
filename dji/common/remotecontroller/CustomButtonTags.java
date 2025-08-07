package dji.common.remotecontroller;

public class CustomButtonTags {
    public static final class Builder {
        private short c1ButtonTag;
        private short c2ButtonTag;
        private short c3ButtonTag;

        static short access$100(Builder customButtonTags$Builder0) {
        }

        static short access$200(Builder customButtonTags$Builder0) {
            return customButtonTags$Builder0.c2ButtonTag;
        }

        static short access$300(Builder customButtonTags$Builder0) {
        }

        public CustomButtonTags build() {
            return new CustomButtonTags(this, null);
        }

        public Builder c1ButtonTag(short v) {
        }

        public Builder c2ButtonTag(short v) {
        }

        public Builder c3ButtonTag(short v) {
        }
    }

    private short c1ButtonTag;
    private short c2ButtonTag;
    private short c3ButtonTag;

    private CustomButtonTags(Builder customButtonTags$Builder0) {
    }

    CustomButtonTags(Builder customButtonTags$Builder0, dji.common.remotecontroller.CustomButtonTags.1 customButtonTags$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public short getC1ButtonTag() {
    }

    public short getC2ButtonTag() {
    }

    public short getC3ButtonTag() {
    }

    @Override
    public int hashCode() {
    }

    class dji.common.remotecontroller.CustomButtonTags.1 {
    }

}

