package com.chinhlp.base.backend.dto;

import java.util.List;

public class PostProductRequest {

    private List<ProductForm> products;

    public List<ProductForm> getProducts() {
        return products;
    }

    public void setProducts(List<ProductForm> products) {
        this.products = products;
    }
}
