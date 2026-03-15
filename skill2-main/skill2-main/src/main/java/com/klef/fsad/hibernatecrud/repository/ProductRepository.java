package com.klef.fsad.hibernatecrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.hibernatecrud.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}