package com.loc;

public final class x {
    private final int a;
    private int b;

    private x a(long v) {
    }

    public final int a() {
        return this.b;
    }

    public final x a(Object object0) {
        if(object0 == null) {
            this.b *= this.a;
            return this;
        }
        if(!object0.getClass().isArray()) {
            this.b = this.b * this.a + object0.hashCode();
            return this;
        }
        int v = 0;
        if(!(object0 instanceof long[])) {
            goto label_10;
        }
        if(((long[])object0) == null) {
            this.b *= this.a;
            return this;
        }
        while(v < ((long[])object0).length) {
            this.a(((long[])object0)[v]);
            ++v;
            continue;
        label_10:
            if(!(object0 instanceof int[])) {
                goto label_16;
            }
            if(((int[])object0) == null) {
                this.b *= this.a;
                return this;
            }
            while(true) {
            label_12:
                if(v >= ((int[])object0).length) {
                    return this;
                }
                this.b = this.b * this.a + ((int[])object0)[v];
                ++v;
                goto label_12;
            label_16:
                if(!(object0 instanceof short[])) {
                    goto label_22;
                }
                if(((short[])object0) == null) {
                    this.b *= this.a;
                    return this;
                }
                while(true) {
                label_18:
                    if(v >= ((short[])object0).length) {
                        return this;
                    }
                    this.b = this.b * this.a + ((short[])object0)[v];
                    ++v;
                    goto label_18;
                label_22:
                    if(!(object0 instanceof char[])) {
                        goto label_28;
                    }
                    if(((char[])object0) == null) {
                        this.b *= this.a;
                        return this;
                    }
                    while(true) {
                    label_24:
                        if(v >= ((char[])object0).length) {
                            return this;
                        }
                        this.b = this.b * this.a + ((char[])object0)[v];
                        ++v;
                        goto label_24;
                    label_28:
                        if(!(object0 instanceof byte[])) {
                            goto label_34;
                        }
                        if(((byte[])object0) == null) {
                            this.b *= this.a;
                            return this;
                        }
                        while(true) {
                        label_30:
                            if(v >= ((byte[])object0).length) {
                                return this;
                            }
                            this.b = this.b * this.a + ((byte[])object0)[v];
                            ++v;
                            goto label_30;
                        label_34:
                            if(!(object0 instanceof double[])) {
                                goto label_40;
                            }
                            if(((double[])object0) == null) {
                                this.b *= this.a;
                                return this;
                            }
                            while(true) {
                            label_36:
                                if(v >= ((double[])object0).length) {
                                    return this;
                                }
                                this.a(Double.doubleToLongBits(((double[])object0)[v]));
                                ++v;
                                goto label_36;
                            label_40:
                                if(!(object0 instanceof float[])) {
                                    goto label_46;
                                }
                                if(((float[])object0) == null) {
                                    this.b *= this.a;
                                    return this;
                                }
                                while(true) {
                                label_42:
                                    if(v >= ((float[])object0).length) {
                                        return this;
                                    }
                                    this.b = this.b * this.a + Float.floatToIntBits(((float[])object0)[v]);
                                    ++v;
                                    goto label_42;
                                label_46:
                                    if(!(object0 instanceof boolean[])) {
                                        this.a(((Object[])object0));
                                        return this;
                                    }
                                    if(((boolean[])object0) == null) {
                                        this.b *= this.a;
                                        return this;
                                    }
                                    while(true) {
                                        if(v >= ((boolean[])object0).length) {
                                            return this;
                                        }
                                        this.b = this.b * this.a + (((boolean[])object0)[v] ^ 1);
                                        ++v;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return this;
    }

    public final x a(Object[] arr_object) {
    }

    @Override
    public final int hashCode() {
    }
}

