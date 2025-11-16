package com.chinhlp.base.backend.repository;

import com.chinhlp.base.backend.entitys.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}