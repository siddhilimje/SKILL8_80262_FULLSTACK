
package com.example.product.service;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

 @Autowired
 private ProductRepository repo;

 public Product addProduct(Product product){
  return repo.save(product);
 }

 public List<Product> getByCategory(String category){
  return repo.findByCategory(category);
 }

 public List<Product> filterPrice(double min,double max){
  return repo.findByPriceBetween(min,max);
 }

 public List<Product> sortedProducts(){
  return repo.sortByPrice();
 }

 public List<Product> expensive(double price){
  return repo.findExpensiveProducts(price);
 }
}
