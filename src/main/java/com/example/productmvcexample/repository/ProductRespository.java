package com.example.productmvcexample.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.productmvcexample.model.Product;


@Repository
public interface ProductRespository extends JpaRepository<Product, Long> 
{

}
