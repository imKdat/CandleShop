package com.example.demo.dao;

import com.example.demo.entity.Products;

import java.util.List;

public interface ProductsDAO {
    List<Products> findAll();
    Products findById(int id);
    Products save(Products products);
    void delete(int id);
}
