package com.example.cache.model;

import java.util.List;

public class CartData {
    private int userId;
    private List<CartDataDetail> listDetails;
    public CartData() {
    }

    public CartData(List<CartDataDetail> listDetails, int userId) {
        this.listDetails = listDetails;
        this.userId = userId;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public List<CartDataDetail> getListDetails() {
        return listDetails;
    }
    public void setListDetails(List<CartDataDetail> listDetails) {
        this.listDetails = listDetails;
    }
    
}
