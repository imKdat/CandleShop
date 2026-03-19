package com.example.demo.service;

import com.example.demo.entity.Products

interface ProductsService {
    List<Products> findAll();

    Products findById(int id);

    Products save(Products products);

    void delete(int id);

}