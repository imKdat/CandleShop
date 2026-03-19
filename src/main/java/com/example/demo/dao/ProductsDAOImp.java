package com.example.demo.dao;

import com.example.demo.entity.Products;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductsDAOImp implements ProductsDAO {
    private EntityManager em;

    @Autowired
    public ProductsDAOImp(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<Products> findAll() {
        TypedQuery<Products> query = em.createQuery("from Products", Products.class);
        return query.getResultList();
    }

    @Override
    public Products findById(int id) {
        return em.find(Products.class, id);
    }

    @Override
    @Transactional
    public Products save(Products products) {
        Products saved = em.merge(products);
        return saved;
    }

    @Override
    @Transactional
    public void delete(int id) {
        Products product = em.find(Products.class, id);
        em.remove(product);
    }
}
