package com.dji.industry.pilot.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import dji.common.product.Model;
import dji.midware.data.config.P3.ProductType;
import java.util.Iterator;

public class DJIProductConfigManager {
    private static final String TAG;
    private Context context;
    private static DJIProductConfigManager gDd;
    private DJIProductListModel gDe;

    public DJIProductConfigManager(Context context0) {
    }

    public static DJIProductConfigManager Mm(Context context0) {
    }

    public String Wwwww(ProductType productType0) {
    }

    public int Wwwwww(ProductType productType0) {
        String s = this.Wwwwwwwwwwwwwwwww(productType0).multi_language_sub_type;
        return TextUtils.isEmpty(s) ? 0 : this.context.getResources().getIdentifier(s, "string", "com.dji.industry.pilot");
    }

    public int Wwwwwww(ProductType productType0) {
    }

    public int Wwwwwwww(ProductType productType0) {
    }

    public int Wwwwwwwww(ProductType productType0) {
    }

    public int Wwwwwwwwww(ProductType productType0) {
    }

    public int Wwwwwwwwwww(ProductType productType0) {
        String s = this.Wwwwwwwwwwwwwwwww(productType0).compass_h_desc;
        return this.context.getResources().getIdentifier(s, "string", "com.dji.industry.pilot");
    }

    public int Wwwwwwwwwwww(ProductType productType0) {
        String s = this.Wwwwwwwwwwwwwwwww(productType0).compass_h;
        return this.context.getResources().getIdentifier(s, "drawable", "com.dji.industry.pilot");
    }

    public String Wwwwwwwwwwwww(ProductType productType0) {
    }

    public int Wwwwwwwwwwwwww(ProductType productType0) {
    }

    public Drawable Wwwwwwwwwwwwwww(ProductType productType0) {
    }

    public String Wwwwwwwwwwwwwwww(ProductType productType0) {
    }

    public DJIProductModel Wwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    public int Wwwwwwwwwwwwwwwwww(Model model0) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0, int v) {
    }

    public ProductType ae(String s) {
    }

    public Drawable as(int v, int v1) {
        String s;
        for(Object object0: this.gDe.products) {
            DJIProductModel dJIProductListModel$DJIProductModel0 = (DJIProductModel)object0;
            if(v != dJIProductListModel$DJIProductModel0.value) {
                continue;
            }
            s = dJIProductListModel$DJIProductModel0.pic_connect;
            if(dJIProductListModel$DJIProductModel0.subTypeList != null && dJIProductListModel$DJIProductModel0.subTypeList.size() > 0) {
                Iterator iterator1 = dJIProductListModel$DJIProductModel0.subTypeList.iterator();
                while(true) {
                label_8:
                    if(!iterator1.hasNext()) {
                        break;
                    }
                    Object object1 = iterator1.next();
                    DJIProductSubTypeModel dJIProductListModel$DJIProductSubTypeModel0 = (DJIProductSubTypeModel)object1;
                    if(dJIProductListModel$DJIProductSubTypeModel0.value != v1) {
                        goto label_8;
                    }
                    s = dJIProductListModel$DJIProductSubTypeModel0.pic_connect;
                    break;
                }
            }
            goto label_15;
        }
        s = "";
    label_15:
        int v2 = this.context.getResources().getIdentifier(s, "drawable", "com.dji.industry.pilot");
        return this.context.getResources().getDrawable(v2);
    }

    public String at(int v, int v1) {
    }

    public DJIProductListModel bNl() {
    }

    public static DJIProductConfigManager getInstance() {
    }

    public int xh(int v) {
    }

    class com.dji.industry.pilot.utils.DJIProductConfigManager.1 {
        static final int[] cZP;

        static {
        }
    }

}

