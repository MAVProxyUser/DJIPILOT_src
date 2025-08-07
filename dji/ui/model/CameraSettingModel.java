package dji.ui.model;

import java.util.List;

public class CameraSettingModel {
    public class ItemInfo {
        private String description;
        private String functionType;
        private Boolean isOnlyPhotoModeSupported;
        private boolean isThermal;
        private String itemType;
        private int lensIndex;
        private boolean show;
        private String title;

        public ItemInfo() {
            this.lensIndex = -1;
        }

        public String getDescription() {
        }

        public String getFunctionType() {
        }

        public String getItemType() {
        }

        public int getLensIndex() {
            return this.lensIndex;
        }

        public String getTitle() {
        }

        public Boolean isOnlyPhotoModeSupported() {
        }

        public boolean isShow() {
        }

        public boolean isThermal() {
        }

        public void setDescription(String s) {
        }

        public void setFunctionType(String s) {
        }

        public void setItemType(String s) {
        }

        public void setLensIndex(int v) {
            this.lensIndex = v;
        }

        public void setOnlyPhotoModeSupported(Boolean boolean0) {
            this.isOnlyPhotoModeSupported = boolean0;
        }

        public void setShow(boolean z) {
        }

        public void setThermal(boolean z) {
        }

        public void setTitle(String s) {
            this.title = s;
        }
    }

    public class Product {
        private String cameraName;
        private boolean flatModeSupported;
        private List itemInfoList;

        public Product(CameraSettingModel cameraSettingModel0) {
        }

        public String getCameraName() {
        }

        public List getItemInfoList() {
        }

        public void setCameraName(String s) {
        }

        public void setItemInfoList(List list0) {
        }
    }

    private List products;

    public List getProducts() {
    }

    public void setProducts(List list0) {
        this.products = list0;
    }
}

