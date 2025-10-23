package com.example.cache.model;

public class CartDataDetail {

    private int productVariantId;
    private int amount;
    private boolean isSelect;
    public CartDataDetail() {
    }
    public int getProductVariantId() {
        return productVariantId;
    }
    public void setProductVariantId(int productVariantId) {
        this.productVariantId = productVariantId;
    }
    public int getAmount() {
        return amount;
    }
    public void setAmount(int amount) {
        this.amount = amount;
    }
    public CartDataDetail(int productVariantId, int amount, boolean isSelect) {
        this.productVariantId = productVariantId;
        this.amount = amount;
    }
    public boolean isSelect() {
        return isSelect;
    }
    public void setSelect(boolean isSelect) {
        this.isSelect = isSelect;
    }
    
}
