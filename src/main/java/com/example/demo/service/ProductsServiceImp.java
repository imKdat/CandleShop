package com.example.demo.service;

import com.example.demo.dao.ProductsDAO;
import com.example.demo.entity.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductsServiceImp implements ProductsService {
    private ProductsDAO productsDAO ;
    @Autowired

    public ProductsServiceImp(ProductsDAO productsDAO) {
        this.productsDAO = productsDAO;
    }

    @Override
    public List<Products> findAll() {
        return productsDAO.findAll();
    }

    @Override
    public Products findById(int id) {
        return productsDAO.findById(id);
    }

    @Override
    public Products save(Products products) {
        return productsDAO.save(products);
    }

    @Override
    public void delete(int id) {
        productsDAO.delete(id);
    }
}
