package com.chinhlp.base.backend.controller.client;

import com.chinhlp.base.backend.dto.DeleteProductRequest;
import com.chinhlp.base.backend.dto.PostProductRequest;
import com.chinhlp.base.backend.entitys.Product;
import com.chinhlp.base.backend.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    @PostMapping
    public List<Product> create(@RequestBody PostProductRequest request) {
        return request.getProducts()
                .stream()
                .map(item -> {
                    Product p = new Product();
                    p.setName(item.getName());
                    p.setPrice(item.getPrice());
                    return service.create(p);
                })
                .toList();
    }



    @DeleteMapping
    public Boolean delete(@RequestBody DeleteProductRequest request) {
        return service.deleteItem(request.getId());
    }


}