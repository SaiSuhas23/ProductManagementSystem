package com.example.productmvcexample.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.productmvcexample.model.Product;
import com.example.productmvcexample.repository.ProductRespository;

@Service
public class ProductService 
{

	@Autowired
	ProductRespository productRepository;
	
	public void addProduct(Product product) 
	{
		productRepository.save(product);
		
	}

	public List<Product> getproductList() 
	{
		return productRepository.findAll();
		
	}

	public Optional<Product> serachById(Long id) 
	{
		 return productRepository.findById(id);
		 
	}

	public void deleteById(Long id) 
	{
		productRepository.deleteById(id);
		
	}

	public Product getProductById(Long id) 
	{
		return productRepository.getById(id);
	}

	public void updateProduct(Product product) 
	{
		productRepository.save(product);
		
	}

}
